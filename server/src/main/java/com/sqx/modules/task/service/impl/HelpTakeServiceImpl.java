package com.sqx.modules.task.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserCertification;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserCertificationService;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.bidding.entity.HelpBidding;
import com.sqx.modules.bidding.service.HelpBiddingService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.fixedClassify.entity.FixedClassify;
import com.sqx.modules.fixedClassify.service.FixedClassifyService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.pay.controller.app.AliPayController;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.repairRecord.entity.RepairRecord;
import com.sqx.modules.repairRecord.service.RepairRecordService;
import com.sqx.modules.task.dao.HelpOrderDao;
import com.sqx.modules.task.dao.HelpTakeDao;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.task.entity.HelpTake;
import com.sqx.modules.task.service.HelpTakeService;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import com.sqx.modules.utils.HttpClientUtil;
import com.sqx.modules.utils.SenInfoCheckUtil;
import com.sqx.modules.utils.excel.ExcelData;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 接单订单
 *
 * @author fang
 * @date 2021/1/8
 */
@Slf4j
@Service
public class HelpTakeServiceImpl extends ServiceImpl<HelpTakeDao, HelpTake> implements HelpTakeService {

    @Autowired
    private HelpTakeDao helpTakeDao;
    @Autowired
    private HelpOrderDao helpOrderDao;
    @Autowired
    private WxService wxService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private AliPayController aliPayController;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private FixedClassifyService classifyService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private HelpBiddingService biddingService;
    @Autowired
    private UserCertificationService userCertificationService;
    @Autowired
    private RepairRecordService repairRecordService;
    @Autowired
    private TbCouponUserService couponUserService;

    private static ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    @Override
    public Result selectRunHelpOrder(int page, int limit, Integer status, Integer taskType, String orderNo,
                                      String deliveryTime, Long userId,String content,String gameId) {
        Page<Map<String, Object>> pages = new Page<>(page, limit);
        IPage<Map<String, Object>> mapIPage = helpTakeDao.selectRunHelpOrder(pages, status, taskType, orderNo,
                 deliveryTime, userId,content,gameId);
        List<Map<String, Object>> records = mapIPage.getRecords();
        for(Map<String, Object> map:records){
            Object statuss = map.get("status");
            Object task_type = map.get("task_type");
            Object money = map.get("paySumMoney");
            if(money!=null){
                money = map.get("sumRateMoney");
            }else{
                money = map.get("rateMoney");
            }

            if("2".equals(String.valueOf(task_type))){
                Object moneys = map.get("money");
                map.put("rateMoney",moneys);
                money = map.get("rateMoney");
            }

            if(!"3".equals(String.valueOf(statuss))){
                if(money!=null){
                    Object refundSumMoney = map.get("refundSumMoney");
                    if(refundSumMoney!=null){
                        BigDecimal subtract = new BigDecimal(String.valueOf(money)).subtract(new BigDecimal(String.valueOf(refundSumMoney)));
                        money = map.get("paySumMoney");
                        if(money!=null){
                            map.put("sumRateMoney",subtract);
                        }else{
                            map.put("rateMoney",subtract);
                        }
                    }
                }
            }else{
                if(money!=null){
                    Object moneys = map.get("paySumMoney");
                    if(moneys!=null){
                        map.put("sumRateMoney",money);
                    }else{
                        map.put("rateMoney",money);
                    }
                }
            }
        }
        return Result.success().put("data", new PageUtils(mapIPage));
    }

    @Override
    public Result selectRunHelpOrder(int page, int limit, Integer status, String phone, String startTime, String endTime, Integer taskType,
                                     Long rideUserId, String userName,Long gameId,String orderNo) {
        phone = phone.trim();
        Page<Map<String, Object>> pages = new Page<>(page, limit);
        IPage<Map<String, Object>> mapIPage = helpTakeDao.selectRunHelpOrderList(pages, status, phone, startTime, endTime, taskType, rideUserId,
                userName,gameId,orderNo);
        return Result.success().put("data", new PageUtils(mapIPage));
    }

    @Override
    public ExcelData helpTakeListExcel(Integer status, String phone, String startTime, String endTime, Integer taskType, Long rideUserId,
                                       String rideName,Long gameId,String orderNo) {
        phone = phone.trim();
        List<Map<String, Object>> mapIPage = helpTakeDao.helpTakeListExcel(status, phone, startTime, endTime, taskType, rideUserId, rideName,gameId,orderNo);
        int index = 0;
        ExcelData data = new ExcelData();
        data.setName("接单列表");
        List<String> titles = new ArrayList();
        titles.add("编号");
        titles.add("发单用户");
        titles.add("接单用户");
        titles.add("服务类型");
        titles.add("服务分类");
        titles.add("下单人姓名");
        titles.add("下单人手机号");
        titles.add("下单人地址");
        titles.add("提交内容");
        titles.add("接单价格");
        titles.add("一级佣金");
        titles.add("二级佣金");
        titles.add("平台佣金");
        titles.add("服务开始时间");
        titles.add("服务结束时间");
        titles.add("服务开始地址");
        titles.add("服务结束地址");
        titles.add("服务开始经度");
        titles.add("服务开始纬度");
        titles.add("服务结束经度");
        titles.add("服务结束纬度");
//        titles.add("服务开始前图片");
//        titles.add("服务结束后图片");
        titles.add("确认码");
        titles.add("订单备注");
        titles.add("预约时间");
        titles.add("状态");
        data.setTitles(titles);
        List<List<Object>> rows = new ArrayList();
        for (Map<String, Object> map : mapIPage) {
            List<Object> row = new ArrayList();
            row.add(map.get("helpTakeId"));
            row.add(map.get("userName"));
            row.add(map.get("helpTakeUserName"));
            if ("1".equals(String.valueOf(map.get("taskType")))) {
                row.add("悬赏需求");
            } else if ("2".equals(String.valueOf(map.get("taskType")))) {
                row.add("报价需求");
            } else {
                row.add("一口价需求");
            }
            row.add(map.get("serviceName"));
            row.add(map.get("name"));
            row.add(map.get("phone"));
            row.add(String.valueOf(map.get("province")) + String.valueOf(map.get("city")) + String.valueOf(map.get("district")) + String.valueOf(map.get("detailsAddress")));
            row.add(map.get("content"));
            row.add(map.get("money"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("zhiMoney"))) ? 0 : map.get("zhiMoney"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("feiMoney"))) ? 0 : map.get("feiMoney"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("pingMoney"))) ? 0 : map.get("pingMoney"));

            row.add(StringUtils.isBlank(String.valueOf(map.get("startTime"))) ? " " : map.get("startTime"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("startTime"))) ? " " : map.get("endTime"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("startTaskAddress"))) ? " " : map.get("startTaskAddress"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("endTaskAddress"))) ? " " : map.get("endTaskAddress"));

            row.add(StringUtils.isBlank(String.valueOf(map.get("startTaskLatitude"))) ? " " : map.get("startTaskLatitude"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("startTaskLongitude"))) ? " " : map.get("startTaskLongitude"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("endTaskLatitude"))) ? " " : map.get("endTaskLatitude"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("endTaskLongitude"))) ? " " : map.get("endTaskLongitude"));
//            row.add(StringUtils.isBlank(String.valueOf(map.get("startTaskImg")))?" ":map.get("startTaskImg"));
//            row.add(StringUtils.isBlank(String.valueOf(map.get("endTaskImg")))?" ":map.get("endTaskImg"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("code"))) ? " " : map.get("code"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("remarks"))) ? " " : map.get("remarks"));
            row.add(StringUtils.isBlank(String.valueOf(map.get("deliveryTime"))) ? " " : map.get("deliveryTime"));
            String status1 = String.valueOf(map.get("status"));
            //1 已接单  2 已送达  3已下架
            if ("1".equals(status1)) {
                row.add("待服务");
            } else if ("2".equals(status1)) {
                row.add("进行中");
            } else if ("3".equals(status1)) {
                row.add("已完成");
            } else if ("4".equals(status1)) {
                row.add("已取消");
            } else {
                row.add("未知");
            }
            rows.add(row);
        }
        index++;
        log.error("==============" + index);
        data.setRows(rows);
        return data;


    }

    @Override
    public Result adminDistributionOrder(Long orderId, Long userId) {
        CommonInfo commonInfo = commonInfoService.findOne(616);
        UserEntity userEntity = userService.getOne(new QueryWrapper<UserEntity>().eq("user_id", userId));

        if (userEntity.getIsAuthentication() == null) {
            return Result.error("当前商家或师傅未认证");
        }
        UserMoney userMoney = userMoneyService.getOne(new QueryWrapper<UserMoney>().eq("user_id", userEntity.getUserId()));
        if (userMoney.getSafetyMoney().compareTo(new BigDecimal(commonInfo.getValue())) < 0) {
            return Result.error(508,"当前用户未缴纳足额" + commonInfo.getValue() + "元的保证金");
        }
        reentrantReadWriteLock.writeLock().lock();
        try {
            HelpOrder helpOrder = helpOrderDao.selectById(orderId);
            HelpTake helpTake = new HelpTake();
            helpTake.setOrderId(helpOrder.getId());
            helpTake.setStatus(1);
            helpTake.setCreateTime(new Date());
            helpTake.setUserId(userId);
            helpTake.setTaskType(helpOrder.getTaskType());
            helpTake.setMoney(helpOrder.getCommission().setScale(2,BigDecimal.ROUND_DOWN));
            helpTakeDao.insert(helpTake);
            if(helpOrder.getHelpTakeId()!=null && helpOrder.getHelpTakeId()!=0){
                helpTakeDao.deleteById(helpOrder.getHelpTakeId());
            }
            helpOrder.setHelpTakeId(helpTake.getId());
            helpOrder.setStatus(2);
            helpOrderDao.updateById(helpOrder);
            UserEntity user = userService.selectUserById(helpOrder.getUserId());
            if (user.getClientid() != null) {
                userService.pushToSingle("需求通知", "您的需求已被接单！", user.getClientid());
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("您的需求已被接单！");
            messageInfo.setTitle("需求通知");
            messageInfo.setState(String.valueOf(5));
            messageInfo.setUserName(user.getUserName());
            messageInfo.setUserId(String.valueOf(user.getUserId()));
            messageService.saveBody(messageInfo);
            String value = commonInfoService.findOne(312).getValue();
            FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
            UserEntity userEntity1 = userService.getById(helpOrder.getUserId());
            if (StringUtils.isNotBlank(userEntity1.getOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("师傅已接单");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("您的需求已被接单");
                SenInfoCheckUtil.sendMsg(userEntity1.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
            }
            UserEntity riderUser = userService.getById(userId);
            if (StringUtils.isNotBlank(riderUser.getShopOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("已接单");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("您有一条派单的订单");
                SenInfoCheckUtil.sendShopMsg(riderUser.getShopOpenId(), value, "1", msgList, 4);
            }

            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请刷新后重试！");


    }

    @Override
    public HelpTake selectHelpTakeById(Long helpTakeId) {
        HelpTake helpTake = helpTakeDao.selectById(helpTakeId);
        if (helpTake != null) {
            UserEntity userEntity = userService.selectUserById(helpTake.getUserId());
            helpTake.setUser(userEntity);
        }
        return helpTake;
    }

    /**
     * 接单
     *
     * @param helpTake 接单实体类
     * @return 是否接单成功
     */
    @Override
    public Result saveBody(HelpTake helpTake) {
        CommonInfo commonInfo = commonInfoService.findOne(616);
        UserEntity userEntity = userService.getOne(new QueryWrapper<UserEntity>().eq("user_id", helpTake.getUserId()));
        if (userEntity.getIsAuthentication() == null) {
            return Result.error("当前用户未认证");
        }

        UserMoney userMoney = userMoneyService.getOne(new QueryWrapper<UserMoney>().eq("user_id", userEntity.getUserId()));
        if (userMoney.getSafetyMoney().compareTo(new BigDecimal(commonInfo.getValue())) < 0) {
            return Result.error(508,"当前用户未缴纳足额" + commonInfo.getValue() + "元的保证金");
        }

        reentrantReadWriteLock.writeLock().lock();
        try {
            HelpOrder helpOrder = helpOrderDao.selectById(helpTake.getOrderId());
            if (helpOrder.getStatus() != 1) {
                return Result.error("系统繁忙，请刷新后重试！");
            }
            helpTake.setStatus(1);
            helpTake.setCreateTime(new Date());
            helpTake.setTaskType(helpOrder.getTaskType());

            BigDecimal money = helpOrder.getMoney().multiply(userEntity.getRate()).setScale(2,BigDecimal.ROUND_DOWN);
            helpTake.setMoney(money);
            helpTakeDao.insert(helpTake);
            helpOrder.setCommission(money);
            helpOrder.setHelpTakeId(helpTake.getId());
            helpOrder.setStatus(2);
            helpOrderDao.updateById(helpOrder);
            UserEntity user = userService.selectUserById(helpOrder.getUserId());
            if (user.getClientid() != null) {
                userService.pushToSingle("需求通知", "您的需求已被接单！", user.getClientid());
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("您的需求已被接单！");
            messageInfo.setTitle("需求通知");
            messageInfo.setState(String.valueOf(5));
            messageInfo.setUserName(user.getUserName());
            messageInfo.setUserId(String.valueOf(user.getUserId()));
            messageService.saveBody(messageInfo);
            String value = commonInfoService.findOne(312).getValue();
            FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
            UserEntity userEntity1 = userService.getById(helpOrder.getUserId());

            if (StringUtils.isNotBlank(userEntity1.getOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("师傅已接单");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("您的需求已被接单");
                SenInfoCheckUtil.sendMsg(userEntity1.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
            }
            return Result.success();
        } catch (Exception e) {
            log.error("剪辑需求接单报错："+e.getMessage(),e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请刷新后重试！");
    }


    @Override
    public Result endHelpTake(Long id) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            HelpTake helpTake = helpTakeDao.selectById(id);
            if (!helpTake.getStatus().equals(1)) {
                return Result.error("系统繁忙，请稍后再试！");
            }
            helpTake.setStatus(4);
            helpTakeDao.updateById(helpTake);
            HelpOrder helpOrder = helpOrderDao.selectById(helpTake.getOrderId());
            if (helpOrder.getTaskType() == 2) {
                if (!helpRefund(helpOrder)) {
                    return Result.error("取消订单失败");
                }
                //已报价改为已取消
                List<HelpBidding> helpBiddingList = biddingService.getOfferUserList(helpOrder.getId(), helpTake.getUserId());
                for(HelpBidding helpBidding:helpBiddingList){
                    helpBidding.setStatus(2);
                    biddingService.updateById(helpBidding);
                }
                helpBiddingList = biddingService.getOfferUserList(helpOrder.getId(), null);
                for(HelpBidding helpBidding:helpBiddingList){
                    helpBidding.setStatus(2);
                    biddingService.updateById(helpBidding);
                }
                //退还优惠券
                if(helpOrder.getCouponId()!=null){
                    TbCouponUser couponUser = couponUserService.getById(helpOrder.getCouponId());
                    couponUser.setStatus(0);
                    couponUserService.updateById(couponUser);
                }
            }
            helpOrder.setStatus(5);
            helpOrderDao.updateById(helpOrder);
            UserEntity user = userService.selectUserById(helpOrder.getUserId());
            if (user.getClientid() != null) {
                userService.pushToSingle("订单通知", "您的订单已被取消！", user.getClientid());
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("您的订单已被取消！");
            messageInfo.setTitle("订单通知");
            messageInfo.setState(String.valueOf(4));
            messageInfo.setUserName(user.getUserName());
            messageInfo.setUserId(String.valueOf(user.getUserId()));
            messageService.saveBody(messageInfo);

            String value = commonInfoService.findOne(312).getValue();
            FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
            if (StringUtils.isNotBlank(user.getOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("订单已取消");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("订单已被取消");
                SenInfoCheckUtil.sendMsg(user.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
            }

            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("取消订单报错："+e.getMessage(),e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请刷新后重试！");
    }


    @Override
    public Result endBidding(Long id) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            HelpBidding helpBidding = biddingService.getById(id);
            helpBidding.setStatus(2);
            biddingService.updateById(helpBidding);
            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("取消报价报错："+e.getMessage(),e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请刷新后重试！");
    }

    /**
     * 师傅主动取消竞价订单后退款给用户。
     *
     * @param helpOrder
     * @return
     */
    public boolean helpRefund(HelpOrder helpOrder) {

        boolean result;
        if (helpOrder.getPayWay() == 1) {
            userMoneyService.updateMoney(1, helpOrder.getUserId(), helpOrder.getPayMoney());
            result = true;
        } else if (helpOrder.getPayWay() == 2) {
            //微信
            boolean refund = wxService.refund(helpOrder.getOrderNo(), helpOrder.getPayMoney());
            if (!refund) {
                result = false;
            } else {
                result = true;
            }
        } else {
            String data = aliPayController.alipayRefund(helpOrder.getOrderNo(), helpOrder.getPayMoney());
            if (data != null) {
                JSONObject jsonObject = JSON.parseObject(data);
                JSONObject alipay_trade_refund_response = jsonObject.getJSONObject("alipay_trade_refund_response");
                String code1 = alipay_trade_refund_response.getString("code");
                if (!"10000".equals(code1)) {
                    result = false;
                } else {
                    result = true;
                }
            } else {
                result = false;
            }
        }
        if (result) {
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(helpOrder.getUserId());
            userMoneyDetails.setTitle("剪辑需求订单取消退款");
            userMoneyDetails.setContent("剪辑需求订单取消,支付金额已原路退还");
            userMoneyDetails.setType(1);
            userMoneyDetails.setMoney(helpOrder.getPayMoney());
            userMoneyDetails.setState(1);
            userMoneyDetails.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
            if(helpOrder.getCouponId()!=null){
                TbCouponUser couponUser = couponUserService.getById(helpOrder.getCouponId());
                couponUser.setStatus(0);
                couponUserService.updateById(couponUser);
            }
        }
        return result;
    }

    @Override
    public Result accomplishOrders( Long helpOrderId,Long userId,Integer admin) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            HelpOrder helpOrder = helpOrderDao.selectById(helpOrderId);
            if(admin==null){
                if(!helpOrder.getUserId().equals(userId)){
                    return Result.error("请刷新后重试！");
                }
            }
            if (helpOrder.getStatus() != 3) {
                return Result.error("请刷新后重试！");
            }
            HelpTake helpTake = helpTakeDao.selectById(helpOrder.getHelpTakeId());

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = sdf.format(new Date());
            helpOrder.setStatus(4);
            helpTake.setStatus(3);
            helpTake.setEndTime(new Date());
            UserEntity entity = userService.getById(helpTake.getUserId());
            BigDecimal refundMoney=BigDecimal.ZERO;
            if(helpOrder.getRefundMoney()!=null){
                refundMoney=helpOrder.getRefundMoney();
            }
            BigDecimal riderMoney = helpOrder.getCommission().subtract(refundMoney);
            List<RepairRecord> list = repairRecordService.list(new QueryWrapper<RepairRecord>().eq("order_no", helpOrder.getOrderNo()).eq("order_type", 1));
            for (RepairRecord record:list){
                refundMoney=BigDecimal.ZERO;
                if(record.getRefundMoney()!=null){
                    refundMoney=record.getRefundMoney();
                }
                BigDecimal recordMoney = record.getPayMoney().subtract(refundMoney);
                riderMoney=riderMoney.add(recordMoney);
            }


            helpTake.setMoney(riderMoney.setScale(2,BigDecimal.ROUND_DOWN));
            helpOrder.setCommission(riderMoney.setScale(2,BigDecimal.ROUND_DOWN));
            helpOrderDao.updateById(helpOrder);

            userMoneyService.updateMoney(1, helpTake.getUserId(), helpOrder.getCommission());
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(helpTake.getUserId());
            FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
            userMoneyDetails.setTitle("[接单完成]：" + helpOrder.getVideoTitle());
            userMoneyDetails.setContent("增加金额:" + helpOrder.getCommission());
            userMoneyDetails.setType(1);
            userMoneyDetails.setMoney(helpOrder.getCommission());
            userMoneyDetails.setCreateTime(date);
            userMoneyDetailsService.save(userMoneyDetails);

            BigDecimal pingMoney = helpOrder.getPayMoney().subtract(helpOrder.getCommission());
            BigDecimal zhiMoney = BigDecimal.ZERO;
            BigDecimal feiMoney = BigDecimal.ZERO;
            BigDecimal zhiMasterMoney = BigDecimal.ZERO;
            BigDecimal feiMasterMoney = BigDecimal.ZERO;
            //判断是否开启分销
            String value = commonInfoService.findOne(209).getValue();
            if ("是".equals(value)) {
                //分销
                if (pingMoney.doubleValue() > 0) {
                    UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
                    //直属
                    UserEntity zhiUser = userService.queryByInvitationCode(userEntity.getInviterCode());
                    if (zhiUser != null) {
                        if (zhiUser.getZhiRate().doubleValue() != 0 && zhiUser.getZhiRate().doubleValue() > 0) {
                            zhiMoney = pingMoney.multiply(zhiUser.getZhiRate()).setScale(2,BigDecimal.ROUND_DOWN);;
                            helpTake.setZhiMoney(zhiMoney);
                            helpTake.setZhiUserId(zhiUser.getUserId());
                            userMoneyService.updateMoney(1, zhiUser.getUserId(), zhiMoney);
                            userMoneyDetails = new UserMoneyDetails();
                            userMoneyDetails.setUserId(zhiUser.getUserId());
                            userMoneyDetails.setTitle("一级佣金订单完成：" + helpOrder.getOrderNo());
                            userMoneyDetails.setContent("一级佣金订单完成，到账金额：" + zhiMoney);
                            userMoneyDetails.setType(1);
                            userMoneyDetails.setMoney(zhiMoney);
                            userMoneyDetails.setCreateTime(date);
                            userMoneyDetails.setClassify(1);
                            userMoneyDetailsService.save(userMoneyDetails);

                            //非直属
                            UserEntity feiUser = userService.queryByInvitationCode(zhiUser.getInviterCode());
                            if (feiUser != null) {
                                if (feiUser.getFeiRate().doubleValue() != 0 && feiUser.getFeiRate().doubleValue() > 0) {
                                    feiMoney = pingMoney.multiply(feiUser.getFeiRate()).setScale(2,BigDecimal.ROUND_DOWN);;
                                    helpTake.setFeiMoney(feiMoney);
                                    helpTake.setFeiUserId(feiUser.getUserId());
                                    userMoneyService.updateMoney(1, feiUser.getUserId(), feiMoney);
                                    userMoneyDetails = new UserMoneyDetails();
                                    userMoneyDetails.setUserId(feiUser.getUserId());
                                    userMoneyDetails.setTitle("二级佣金订单完成：" + helpOrder.getOrderNo());
                                    userMoneyDetails.setContent("二级佣金订单完成，到账金额：" + feiMoney);
                                    userMoneyDetails.setType(1);
                                    userMoneyDetails.setMoney(feiMoney);
                                    userMoneyDetails.setCreateTime(date);
                                    userMoneyDetails.setClassify(2);
                                    userMoneyDetailsService.save(userMoneyDetails);
                                }
                            }
                        }
                    }

                    //师傅分销
                    userEntity = userService.selectUserById(helpTake.getUserId());

                    zhiUser = userService.queryByInvitationCode(userEntity.getInviterCode());
                    if (zhiUser != null) {
                        if (zhiUser.getZhiRate().doubleValue() != 0 && zhiUser.getZhiRate().doubleValue() > 0) {
                            zhiMasterMoney = pingMoney.multiply(zhiUser.getZhiRate()).setScale(2,BigDecimal.ROUND_DOWN);;
                            helpTake.setZhiMasterMoney(zhiMasterMoney);
                            helpTake.setZhiMasterUserId(zhiUser.getUserId());
                            userMoneyService.updateMoney(1, zhiUser.getUserId(), zhiMasterMoney);
                            userMoneyDetails = new UserMoneyDetails();
                            userMoneyDetails.setUserId(zhiUser.getUserId());
                            userMoneyDetails.setTitle("一级佣金订单完成：" + helpOrder.getOrderNo());
                            userMoneyDetails.setContent("一级佣金订单完成，到账金额：" + zhiMasterMoney);
                            userMoneyDetails.setType(1);
                            userMoneyDetails.setMoney(zhiMasterMoney);
                            userMoneyDetails.setCreateTime(date);
                            userMoneyDetails.setClassify(1);
                            userMoneyDetailsService.save(userMoneyDetails);

                            //非直属
                            UserEntity feiUser = userService.queryByInvitationCode(zhiUser.getInviterCode());
                            if (feiUser != null) {
                                if (feiUser.getFeiRate().doubleValue() != 0 && feiUser.getFeiRate().doubleValue() > 0) {
                                    feiMasterMoney = pingMoney.multiply(feiUser.getFeiRate()).setScale(2,BigDecimal.ROUND_DOWN);;
                                    helpTake.setFeiMasterMoney(feiMasterMoney);
                                    helpTake.setFeiMasterUserId(feiUser.getUserId());
                                    userMoneyService.updateMoney(1, feiUser.getUserId(), feiMasterMoney);
                                    userMoneyDetails = new UserMoneyDetails();
                                    userMoneyDetails.setUserId(feiUser.getUserId());
                                    userMoneyDetails.setTitle("二级佣金订单完成：" + helpOrder.getOrderNo());
                                    userMoneyDetails.setContent("二级佣金订单完成，到账金额：" + feiMasterMoney);
                                    userMoneyDetails.setType(1);
                                    userMoneyDetails.setMoney(feiMasterMoney);
                                    userMoneyDetails.setCreateTime(date);
                                    userMoneyDetails.setClassify(2);
                                    userMoneyDetailsService.save(userMoneyDetails);
                                }
                            }
                        }
                    }
                }

            }

            if (zhiMoney.doubleValue() > 0) {
                pingMoney = pingMoney.subtract(zhiMoney);
            }
            if (feiMoney.doubleValue() > 0) {
                pingMoney = pingMoney.subtract(feiMoney);
            }
            if (zhiMasterMoney.doubleValue() > 0) {
                pingMoney = pingMoney.subtract(zhiMasterMoney);
            }
            if (feiMasterMoney.doubleValue() > 0) {
                pingMoney = pingMoney.subtract(feiMasterMoney);
            }
            helpTake.setPingMoney(pingMoney);
            helpTakeDao.updateById(helpTake);
            UserCertification userCertification = userCertificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", helpTake.getUserId()));
            if(userCertification!=null){
                if(userCertification.getServiceNum()==null){
                    userCertification.setServiceNum(0);
                }
                userCertification.setServiceNum(userCertification.getServiceNum()+1);
                userCertificationService.updateById(userCertification);
            }

            UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
            if (userEntity.getClientid() != null) {
                userService.pushToSingle("订单通知", "您的订单已经完成！", userEntity.getClientid());
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("您的订单已经完成！");
            messageInfo.setTitle("订单通知");
            messageInfo.setState(String.valueOf(4));
            messageInfo.setUserName(userEntity.getUserName());
            messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
            messageService.saveBody(messageInfo);
            String one = commonInfoService.findOne(312).getValue();
            if (StringUtils.isNotBlank(userEntity.getOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("订单已完成");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("师傅已完成订单,有疑问请联系客服");
                SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), one, 1, msgList, 4,helpOrder.getId());
            }
            return Result.success();
        }catch (Exception e){
            log.error("用户要求重新拍摄出错："+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");

    }

    @Override
    public Result anewOrders(Long helpOrderId,Long userId,String userAuditContent){
        reentrantReadWriteLock.writeLock().lock();
        try {
            HelpOrder helpOrder = helpOrderDao.selectById(helpOrderId);
            if(!helpOrder.getUserId().equals(userId)){
                return Result.error("请刷新后重试！");
            }
            if (helpOrder.getStatus() != 3) {
                return Result.error("请刷新后重试！");
            }
            helpOrder.setStatus(6);
            helpOrderDao.updateById(helpOrder);
            HelpTake helpTake = baseMapper.selectById(helpOrder.getHelpTakeId());
            helpTake.setStatus(5);
            helpTake.setUserAuditContent(userAuditContent);
            baseMapper.updateById(helpTake);

            UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
            if (userEntity.getClientid() != null) {
                userService.pushToSingle("订单通知", "用户要求重新拍摄！", userEntity.getClientid());
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("用户要求重新拍摄！");
            messageInfo.setTitle("订单通知");
            messageInfo.setState(String.valueOf(4));
            messageInfo.setUserName(userEntity.getUserName());
            messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
            messageService.saveBody(messageInfo);
            String one = commonInfoService.findOne(312).getValue();
            if (StringUtils.isNotBlank(userEntity.getOpenId())) {
                FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("订单通知");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("用户要求重新拍摄,有疑问请联系客服");
                SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), one, 1, msgList, 4,helpOrder.getId());
            }
            return Result.success();
        }catch (Exception e){
            log.error("用户要求重新拍摄出错："+e.getMessage(),e);
        }finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public Result offerOrder(Long id, BigDecimal offerMoney, Integer userType,Long userId) {
        HelpOrder helpOrder = helpOrderDao.selectById(id);
        FixedClassify classify = classifyService.getById(helpOrder.getFixedClassifyId());
        if (classify != null) {
            String value = commonInfoService.findOne(634).getValue();
            if("是".equals(value)){
                if (offerMoney.compareTo(classify.getMinQuoteMoney()) < 0) {
                    return Result.error("报价金额不得低于" + classify.getMinQuoteMoney() + "元");
                }
            }

        }
        if (helpOrder.getTaskType() == 2) {
            HelpBidding bidding = biddingService.getOne(new QueryWrapper<HelpBidding>().in("status",0,1).eq("helper_id", helpOrder.getId()).eq("user_id", userId));
            if (bidding == null) {
                HelpBidding helpBidding = new HelpBidding();
                helpBidding.setHelperId(helpOrder.getId());
                helpBidding.setUserId(userId);
                helpBidding.setStatus(0);
                BigDecimal rate = new BigDecimal(commonInfoService.findOne(120).getValue());
                BigDecimal pingMoney = offerMoney.multiply(rate);
                BigDecimal add = offerMoney.add(pingMoney);
                helpBidding.setOfferMoney(add);
                helpBidding.setRiderMoney(offerMoney);
                helpBidding.setUserType(userType);
                biddingService.save(helpBidding);
            } else {
                return Result.error("您已经报价过了");
            }
            UserEntity user = userService.selectUserById(helpOrder.getUserId());
            if (user.getClientid() != null) {
                userService.pushToSingle("需求通知", "已有人对您的需求进行报价！", user.getClientid());
            }
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setContent("你的需求已被报价！");
            messageInfo.setTitle("需求通知");
            messageInfo.setState(String.valueOf(4));
            messageInfo.setUserName(user.getUserName());
            messageInfo.setUserId(String.valueOf(user.getUserId()));
            String value = commonInfoService.findOne(312).getValue();
            FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
            if (StringUtils.isNotBlank(user.getOpenId())) {
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("订单被报价");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("你的需求已被报价,点击查看详情");
                SenInfoCheckUtil.sendMsg(user.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
            }


            return Result.upStatus(messageService.saveBody(messageInfo));
        } else {
            return Result.error("当前订单不能报价");
        }

    }

    @Override
    public Result uploadVideoUrlOrders(Long helpTakeId, Long userId, String videoUrl,String imageUrl) {
        HelpTake helpTake = baseMapper.selectById(helpTakeId);
        if(helpTake.getStatus()==4){
            return Result.error("请刷新后重试！");
        }
        HelpOrder helpOrder = helpOrderDao.selectById(helpTake.getOrderId());
        helpOrder.setStatus(3);
        helpOrderDao.updateById(helpOrder);
        helpTake.setStatus(2);
        helpTake.setVideoUrl(videoUrl);
        helpTake.setImageUrl(imageUrl);
        String value = commonInfoService.findOne(312).getValue();
        FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());
        UserEntity userEntity = userService.getById(helpOrder.getUserId());

        if (StringUtils.isNotBlank(userEntity.getOpenId())) {
            List<String> msgList = new ArrayList<>();
            msgList.add(helpOrder.getOrderNo());
            msgList.add(fixedClassify.getClassifyName());
            msgList.add("等待审核");
            msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
            msgList.add("订单已提交视频，请尽快验收");
            SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
        }
        return Result.upStatus(helpTakeDao.updateById(helpTake));
    }

    @Override
    public IPage<Map<String, Object>> orderStatistics(Integer page, Integer limit, Long companyId, String phone, String userName, String startTime, String endTime) {
        IPage<Map<String, Object>> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return helpTakeDao.orderStatistics(pages, companyId, phone, userName, startTime, endTime);

    }

    @Override
    public IPage<Map<String, Object>> getMyOfferOrder(Integer page, Integer limit, Integer status, Long userId) {
        IPage<Map<String, Object>> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return helpTakeDao.getMyOfferOrder(pages, status, userId);
    }

    @Override
    public Map<String, Object> getCompanyOrderCount(Long userId) {
        Map<String, Object> map = new HashMap<>();
        //当天
        Integer todayCount = helpTakeDao.selectCount(new QueryWrapper<HelpTake>().eq("company_id", userId).eq("status", 3).apply("date_format(end_time,'%Y-%m-%d') = {0}", DateFormatUtils.format(new Date(), "yyyy-MM-dd")));
        //总共
        Integer allCount = helpTakeDao.selectCount(new QueryWrapper<HelpTake>().eq("company_id", userId).eq("status", 3));
        map.put("todayCount", todayCount);
        map.put("allCount", allCount);
        return map;
    }

    @Override
    public Integer selectHelperOrderCount(String time, Integer flag, Integer status){
        return helpTakeDao.selectHelperOrderCount(time, flag, status);
    }

    @Override
    public BigDecimal selectHelperOrderMoney(String time, Integer flag, Integer status){
        return helpTakeDao.selectHelperOrderMoney(time, flag, status);
    }

    @Override
    public Double selectOrdersMoneyCountByUserId(Long userId,Integer type){
        return baseMapper.selectOrdersMoneyCountByUserId(userId,type);
    }


}

package com.sqx.modules.task.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.*;
import com.sqx.modules.app.service.*;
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
import com.sqx.modules.task.service.HelpOrderService;
import com.sqx.modules.task.service.HelpTakeService;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import com.sqx.modules.utils.AddressUtil;
import com.sqx.modules.utils.AmountCalUtils;
import com.sqx.modules.utils.LonLatUtil;
import com.sqx.modules.utils.SenInfoCheckUtil;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.gavaghan.geodesy.Ellipsoid;
import org.gavaghan.geodesy.GlobalCoordinates;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.*;

/**
 * 跑腿订单
 */
@Service
public class HelpOrderServiceImpl extends ServiceImpl<HelpOrderDao, HelpOrder> implements HelpOrderService {

    @Autowired
    private HelpOrderDao helpOrderDao;
    @Autowired
    private FixedClassifyService fixedClassifyService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private HelpBiddingService biddingService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserService userService;
    @Autowired
    private HelpTakeService helpTakeService;
    @Autowired
    private FixedClassifyService classifyService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private RepairRecordService repairRecordService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayController aliPayController;
    @Autowired
    private HelpTakeDao takeDao;
    @Autowired
    private TbCouponUserService couponUserService;
    @Autowired
    private UserVipService userVipService;
    private ExecutorService newCachedThreadPool = new ThreadPoolExecutor(30, 100, 0L,
            TimeUnit.MILLISECONDS,
            new LinkedBlockingQueue<>(1024),
            Executors.defaultThreadFactory(),
            new ThreadPoolExecutor.AbortPolicy());


    @Override
    public Result selectCreateHelpOrder(int page, int limit, Integer status, Long userId, Long gameId) {
        Page<HelpOrder> pages = new Page<>(page, limit);
        IPage<HelpOrder> helpOrderIPage = helpOrderDao.selectCreateHelpOrder(pages, status, userId, gameId);
        List<HelpOrder> records = helpOrderIPage.getRecords();
        List<FixedClassify> fixedClassifyList = fixedClassifyService.list();
        Map<Long, FixedClassify> fixedClassifyMap = new HashMap<>();
        for (FixedClassify fixedClassify : fixedClassifyList) {
            fixedClassifyMap.put(fixedClassify.getClassifyId(), fixedClassify);
        }
        for (HelpOrder helpOrder : records) {
            if (helpOrder.getFixedClassifyId() != null) {
                FixedClassify classify = fixedClassifyMap.get(helpOrder.getFixedClassifyId());
                helpOrder.setFixedClassifyName(classify.getClassifyName());
                helpOrder.setFixedClassImg(classify.getImg());
                helpOrder.setServiceName(classify.getClassifyName());
            }
            if (helpOrder.getHelpTakeId() != null) {
                HelpTake helpTake = helpTakeService.selectHelpTakeById(helpOrder.getHelpTakeId());
                helpOrder.setHelpTake(helpTake);
            }
            UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
            helpOrder.setUser(userEntity);
        }
        return Result.success().put("data", new PageUtils(helpOrderIPage));
    }

    @Override
    public Result selectStatusHelpOrder(int page, int limit, String phone, String content, Integer status, Long gameId, Integer taskType,String orderNo) {
        phone = phone.trim();
        Page<HelpOrder> pages = new Page<>(page, limit);
        IPage<HelpOrder> helpOrderIPage = helpOrderDao.selectStatusHelpOrder(pages, phone, content, status, gameId, taskType,orderNo);
        List<HelpOrder> records = helpOrderIPage.getRecords();
        for (HelpOrder helpOrder : records) {
            if (helpOrder.getHelpTakeId() != null) {
                HelpTake helpTake = helpTakeService.selectHelpTakeById(helpOrder.getHelpTakeId());
                helpOrder.setHelpTake(helpTake);
            }
            UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
            helpOrder.setUser(userEntity);
            if(helpOrder.getHelpTake()==null){
                helpOrder.setCommission(BigDecimal.ZERO);
            }else{
                if(helpOrder.getStatus()!=4 && helpOrder.getStatus()!=5){
                    helpOrder.setCommission(helpOrder.getHelpTake().getMoney());
                }
                if(helpOrder.getStatus()==5){
                    helpOrder.setCommission(BigDecimal.ZERO);
                }
            }
        }
        return Result.success().put("data", new PageUtils(helpOrderIPage));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result choiceBidding(Long orderId, Long biddingId,Long couponId) {
        HelpBidding bidding = biddingService.getById(biddingId);
        HelpOrder helpOrder = helpOrderDao.selectById(orderId);
        if (helpOrder.getStatus() == 3) {
            return Result.error("当前订单已被支付");
        }

        BigDecimal price=bidding.getOfferMoney();
        TbCouponUser couponUser = null;
        if(couponId!=null){
            couponUser = couponUserService.getById(couponId);
            if(couponUser==null || couponUser.getStatus()!=0 || couponUser.getMinMoney().doubleValue()>price.doubleValue()){
                return Result.error("请重新选择优惠券！");
            }
            price=price.subtract(couponUser.getMoney());
            helpOrder.setCouponName(couponUser.getCouponName());
            helpOrder.setCouponMoney(couponUser.getMoney());
            couponUser.setStatus(1);
            helpOrder.setCouponId(couponId);
        }
        BigDecimal payMoney=price;
        UserVip userVip = userVipService.selectUserVipByUserId(helpOrder.getUserId());
        if(userVip!=null && userVip.getIsVip()==1){
            payMoney=price.multiply(new BigDecimal(commonInfoService.findOne(853).getValue()));
        }
        bidding.setOfferMoney(price);
        //用户付款
        UserEntity userEntity = userService.getById(helpOrder.getUserId());
        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userEntity.getUserId());
        if (userMoney.getMoney().compareTo(payMoney) >= 0) {
            userMoneyService.updateMoney(2, userEntity.getUserId(), payMoney);
            helpOrder.setPayWay(1);
            choseUserOrder(bidding, helpOrder,couponUser,payMoney);
            return Result.success();

        } else {
            return Result.error("余额不足,请充值后操作");

        }
    }

    @Override
    public Result updateTimeAndRemarks(Long helpOrderId, String deliveryTime, String remarks) {
        HelpOrder helpOrder = helpOrderDao.selectById(helpOrderId);
        helpOrder.setDeliveryTime(deliveryTime);
        helpOrder.setRemarks(remarks);
        return Result.upStatus(helpOrderDao.updateById(helpOrder));

    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public void choseUserOrder(HelpBidding bidding, HelpOrder helpOrder,TbCouponUser couponUser,BigDecimal payMoney) {
        if(couponUser!=null){
            couponUserService.updateById(couponUser);
        }
        //用户选择的报价人
        UserEntity choseUserEntity = userService.getById(bidding.getUserId());
        //发布剪辑需求的用户
        UserEntity userEntity = userService.getById(helpOrder.getUserId());
        helpOrder.setWinningUserId(bidding.getUserId());
        helpOrder.setPayMoney(payMoney);
        helpOrder.setCommission(bidding.getRiderMoney());
        helpOrderDao.updateById(helpOrder);
        //修改被选中的人为已雇佣
        bidding.setStatus(1);
        biddingService.updateById(bidding);
        //修改其他报价的人的状态
        HelpBidding helpBidding = new HelpBidding();
        helpBidding.setStatus(2);
        biddingService.update(helpBidding, new QueryWrapper<HelpBidding>().eq("helper_id", helpOrder.getId()).ne("user_id", bidding.getUserId()));
        HelpTake helpTake = new HelpTake();
        helpTake.setStatus(1);
        helpTake.setUserId(bidding.getUserId());
        helpTake.setMoney(bidding.getRiderMoney().setScale(2,BigDecimal.ROUND_DOWN));
        helpTake.setOrderId(helpOrder.getId());
        helpTake.setCreateTime(new Date());
        takeDao.insert(helpTake);
        helpOrder.setHelpTakeId(helpTake.getId());
        helpOrder.setStatus(2);
        helpOrder.setIsPay(1);
        helpOrderDao.updateById(helpOrder);
        //用户消息通知
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setContent("你的剪辑需求已被您分配给用户《" + choseUserEntity.getUserName() + "》");
        messageInfo.setTitle("剪辑需求选择结果通知！");
        messageInfo.setState(String.valueOf(4));
        messageInfo.setUserName(userEntity.getUserName());
        messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
        messageInfo.setCreateAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        messageService.saveBody(messageInfo);

        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(helpOrder.getUserId());
        userMoneyDetails.setTitle("剪辑需求：" + helpOrder.getContent());
        userMoneyDetails.setContent("需求扣款：" + helpOrder.getPayMoney());
        userMoneyDetails.setType(2);
        userMoneyDetails.setMoney(helpOrder.getPayMoney());
        userMoneyDetails.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        userMoneyDetailsService.save(userMoneyDetails);
        //获得派送资格的师傅的消息通知
        UserEntity offerUser = userService.getById(bidding.getUserId());



        FixedClassify fixedClassify = classifyService.getById(helpOrder.getFixedClassifyId());

        if(bidding.getUserType()==null || bidding.getUserType()==3){
            if (StringUtils.isNotBlank(offerUser.getMasterOpenId())) {
                String offUser = commonInfoService.findOne(313).getValue();
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("已接单");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("你的报价金额已被选中,点击查看详情");
                SenInfoCheckUtil.sendMasterMsg(offerUser.getMasterOpenId(), offUser, msgList, 4,helpOrder.getId());
            }
            MessageInfo offerMessageInfo = new MessageInfo();
            offerMessageInfo.setContent("您参与报价的剪辑需求《" + helpOrder.getContent() + "》已派发给您,用户已付款,请尽快完成");
            offerMessageInfo.setTitle("报价结果通知！");
            offerMessageInfo.setState(String.valueOf(7));
            offerMessageInfo.setUserName(offerUser.getUserName());
            offerMessageInfo.setUserId(String.valueOf(offerUser.getUserId()));
            offerMessageInfo.setCreateAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            messageService.saveBody(offerMessageInfo);
        }else{
            if (StringUtils.isNotBlank(offerUser.getShopOpenId())) {
                String offUser = commonInfoService.findOne(623).getValue();
                List<String> msgList = new ArrayList<>();
                msgList.add(helpOrder.getOrderNo());
                msgList.add(fixedClassify.getClassifyName());
                msgList.add("已接单");
                msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
                msgList.add("你的报价金额已被选中,点击查看详情");
                SenInfoCheckUtil.sendShopMsg(offerUser.getShopOpenId(), offUser,null, msgList, 7);
            }
            MessageInfo offerMessageInfo = new MessageInfo();
            offerMessageInfo.setContent("您参与报价的剪辑需求《" + helpOrder.getContent() + "》已派发给您,用户已付款,请尽快完成");
            offerMessageInfo.setTitle("报价结果通知！");
            offerMessageInfo.setState(String.valueOf(8));
            offerMessageInfo.setUserName(offerUser.getUserName());
            offerMessageInfo.setUserId(String.valueOf(offerUser.getUserId()));
            offerMessageInfo.setCreateAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            messageService.saveBody(offerMessageInfo);
        }
    }

    @Override
    public Result selectNewHelpOrderList(int page, int limit, Long gameId, String latitude, String longitude, Integer sort, Integer taskType,
                                         String classifyId, Long userId,String title,Integer status) {
        Page<HelpOrder> pages = new Page<>(page, limit);
        IPage<HelpOrder> helpOrderIPage = helpOrderDao.selectNewHelpOrderList(pages, gameId, latitude, longitude, sort, taskType, classifyId,userId,title,status);
        for(HelpOrder helpOrder:helpOrderIPage.getRecords()){
            if(userId!=null){
                UserEntity user = userService.selectUserById(userId);
                helpOrder.setRateMoney(user.getRate().multiply(helpOrder.getMoney()).setScale(2,BigDecimal.ROUND_DOWN));
                if(helpOrder.getPaySumMoney()!=null){
                    helpOrder.setSumRateMoney(user.getRate().multiply(helpOrder.getPaySumMoney()).setScale(2,BigDecimal.ROUND_DOWN));
                }
            }
            helpOrder.setServiceName(helpOrder.getFixedClassifyName());
        }
        return Result.success().put("data", new PageUtils(helpOrderIPage));
    }


    @Override
    public Result adminSaveBody(HelpOrder helpOrder) {
        FixedClassify classify = classifyService.getById(helpOrder.getFixedClassifyId());
        if (classify != null) {
            if (helpOrder.getTaskType() == 1) {
                if (helpOrder.getCommission().compareTo(classify.getMinOfferMoney()) < 0) {
                    return Result.error("悬赏最低价不能低于" + classify.getMinOfferMoney() + "元");
                }
            } else if (helpOrder.getTaskType() == 3) {
                helpOrder.setCommission(classify.getMoney());
            } else if (helpOrder.getTaskType() == 2) {
                String value = commonInfoService.findOne(634).getValue();
                if("是".equals(value)){
                    if (helpOrder.getCommission().compareTo(classify.getMinQuoteMoney()) < 0) {
                        return Result.error("报价期望价格最低价不能低于" + classify.getMinQuoteMoney() + "元");
                    }
                }

            }
        } else {
            return Result.error("分类id不存在");
        }
        helpOrder.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        helpOrder.setOrderNo(getGeneralOrder());
        helpOrder.setMoney(helpOrder.getCommission());


        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(helpOrder.getUserId());
        if (userMoney.getMoney().doubleValue() < helpOrder.getCommission().doubleValue()) {
            return Result.error("钱包余额不足");
        }


        //报价
        if (helpOrder.getTaskType() == 2) {
            if (helpOrder.getCommission().doubleValue() <= 0) {
                return Result.error("金额必须大于0");
            }
            helpOrder.setStatus(1);
        } else {
            helpOrder.setStatus(0);
        }
        helpOrderDao.insert(helpOrder);

        CommonInfo one = commonInfoService.findOne(120);
        String value = one.getValue();
        Double mul = AmountCalUtils.mul(helpOrder.getCommission().doubleValue(), Double.parseDouble(value));
        BigDecimal sub = AmountCalUtils.sub(helpOrder.getMoney(), BigDecimal.valueOf(mul));
        userMoneyService.updateMoney(2, helpOrder.getUserId(), helpOrder.getMoney());
        helpOrder.setCommission(sub);
        helpOrder.setPayWay(1);
        helpOrder.setStatus(1);
        helpOrder.setIsPay(1);
        helpOrderDao.updateById(helpOrder);
        if(helpOrder.getTaskType()==4){
            HelpTake helpTake=new HelpTake();
            helpTake.setOrderId(helpOrder.getId());
            helpTake.setUserId(helpOrder.getMasterUserId());
            Result result = helpTakeService.saveBody(helpTake);
            if(!"0".equals(String.valueOf(result.get("code")))){
                return result;
            }
        }
        return walletPayMoney(helpOrder);
    }


    @Override
    public Result saveBody(HelpOrder helpOrder) {
        FixedClassify classify = classifyService.getById(helpOrder.getFixedClassifyId());
        if (classify != null) {
            if (helpOrder.getTaskType() == 1) {
                if (helpOrder.getCommission().compareTo(classify.getMinOfferMoney()) < 0) {
                    return Result.error("悬赏最低价不能低于" + classify.getMinOfferMoney() + "元");
                }
            } else if (helpOrder.getTaskType() == 3) {
                helpOrder.setCommission(classify.getMoney());
            } else if (helpOrder.getTaskType() == 2) {
                String value = commonInfoService.findOne(634).getValue();
                if("是".equals(value)){
                    if (helpOrder.getCommission().compareTo(classify.getMinQuoteMoney()) < 0) {
                        return Result.error("报价期望价格最低价不能低于" + classify.getMinQuoteMoney() + "元");
                    }
                }
            } else if(helpOrder.getTaskType() == 4){
                helpOrder.setCommission(classify.getMinMasterMoney());
            }
        } else {
            return Result.error("分类id不存在");
        }
        BigDecimal price=helpOrder.getCommission();
        if(helpOrder.getCouponId()!=null){
            TbCouponUser couponUser = couponUserService.getById(helpOrder.getCouponId());
            if(couponUser==null || couponUser.getStatus()!=0 || couponUser.getMinMoney().doubleValue()>price.doubleValue()){
                return Result.error("请重新选择优惠券！");
            }
            price=price.subtract(couponUser.getMoney());
            helpOrder.setCouponName(couponUser.getCouponName());
            helpOrder.setCouponMoney(couponUser.getMoney());
            couponUser.setStatus(1);
            couponUserService.updateById(couponUser);
        }
        helpOrder.setCommission(price);
        helpOrder.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        helpOrder.setOrderNo(getGeneralOrder());
        helpOrder.setMoney(price);
        helpOrder.setPayMoney(price);
        if(helpOrder.getTaskType()==3){
            UserVip userVip = userVipService.selectUserVipByUserId(helpOrder.getUserId());
            if(userVip!=null && userVip.getIsVip()==1){
                helpOrder.setPayMoney(price.multiply(new BigDecimal(commonInfoService.findOne(853).getValue())));
            }
        }


        //报价
        if (helpOrder.getTaskType() == 2) {

            helpOrder.setStatus(1);
        } else {
            helpOrder.setStatus(0);
        }
        helpOrderDao.insert(helpOrder);
        if(helpOrder.getTaskType()==2){
            newCachedThreadPool.submit(new Runnable() {
                @Override
                public void run() {
                    //给所有商家推送消息
                    List<UserEntity> list = userService.list(new QueryWrapper<UserEntity>().eq("is_authentication",1).eq("status", 1));
                    for(UserEntity user:list){
                        String content="新订单："+helpOrder.getContent();
                        if(content.length()>20){
                            content=content.substring(0,15)+"...";
                        }
                        if(StringUtils.isNotEmpty(user.getMasterOpenId())){
                            CommonInfo templateId = commonInfoService.findOne(659);
                            List<String> data = new ArrayList<>();
                            data.add(helpOrder.getOrderNo());
                            data.add(content);
                            data.add(DateUtils.format(new Date()));
                            data.add("有新的订单，点击前往查看");
                            SenInfoCheckUtil.sendMasterMsg(user.getMasterOpenId(), templateId.getValue(), data, 8,helpOrder.getId());
                        }
                        if (user.getClientid() != null) {
                            userService.pushToSingle("新订单",content , user.getClientid());
                        }
                    }
                }
            });
        }


        return Result.success().put("data", helpOrder);
    }


    @Override
    public Result payMoney(Long ordersId) {
        HelpOrder helpOrder = helpOrderDao.selectById(ordersId);
        if (helpOrder.getStatus() == 0) {
            UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(helpOrder.getUserId());
            if (userMoney.getMoney().doubleValue() >= helpOrder.getPayMoney().doubleValue()) {
                CommonInfo one = commonInfoService.findOne(120);
                String value = one.getValue();
                Double mul = AmountCalUtils.mul(helpOrder.getCommission().doubleValue(), Double.parseDouble(value));
                BigDecimal sub = AmountCalUtils.sub(helpOrder.getMoney(), BigDecimal.valueOf(mul));
                userMoneyService.updateMoney(2, helpOrder.getUserId(), helpOrder.getPayMoney());
                helpOrder.setCommission(sub);
                helpOrder.setPayWay(1);
                helpOrder.setStatus(1);
                helpOrder.setIsPay(1);
                helpOrderDao.updateById(helpOrder);
                newCachedThreadPool.submit(new Runnable() {
                    @Override
                    public void run() {
                        //给所有商家推送消息
                        List<UserEntity> list = userService.list(new QueryWrapper<UserEntity>().eq("is_authentication",1).eq("status", 1));
                        for(UserEntity user:list){
                            String content="新订单："+helpOrder.getContent();
                            if(content.length()>20){
                                content=content.substring(0,15)+"...";
                            }
                            if(StringUtils.isNotEmpty(user.getMasterOpenId())){
                                CommonInfo templateId = commonInfoService.findOne(659);
                                List<String> data = new ArrayList<>();
                                data.add(helpOrder.getOrderNo());
                                data.add(content);
                                data.add(DateUtils.format(new Date()));
                                data.add("有新的订单，点击前往查看");
                                SenInfoCheckUtil.sendMasterMsg(user.getMasterOpenId(), templateId.getValue(), data, 8,helpOrder.getId());
                            }
                            if (user.getClientid() != null) {
                                userService.pushToSingle("新订单",content , user.getClientid());
                            }
                        }
                    }
                });

                return walletPayMoney(helpOrder);
            } else {
                return Result.error("钱包余额不足");
            }
        } else {
            return Result.error("订单已支付");
        }
    }

    /**
     *
     *
     * @param helpOrder
     * @param
     * @return
     */

    private Result walletPayMoney(HelpOrder helpOrder) {
        UserEntity userEntity = userService.getById(helpOrder.getUserId());
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(helpOrder.getUserId());
        userMoneyDetails.setTitle("剪辑需求");
        userMoneyDetails.setContent("剪辑需求扣款：" + helpOrder.getPayMoney());
        userMoneyDetails.setType(2);
        userMoneyDetails.setMoney(helpOrder.getPayMoney());
        userMoneyDetails.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        userMoneyDetailsService.save(userMoneyDetails);
        if (userEntity.getClientid() != null) {
            userService.pushToSingle("派发订单", "您的订单已经派发成功！", userEntity.getClientid());
        }
        String value = commonInfoService.findOne(312).getValue();
        FixedClassify fixedClassify = fixedClassifyService.getById(helpOrder.getFixedClassifyId());
        if (StringUtils.isNotBlank(userEntity.getOpenId())) {
            List<String> msgList = new ArrayList<>();
            msgList.add(helpOrder.getOrderNo());
            msgList.add(fixedClassify.getClassifyName());
            msgList.add("订单已付款");
            msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
            msgList.add("付款金额:"+helpOrder.getPayMoney());
            SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
        }
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setTitle("订单通知");
        messageInfo.setState(String.valueOf(11));
        messageInfo.setIsSee("0");
        messageService.saveBody(messageInfo);
        return Result.success();
    }

    @Override
    public Result updateHelpOrderById(HelpOrder helpOrder) {
        HelpOrder helpOrder1 = helpOrderDao.selectById(helpOrder.getId());
        if (helpOrder.getCommission()!=null && !helpOrder1.getCommission().equals(helpOrder.getCommission())) {
            return Result.error("已发布需求不能修改金额！");
        }
        if (helpOrder1.getStatus() == 3 || helpOrder1.getStatus() == 4) {
            return Result.error("当前状态不允许修改！");
        }
        helpOrderDao.updateById(helpOrder);
        return Result.success();
    }

    @Override
    public Result updateHelpOrderByIds(HelpOrder helpOrder) {
        helpOrderDao.updateById(helpOrder);
        return Result.success();
    }

    @Override
    public Result deleteById(Long id) {
        HelpOrder helpOrder = helpOrderDao.selectById(id);
        if (helpOrder.getStatus() != 4 && helpOrder.getStatus() != 5) {
            return Result.error("当前状态不允许删除！");
        }
        helpOrderDao.deleteById(id);
        return Result.success();
    }


    @Override
    public Result outHelpOrder(Long id) {
        HelpOrder helpOrder = helpOrderDao.selectById(id);
        if (helpOrder.getStatus() != 0 && helpOrder.getStatus() != 1 && helpOrder.getStatus() != 2) {
            return Result.error("当前状态不允许取消！");
        }
        FixedClassify fixedClassify = fixedClassifyService.getById(helpOrder.getFixedClassifyId());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date = sdf.format(new Date());
        if (helpOrder.getIsPay() == 1) {
            if (helpOrder.getPayWay() == null || helpOrder.getPayWay() == 1) {
                userMoneyService.updateMoney(1, helpOrder.getUserId(), helpOrder.getPayMoney());
            } else if (helpOrder.getPayWay() == 2) {
                //微信
                boolean refund = wxService.refund(helpOrder.getOrderNo(), helpOrder.getPayMoney());
                if (!refund) {
                    return Result.error("退款失败，请联系客服处理！");
                }
            } else {
                //支付宝
                String data = aliPayController.alipayRefund(helpOrder.getOrderNo(), helpOrder.getPayMoney());
                if (StringUtils.isNotBlank(data)) {
                    log.error(data);
                    JSONObject jsonObject = JSON.parseObject(data);
                    JSONObject alipay_trade_refund_response = jsonObject.getJSONObject("alipay_trade_refund_response");
                    String code1 = alipay_trade_refund_response.getString("code");
                    if (!"10000".equals(code1)) {
                        return Result.error("退款失败！" + alipay_trade_refund_response.getString("sub_msg"));
                    }
                } else {
                    return Result.error("退款失败！");
                }
            }
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(helpOrder.getUserId());
            userMoneyDetails.setTitle("[剪辑需求退款]：" + fixedClassify.getClassifyName());
            userMoneyDetails.setContent("剪辑需求已原路退款：" + helpOrder.getPayMoney());
            userMoneyDetails.setType(1);
            userMoneyDetails.setMoney(helpOrder.getPayMoney());
            userMoneyDetails.setCreateTime(date);
            userMoneyDetailsService.save(userMoneyDetails);
        }

        helpOrder.setStatus(5);
        helpOrderDao.updateById(helpOrder);

        if (helpOrder.getTaskType() == 2) {
            List<HelpBidding>  helpBiddingList = biddingService.getOfferUserList(helpOrder.getId(), null);
            for(HelpBidding helpBidding:helpBiddingList){
                helpBidding.setStatus(2);
                biddingService.updateById(helpBidding);
            }
        }


        UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
        String value = commonInfoService.findOne(312).getValue();
        if (StringUtils.isNotBlank(userEntity.getOpenId())) {
            List<String> msgList = new ArrayList<>();
            msgList.add(helpOrder.getOrderNo());
            msgList.add(fixedClassify.getClassifyName());
            msgList.add("订单已取消");
            msgList.add(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
            msgList.add("订单已被取消");
            SenInfoCheckUtil.sendMsg(userEntity.getOpenId(), value, 1, msgList, 4,helpOrder.getId());
        }
        if (StringUtils.isNotEmpty(userEntity.getClientid())) {
            userService.pushToSingle(helpOrder.getOrderNo(), "订单已取消", userEntity.getClientid());
        }

        if(helpOrder.getCouponId()!=null){
            TbCouponUser couponUser = couponUserService.getById(helpOrder.getCouponId());
            couponUser.setStatus(0);
            couponUserService.updateById(couponUser);
        }

        if (helpOrder.getHelpTakeId() != null) {
            HelpTake helpTake = helpTakeService.selectHelpTakeById(helpOrder.getHelpTakeId());
            if(helpTake!=null){
                helpTake.setStatus(4);
                helpTakeService.updateById(helpTake);
                UserEntity riderUserEntity = userService.selectUserById(helpTake.getUserId());

                if (riderUserEntity.getClientid() != null) {
                    userService.pushToSingle("剪辑需求", "您的剪辑需求：" + fixedClassify.getClassifyName() + "，已经取消！", riderUserEntity.getClientid());
                }
                MessageInfo messageInfo = new MessageInfo();
                messageInfo.setContent("您的剪辑需求：" + fixedClassify.getClassifyName() + "，已经取消！");
                messageInfo.setTitle("剪辑需求");
                messageInfo.setState(String.valueOf(5));
                messageInfo.setUserName(riderUserEntity.getUserName());
                messageInfo.setUserId(String.valueOf(riderUserEntity.getUserId()));
                messageService.saveBody(messageInfo);
            }
        }
        return Result.success();
    }

    @Override
    public HelpOrder selectHelpOrderById(Long helpOrderId, Long userId, Long userIds,String longitude,String latitude) {
        HelpOrder helpOrder = helpOrderDao.selectById(helpOrderId);
        if(helpOrder.getMoney()!=null && helpOrder.getMoney().doubleValue()>0){
            helpOrder.setRateMoney(helpOrder.getMoney());
            if(helpOrder.getPaySumMoney()!=null){
                helpOrder.setSumRateMoney(helpOrder.getPaySumMoney());
            }
        }
        if (userIds!=null){
            UserEntity user = userService.getById(userIds);
            if(helpOrder.getMoney()!=null && helpOrder.getMoney().doubleValue()>0){
                helpOrder.setRateMoney(user.getRate().multiply(helpOrder.getMoney()).setScale(2,BigDecimal.ROUND_DOWN));
                if(helpOrder.getPaySumMoney()!=null){
                    helpOrder.setSumRateMoney(user.getRate().multiply(helpOrder.getPaySumMoney()).setScale(2,BigDecimal.ROUND_DOWN));
                }
            }

            /*helpOrder.setRateMoney(helpOrder.getMoney());
            if(helpOrder.getPaySumMoney()!=null){
                helpOrder.setSumRateMoney(helpOrder.getPaySumMoney());
            }*/
        }
        List<RepairRecord> repairRecord = repairRecordService.list(new QueryWrapper<RepairRecord>().eq("order_type", 1).eq("order_no", helpOrder.getOrderNo()));
        if (repairRecord.size()>0) {
            helpOrder.setIsRepair(1);
        } else {
            helpOrder.setIsRepair(0);
        }

        FixedClassify childrenClassify = classifyService.getById(helpOrder.getFixedClassifyId());
        FixedClassify parentClassify = classifyService.getById(childrenClassify.getParentId());
        helpOrder.setFixedClassifyName(parentClassify.getClassifyName() + "/" + childrenClassify.getClassifyName());
        helpOrder.setServiceName(childrenClassify.getClassifyName());
        helpOrder.setFixedClassImg(childrenClassify.getImg());
        UserEntity userEntity = userService.selectUserById(helpOrder.getUserId());
        helpOrder.setUser(userEntity);
        HelpTake helpTake = helpTakeService.selectHelpTakeById(helpOrder.getHelpTakeId());
        if (helpTake != null) {
            helpOrder.setHelpTake(helpTake);
        }
        if (helpOrder.getTaskType() != null && helpOrder.getTaskType() == 2) {
            if (helpOrder.getUserId().equals(userId)) {
                helpOrder.setBiddingList(biddingService.getOfferUserList(helpOrder.getId(), null));
            } else {

                List<HelpBidding> helpBiddingList = biddingService.getOfferUserList(helpOrder.getId(), userId);
                for (HelpBidding helpBidding : helpBiddingList) {
                    //如果有已雇佣的师傅，则其他师傅被排除掉
                    if (helpBidding.getStatus() == 1) {
                        helpBiddingList.removeIf(next -> next.getStatus() != 1);
                        break;
                    }

                }
                helpOrder.setBiddingList(helpBiddingList);
            }

        }

        if(helpTake!=null){
            Object money = helpOrder.getPaySumMoney();
            if(money!=null){
                money = helpOrder.getSumRateMoney();
            }else{
                money = helpOrder.getRateMoney();
            }

            if("2".equals(String.valueOf(helpOrder.getTaskType()))){
                if(helpTake!=null){
                    BigDecimal moneys = helpTake.getMoney();
                    helpOrder.setRateMoney(moneys);
                    money = moneys;
                }

            }
            if(!"3".equals(String.valueOf(helpTake.getStatus()))){
                if(money!=null){
                    Object refundSumMoney = helpOrder.getRefundSumMoney();
                    if(refundSumMoney!=null){
                        BigDecimal subtract = new BigDecimal(String.valueOf(money)).subtract(new BigDecimal(String.valueOf(refundSumMoney)));
                        money = helpOrder.getPaySumMoney();
                        if(money!=null){
                            helpOrder.setSumRateMoney(subtract);
                        }else{
                            helpOrder.setRateMoney(subtract);
                        }
                    }
                }
            }else{
                if(money!=null){
                    BigDecimal moneys = helpOrder.getPaySumMoney();
                    if(moneys!=null){
                        helpOrder.setSumRateMoney(new BigDecimal(String.valueOf(money)));
                    }else{
                        helpOrder.setRateMoney(new BigDecimal(String.valueOf(money)));
                    }
                }
            }
        }
        return helpOrder;
    }


    private String getGeneralOrder() {
        Date date = new Date();
        String newString = String.format("%0" + 4 + "d", (int) ((Math.random() * 9 + 1) * 1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(date);
        return format + newString;
    }

    @Override
    public Integer selectOrdersCountStatisticsByYear(Integer flag,String time,Integer status){
        return baseMapper.selectOrdersCountStatisticsByYear(flag, time, status);
    }

    @Override
    public Integer selectHelpCountByUserIdAndRiderUserId(Long userId,Long riderUserId){
        return baseMapper.selectHelpCountByUserIdAndRiderUserId(userId, riderUserId);
    }

    @Override
    public Integer selectHelpOrderCountByStatusAndTime(String time,Integer flag,Integer state){
        return baseMapper.selectHelpOrderCountByStatusAndTime(time, flag, state);
    }


    @Override
    public Double selectHelpOrderMoneyByStatusAndTime(String time,Integer flag,Integer payWay){
        return baseMapper.selectHelpOrderMoneyByStatusAndTime(time, flag, payWay);
    }

}

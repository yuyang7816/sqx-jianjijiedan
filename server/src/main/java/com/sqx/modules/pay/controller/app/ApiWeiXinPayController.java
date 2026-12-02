package com.sqx.modules.pay.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.bidding.entity.HelpBidding;
import com.sqx.modules.bidding.service.HelpBiddingService;
import com.sqx.modules.pay.dao.PayDetailsDao;
import com.sqx.modules.pay.entity.PayDetails;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.task.dao.HelpOrderDao;
import com.sqx.modules.task.entity.HelpOrder;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;

/**
 * @author fang
 * @date 2020/2/26
 */
@RestController
@Api(value = "微信支付", tags = {"微信支付"})
@RequestMapping("/app/wxPay")
@Slf4j
public class ApiWeiXinPayController {

    @Autowired
    private WxService wxService;
    @Autowired
    private HelpBiddingService biddingService;
    @Autowired
    private HelpOrderDao helpOrderDao;
    @Autowired
    private TbCouponUserService couponUserService;

    @Login
    @ApiOperation("微信app支付充值订单")
    @PostMapping("/payAppOrder")
    public Result payAppOrder(Long id, HttpServletRequest request) throws Exception {
        return wxService.payOrder(id,1,request);
    }


    @Login
    @ApiOperation("微信jsapi支付充值订单")
    @PostMapping("/wxPayJsApiOrder")
    public Result wxPayJsApiOrder(Long orderId, HttpServletRequest request) throws Exception {
        return wxService.payOrder(orderId,3,request);
    }


    @Login
    @ApiOperation("微信公众号支付充值订单")
    @PostMapping("/wxPayMpOrder")
    public Result wxPayMpOrder(Long orderId, HttpServletRequest request) throws Exception {
        return wxService.payOrder(orderId,2,request);
    }

    @Login
    @ApiOperation("微信公众号支付充值订单")
    @PostMapping("/wxPayH5Order")
    public Result wxPayH5Order(Long orderId, HttpServletRequest request) throws Exception {
        return wxService.payOrder(orderId,4,request);
    }

    @Login
    @ApiOperation("微信开通会员")
    @PostMapping("/payMember")
    public Result payMember(@RequestAttribute Long userId,Long vipId,Integer classify, HttpServletRequest request) throws Exception {
        return wxService.wxPayMember(vipId,userId,classify,request);
    }

    @Login
    @ApiOperation("支付剪辑需求")
    @PostMapping("/wxPayHelpOrder")
    public Result wxPayHelpOrder(Long relationId,Long orderId,Integer classify,Long couponId, HttpServletRequest request) throws Exception {
        HelpOrder helpOrder = helpOrderDao.selectById(orderId);
        if(relationId!=null){
            HelpBidding bidding = biddingService.getById(relationId);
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
                helpOrder.setCouponId(couponId);
                couponUser.setStatus(1);
            }
            bidding.setOfferMoney(price);
            helpOrder.setRelationId(bidding.getBiddingId());
            helpOrder.setCommission(bidding.getOfferMoney());
        }
        return wxService.wxPayHelpOrder(relationId,helpOrder,classify,request);
    }

    @Login
    @ApiOperation("微信支付缴纳保证金")
    @PostMapping("/paySafetyMoney")
    public Result wxPaySafetyMoney(@RequestAttribute Long userId, Integer classify,Integer type, BigDecimal money, HttpServletRequest request) throws Exception {
        return wxService.wxPaySafetyMoney(userId, classify,money,type,request);
    }

    @Login
    @ApiOperation("支付优惠券包")
    @PostMapping("/payCouponList")
    public Result payCouponList(Long couponListId,@RequestAttribute Long userid, Integer classify, HttpServletRequest request) throws Exception {
        return wxService.wxPayCouponList(couponListId,userid,classify,request);
    }


    @PostMapping("/notify")
    @ApiOperation("微信回调")
    public String wxPayNotify(HttpServletRequest request) {
        String resXml = "";
        try {
            InputStream inputStream = request.getInputStream();
            //将InputStream转换成xmlString
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line + "\n");
                }
            } catch (IOException e) {
                log.info(e.getMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            resXml = sb.toString();
            String result = wxService.payBack(resXml,1);
            log.info("成功");
            log.info(result);

            return result;
        } catch (Exception e) {
            log.info("微信手机支付失败:" + e.getMessage());
            String result = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
            log.info("失败");
            log.info(result);
            return result;
        }
    }

    @PostMapping("/notifyJsApi")
    @ApiOperation("微信回调")
    public String notifyJsApi(HttpServletRequest request) {
        String resXml = "";
        try {
            InputStream inputStream = request.getInputStream();
            //将InputStream转换成xmlString
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line + "\n");
                }
            } catch (IOException e) {
                log.info(e.getMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            resXml = sb.toString();
            String result = wxService.payBack(resXml,3);
            log.info("成功");
            log.info(result);
            return result;
        } catch (Exception e) {
            log.info("微信手机支付失败:" + e.getMessage());
            String result = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
            log.info("失败");
            log.info(result);
            return result;
        }
    }

    @PostMapping("/notifyMp")
    @ApiOperation("微信回调")
    public String notifyMp(HttpServletRequest request) {
        String resXml = "";
        try {
            InputStream inputStream = request.getInputStream();
            //将InputStream转换成xmlString
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line + "\n");
                }
            } catch (IOException e) {
                log.info(e.getMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            resXml = sb.toString();
            String result = wxService.payBack(resXml,2);
            log.info("成功");
            log.info(result);
            return result;
        } catch (Exception e) {
            log.info("微信手机支付失败:" + e.getMessage());
            String result = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
            log.info("失败");
            log.info(result);
            return result;
        }
    }

}

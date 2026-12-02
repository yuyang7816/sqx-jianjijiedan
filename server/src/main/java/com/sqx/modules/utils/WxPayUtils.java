package com.sqx.modules.utils;

import cn.hutool.core.util.CharsetUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.HmacAlgorithm;
import cn.hutool.json.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.utils.wx.SignType;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.core.RSAPublicKeyConfig;
import com.wechat.pay.java.core.http.*;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


/**
 * @author fang
 * @date 2020/12/10
 */
@Slf4j
@Component
public class WxPayUtils {

    private static final String FIELD_SIGN = "sign";

    public static final String WX_COM_DO_TRANS_URL = "https://api.mch.weixin.qq.com/mmpaymkttransfers/promotion/transfers";


    // 这里使用静态，让 service 属于类
    private static CommonInfoService commonInfoService;

    // 注入的时候，给类的 service 注入
    @Autowired
    public void setWxChatContentService(CommonInfoService commonInfoService) {
        WxPayUtils.commonInfoService = commonInfoService;
    }
    private static final OkHttpClient okHttpClient = new OkHttpClient();

    private static RSAPublicKeyConfig build=null;

    /**
     * 创建签名
     * @param map 方法
     * @param paterNerkey api密钥
     * @return
     */
    public static String createSign(Map<String, Object> map, String paterNerkey) {
        return createSign(map, paterNerkey, SignType.MD5);
    }

    public static String createSign(Map<String, Object> map, String partnerKey, SignType signType) {
        map.remove(FIELD_SIGN);

        String sign = createLinkString(map, "&");

        String SignTemp = sign += "&key=" + partnerKey;

        if (signType == SignType.MD5) {
            return md5(SignTemp).toUpperCase();
        } else {
            return hmacSha256(SignTemp, partnerKey).toUpperCase();
        }

    }

    /**
     * 生成MD5字符串
     * SecureUtil 来自 hutool
     * @param data 数据
     * @return MD5字符串
     */
    public static String md5(String data) {
        return SecureUtil.md5(data);
    }

    /**
     * 生成16进制的 sha256 字符串
     * SecureUtil 来自 hutool
     * @param data 数据
     * @param key  密钥
     * @return sha256 字符串
     */
    public static String hmacSha256(String data, String key) {
        return SecureUtil.hmac(HmacAlgorithm.HmacSHA256, key).digestHex(data, CharsetUtil.UTF_8);
    }

    /**
     * 排序并拼接
     * @param map 需要排序并拼接的map
     * @param delimiter 拼接符
     * @return 拼接字符串
     */
    public static String createLinkString(Map<String, Object> map, String delimiter) {
        List<String> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);

        String sign = keys.stream()
                .filter(k -> !Objects.isNull(map.get(k)))
                .map(key -> {
                    return key + "=" + map.get(key).toString();
                })
                .collect(Collectors.joining(delimiter));

        return sign;
    }


    public static String generateNonceStr() {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, 32);
    }

    public static String getGeneralOrder(){
        Date date=new Date();
        String newString = String.format("%0"+4+"d", (int)((Math.random()*9+1)*1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(date);
        return format+newString;
    }

    /**
     * 发起转账
     *
     * @param outBillNo 商户单号
     * @param openId    openId
     * @param amount    转账金额（单位：分）
     */
    public static String createTransferBills(String outBillNo,String appId, String openId,Long amount) {
        HttpClient httpClient = new DefaultHttpClientBuilder()
                .config(rsaAutoCertificateConfig())
                .okHttpClient(okHttpClient)
                .build();
        HttpHeaders headers = new HttpHeaders();
        headers.addHeader("Accept", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Content-Type", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Wechatpay-Serial", commonInfoService.findOne(630).getValue());

        JSONObject json = new JSONObject();
        // 商户AppID
        json.put("appid", appId);
        // 商户单号
        json.put("out_bill_no", outBillNo);
        // 转账场景ID
        json.put("transfer_scene_id", "1005");
        // 收款用户OpenID
        json.put("openid", openId);
        // 转账金额（单位：分）
        json.put("transfer_amount", amount);
        // 转账备注
        json.put("transfer_remark",commonInfoService.findOne(12).getValue() );
        // 回调通知地址
        //map.put("notify_url", "https://www.xxx.com/wechat/notify/transferNotify");
        // 用户收款感知
        json.put("user_recv_perception", "劳务报酬");
        // 转账场景报备信息
        JSONArray jsonArray = new JSONArray();
        jsonArray.add(new JSONObject().fluentPut("info_type", "岗位类型").fluentPut("info_content", "推广员"));
        jsonArray.add(new JSONObject().fluentPut("info_type", "报酬说明").fluentPut("info_content", "推广用户报酬"));
        json.put("transfer_scene_report_infos", jsonArray);

        JsonRequestBody build = new JsonRequestBody.Builder()
                .body(json.toJSONString())
                .build();
        HttpRequest executeSendGetHttpRequest = new HttpRequest.Builder()
                .httpMethod(HttpMethod.POST)
                .url("https://api.mch.weixin.qq.com/v3/fund-app/mch-transfer/transfer-bills")
                .headers(headers)
                .body(build)
                .build();
        try {
            HttpResponse<JSONObject> execute = httpClient.execute(executeSendGetHttpRequest, JSONObject.class);
            JSONObject responseBody = execute.getServiceResponse();
            log.info("发起转账返回：{}", responseBody.toJSONString());
            return responseBody.toJSONString();
        } catch (Exception e) {
            e.printStackTrace();
            log.info("发起转账报错返回：", e);
        }
        return null;
    }

    /**
     * 撤销转账
     *
     * @param outBillNo 商户单号
     */
    public static String fundTransferBills(String outBillNo) {

        HttpClient httpClient = new DefaultHttpClientBuilder()
                .config(rsaAutoCertificateConfig())
                .okHttpClient(okHttpClient)
                .build();
        HttpHeaders headers = new HttpHeaders();
        headers.addHeader("Accept", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Content-Type", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Wechatpay-Serial", commonInfoService.findOne(630).getValue());
        JSONObject json=new JSONObject();
        JsonRequestBody build = new JsonRequestBody.Builder()
                .body(json.toJSONString())
                .build();
        HttpRequest executeSendGetHttpRequest = new HttpRequest.Builder()
                .httpMethod(HttpMethod.POST)
                .url("https://api.mch.weixin.qq.com/v3/fund-app/mch-transfer/transfer-bills/out-bill-no/"+outBillNo+"/cancel")
                .headers(headers)
                .body(build)
                .build();
        try {

            HttpResponse<JSONObject> execute = httpClient.execute(executeSendGetHttpRequest, JSONObject.class);
            JSONObject responseBody = execute.getServiceResponse();
            log.info("撤销转账返回：{}", responseBody.toJSONString());
            return responseBody.toJSONString();
        } catch (Exception e) {
            e.printStackTrace();
            log.info("撤销转账返回报错：", e);
        }
        return null;
    }

    /**
     * 查询转账信息
     *
     * @param outBillNo 商户单号
     */
    public static String selectTransferBills(String outBillNo) {
        HttpClient httpClient = new DefaultHttpClientBuilder()
                .config(rsaAutoCertificateConfig())
                .okHttpClient(okHttpClient)
                .build();
        HttpHeaders headers = new HttpHeaders();
        headers.addHeader("Accept", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Content-Type", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Wechatpay-Serial", commonInfoService.findOne(630).getValue());
        HttpRequest executeSendGetHttpRequest = new HttpRequest.Builder()
                .httpMethod(HttpMethod.GET)
                .url("https://api.mch.weixin.qq.com/v3/fund-app/mch-transfer/transfer-bills/out-bill-no/"+outBillNo)
                .headers(headers)
                .build();
        try {
            HttpResponse<JSONObject> execute = httpClient.execute(executeSendGetHttpRequest, JSONObject.class);
            JSONObject responseBody = execute.getServiceResponse();
            log.info("发起查询转账信息返回：{}", responseBody.toJSONString());
            return responseBody.toJSONString();
        } catch (Exception e) {
            e.printStackTrace();
            log.info("发起查询转账信息报错返回：", e);
        }
        return null;
    }


    /**
     * API安全加密配置
     */
    private static RSAPublicKeyConfig rsaAutoCertificateConfig() {
        if(build==null){
            RSAPublicKeyConfig builds = new RSAPublicKeyConfig.Builder()
                    .merchantId(commonInfoService.findOne(76).getValue()) //微信支付的商户号
                    .privateKeyFromPath(commonInfoService.findOne(629).getValue()) // 商户API证书私钥的存放路径
                    .publicKeyFromPath(commonInfoService.findOne(820).getValue()) //微信支付公钥的存放路径
                    .publicKeyId(commonInfoService.findOne(821).getValue()) //微信支付公钥ID
                    .merchantSerialNumber(commonInfoService.findOne(630).getValue()) //商户API证书序列号
                    .apiV3Key(commonInfoService.findOne(631).getValue()) //APIv3密钥
                    .build();
            build=builds;
        }
        return build;
    }



    /*public static void main(String[] args) {
        //String outBillNo, String openId,Long amount
        createTransferBills("1628933411753","otlsY5fd7feZKE1irYL8rMLQ8NMg",1L);
    }*/

}
/*
 Navicat Premium Data Transfer

 Source Server         : 服务器
 Source Server Type    : MySQL
 Source Server Version : 50744
 Source Host           : 127.0.0.1:3306
 Source Schema         : jjjiedan

 Target Server Type    : MySQL
 Target Server Version : 50744
 File Encoding         : 65001

 Date: 23/11/2026 17:56:33
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for address
-- ----------------------------
DROP TABLE IF EXISTS `address`;
CREATE TABLE `address`  (
  `address_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '地址id',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '电话',
  `province` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '区',
  `details_address` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '详细地址',
  `is_default` int(11) NULL DEFAULT NULL COMMENT '是否是默认地址 0 否 1是',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '时间',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `longitude` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '经度',
  `latitude` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '纬度',
  PRIMARY KEY (`address_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 412 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of address
-- ----------------------------

-- ----------------------------
-- Table structure for adverti
-- ----------------------------
DROP TABLE IF EXISTS `adverti`;
CREATE TABLE `adverti`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '广告id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `img_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片路径',
  `link_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '页面路由',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of adverti
-- ----------------------------
INSERT INTO `adverti` VALUES (1, '2025-04-29 10:13:53', 'https://ysx.xianmxkj.com/file/uploadPath/2023/10/25/27c0c47503d0b557138ec79888683d19.png', '/pages/index/mian');

-- ----------------------------
-- Table structure for app
-- ----------------------------
DROP TABLE IF EXISTS `app`;
CREATE TABLE `app`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'app升级配置',
  `android_wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '安卓升级地址',
  `create_at` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '创建时间',
  `des` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `ios_version` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '苹果版本',
  `ios_wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '苹果升级地址',
  `method` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '是否强制升级',
  `version` varchar(600) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '安卓版本',
  `wgt_url` varchar(600) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL COMMENT '通用下载地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of app
-- ----------------------------
INSERT INTO `app` VALUES (5, 'https://www.pgyer.com/hb2v', '2020-07-20 18:35:00', '升级', '   ', '', 'false', '1.0.0', 'https://www.pgyer.com/hb2v');

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'bannerid',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `image_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片地址',
  `state` int(2) NULL DEFAULT NULL COMMENT '状态1正常2隐藏',
  `classify` int(2) NULL DEFAULT NULL COMMENT '分类1banner图2金刚区分类',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '跳转地址 ',
  `sort` int(4) NULL DEFAULT NULL COMMENT '顺序',
  `describes` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 89 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (3, '2025-12-22 17:31:57', '轮播', 'https://jianji.xianmaxiong.com/file/uploadPath/2025/12/22/0ffd1e2bb06c2bf47bafaea5318977a3.png', 1, 1, 'https://shegnqx.oss-cn-beijing.aliyuncs.com/20200804/47ba8f7ed92a4cc79ae5d514cd61f8d4.png', 3, '轮播');
INSERT INTO `banner` VALUES (10, '2024-11-13 16:21:56', '灯具安装', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/f68a23521c440e6bd4a06e0bfead0122.png', 1, 2, '/pages/index/game/myOrder?oneFixedClassifyId=27&twoFixedClassifyId=28&name=灯具安装', NULL, '灯具安装');
INSERT INTO `banner` VALUES (11, '2024-11-13 16:21:56', '优惠专区', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/9038d3fe57777993bbd29f083e4419af.png', 1, 2, '/pages/index/game/lowTaking?name=优惠专区', NULL, '优惠专区');
INSERT INTO `banner` VALUES (12, '2025-03-20 10:15:27', '保姆月嫂', 'https://jzsf.xianmxkj.com/file/uploadPath/2025/03/20/056abb265eeea0cfb3621e68daf927ad.png', 1, 2, '/pages/index/game/myOrder?oneFixedClassifyId=6&twoFixedClassifyId=28&name=保姆月嫂', NULL, '保姆月嫂');
INSERT INTO `banner` VALUES (13, '2024-11-06 20:13:07', '奢品养护', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/16947f537f8e7eadab5b67ee7a07d282.png', 1, 2, '/pages/index/game/myOrder?parentId=4&classparentId=4&name=奢品养护', NULL, '奢品养护');
INSERT INTO `banner` VALUES (15, '2024-11-06 20:13:07', '家访洗护', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/c3fe17128b4f781a2b8526ca828d09b5.png', 1, 2, '/pages/index/game/myOrder?parentId=5&classparentId=5&name=家访洗护', NULL, '家访洗护');
INSERT INTO `banner` VALUES (19, '2023-02-13 16:23:24', '邀请背景图', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2023/02/13/9d3506271f4d15c139a69c0c35de6d49.png', 1, 5, 'https://peiwan.xianmxkj.com', NULL, '邀请背景图');
INSERT INTO `banner` VALUES (20, '2024-11-06 20:13:07', '家居护理', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/6a37ae02fb29953eaa47c85c9c9fef19.png', 1, 2, '/pages/index/game/myOrder?parentId=6&classparentId=6&name=家居护理', NULL, '家居护理');
INSERT INTO `banner` VALUES (21, '2024-11-06 20:13:07', '家电维修', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/e05c1513891e360b38633efdbda178dc.png', 1, 2, '/pages/index/game/myOrder?parentId=7&classparentId=7&name=家电维修', NULL, '家电维修');
INSERT INTO `banner` VALUES (22, '2024-11-06 20:13:07', '水电维修', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/a8aa98c52b25696233534b9ffe70718a.png', 1, 2, '/pages/index/game/myOrder?parentId=8&classparentId=8&name=水电维修', NULL, '水电维修');
INSERT INTO `banner` VALUES (23, '2024-11-06 20:13:07', '管道疏通', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/06/739a79f4bf3c08d8e584806fc48e706f.png', 1, 2, '/pages/index/game/myOrder?parentId=9&classparentId=9&name=管道疏通', NULL, '管道疏通');
INSERT INTO `banner` VALUES (24, '2024-11-13 16:21:56', '中式收纳', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/b2088f865e479b99d230b77c446fabe8.png', 1, 2, '/pages/index/game/myOrder?oneFixedClassifyId=26&twoFixedClassifyId=37&name=中式收纳', NULL, '中式收纳');
INSERT INTO `banner` VALUES (25, '2022-10-20 17:13:49', '任务轮播', 'https://jiazheng.xianmxkj.com/file/uploadPath/2022/10/20/ced714ecc969dba493a4f72fc20e4e06.png', 1, 7, '', NULL, '');
INSERT INTO `banner` VALUES (26, '2024-01-10 09:40:00', '窗帘衣架', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/a153104f6cbcfe7147c19d64dd1d8c62.png', 1, 2, '/pages/index/game/myOrder?parentId=1&classparentId=1&name=窗帘衣架', NULL, '窗帘衣架');
INSERT INTO `banner` VALUES (28, '2024-01-10 09:40:00', '厨卫洁具', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/fe6623a42537454bd358435eace7ee58.png', 1, 2, '/pages/index/game/myOrder?parentId=2&classparentId=2&name=厨卫洁具', NULL, '厨卫洁具');
INSERT INTO `banner` VALUES (29, '2024-01-10 09:40:00', '门窗五金', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/f6bfb3e64eaff1c2fcda3225c772125d.png', 1, 2, '/pages/index/game/myOrder?parentId=24&classparentId=24&name=门窗五金', NULL, '门窗五金');
INSERT INTO `banner` VALUES (30, '2024-01-10 09:40:00', '电路灯具', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/edd0f87644d0cbd27e668f578aff0ae0.png', 1, 2, '/pages/index/game/myOrder?parentId=4&classparentId=4&name=电路灯具', NULL, '电路灯具');
INSERT INTO `banner` VALUES (31, '2024-01-10 09:40:00', '文体器材', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/9c7037318944ad025d8c3e9b593f6b5e.png', 1, 2, '/pages/index/game/myOrder?parentId=5&classparentId=5&name=文体器材', NULL, '文体器材');
INSERT INTO `banner` VALUES (32, '2024-01-10 09:40:00', '折旧服务', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/982025de76396122d99a4c448f903fb1.png', 1, 2, '/pages/index/game/myOrder?parentId=6&classparentId=6&name=折旧服务', NULL, '折旧服务');
INSERT INTO `banner` VALUES (33, '2024-01-10 09:40:00', '办公设备', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/e8a9b6b44d90de871b1807532eb2bba8.png', 1, 2, '/pages/index/game/myOrder?parentId=7&classparentId=7&name=办公设备', NULL, '办公设备');
INSERT INTO `banner` VALUES (34, '2024-01-10 09:40:00', '搬家拉货', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/61abf54ae291b606915fe30801918ebf.png', 1, 2, '/pages/index/game/myOrder?parentId=8&classparentId=8&name=搬家拉货', NULL, '搬家拉货');
INSERT INTO `banner` VALUES (35, '2024-01-10 09:40:00', '旧物处理', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/88f7a5af3d20ed0bf3ed5c5dc25cbdc9.png', 1, 2, '/pages/index/game/myOrder?parentId=13&&classparentId=13&name=旧物处理', NULL, '旧物处理');
INSERT INTO `banner` VALUES (73, '2024-01-10 09:40:00', '全部服务', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/046292688bd08c4b8b152b36e1260884.png', 1, 2, '全部服务', NULL, '全部服务');
INSERT INTO `banner` VALUES (74, '2024-01-10 09:40:00', '优惠专区', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/edcf4007f1997bf912b0d4ad34680116.png', 1, 3, '/pages/index/game/lowTaking', NULL, '优惠专区');
INSERT INTO `banner` VALUES (75, '2025-08-28 14:07:40', '8', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/7b0725458c2a8c9cb1469b9eedefe392.png', 2, 1, '/my/setting/RichText', NULL, '-8');
INSERT INTO `banner` VALUES (76, '2024-01-10 09:40:00', '推荐商家', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/d3dbbda1787b1a93c1b260dadec9a622.png', 1, 3, '/package/pages/shop/index', NULL, '推荐商家');
INSERT INTO `banner` VALUES (77, '2024-01-10 09:40:00', '推荐师傅', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/bd366f93f74aef97084b259b03af63b7.png', 1, 3, '/package/pages/shop/sflist', NULL, '推荐师傅');
INSERT INTO `banner` VALUES (78, '2024-01-10 15:26:45', '-', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/10/514ee15a9fca5eb451373954154daa78.png', 1, 7, '-', NULL, '-');
INSERT INTO `banner` VALUES (79, '2024-07-29 15:55:13', '更多分类', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/07/29/0eab8f4a8e5b24da4e59214feb75acaf.png', 1, 2, '/pages/classification/classification', NULL, NULL);
INSERT INTO `banner` VALUES (80, '2026-01-29 17:03:03', '一口价', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/07/31e751d8d9920ae84251cbbcc0b394e7.png', 1, 10, '/package/pages/classification/index?renwu=1', NULL, '全国统一标准价，支付后，剪辑师立即接单 与客户预约上门服务');
INSERT INTO `banner` VALUES (81, '2026-01-29 17:03:03', '报价', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/07/a06527efd1b409ceaa3d228b4430f8ef.png', 1, 10, '/package/pages/classification/index?renwu=2&parentId=2', NULL, '全国统一标准价，支付后，剪辑师立即接单 与客户预约上门服务');
INSERT INTO `banner` VALUES (82, '2024-12-30 10:25:25', '悬赏', 'https://jiazheng9.0.xianmxkj.com/file/uploadPath/2024/11/07/b3f41c50986a110c510bc94246a0b4a1.png', 2, 10, '/package/pages/classification/index?renwu=3', NULL, '全国统一标准价，支付后，师傅立即接单 与客户预约上门服务');
INSERT INTO `banner` VALUES (83, '2025-08-28 14:07:40', '66', 'https://jzsf.xianmxkj.com/file/uploadPath/2025/03/17/4986fe7b791e56c27eff159e4be4ce64.jpg', 2, 1, NULL, NULL, '86');
INSERT INTO `banner` VALUES (84, '2024-03-27 21:26:45', '1', 'https://tu.mianyazuju.com/20240325/78b49a8884e1460f9ba35c601af2a39d.png', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (85, '2024-03-27 21:26:45', '2', 'https://tu.mianyazuju.com/20240325/8a1feb1c07f742d9abdce5bd05050c0b.png', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (86, '2024-03-27 21:26:45', '3', 'https://tu.mianyazuju.com/20240327/68c55cf5628845ec9c76ece9ff3b047b.jpg', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (87, '2024-03-27 21:26:45', '4', 'https://tu.mianyazuju.com/20240327/88e1bac305be47f7bd20e98562aa8d93.jpg', 1, 30, NULL, NULL, NULL);
INSERT INTO `banner` VALUES (88, '2024-03-27 21:26:45', '5', 'https://tu.mianyazuju.com/20240327/8147d1c34e8c457d93ec42b07eb998df.jpg', 1, 30, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for blacklist
-- ----------------------------
DROP TABLE IF EXISTS `blacklist`;
CREATE TABLE `blacklist`  (
  `blacklist_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '拉黑id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '拉黑用户id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '时间',
  PRIMARY KEY (`blacklist_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 107 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of blacklist
-- ----------------------------

-- ----------------------------
-- Table structure for cash_out
-- ----------------------------
DROP TABLE IF EXISTS `cash_out`;
CREATE TABLE `cash_out`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '申请提现id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请时间',
  `is_out` int(2) NULL DEFAULT NULL COMMENT '是否转账',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '提现金额',
  `out_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '转账时间',
  `relation_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '会员编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `zhifubao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `zhifubao_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝姓名',
  `order_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `state` int(11) NULL DEFAULT NULL COMMENT '状态 0待转账 1成功 -1退款',
  `refund` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `classify` int(11) NULL DEFAULT NULL COMMENT '提现方式 1支付宝 2微信小程序  3微信公众号',
  `rate` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '利息',
  `wx_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `user_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 182 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cash_out
-- ----------------------------

-- ----------------------------
-- Table structure for chat_content
-- ----------------------------
DROP TABLE IF EXISTS `chat_content`;
CREATE TABLE `chat_content`  (
  `chat_content_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '聊天内容id',
  `chat_conversation_id` int(11) NULL DEFAULT NULL COMMENT '聊天会话id',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `message_type` int(11) NULL DEFAULT NULL COMMENT '类型 1文字 2图片  3语音 4表情包  5位置 6订单 7服务',
  `width` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片宽度',
  `height` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片高度',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发送用户id',
  `status` int(11) NULL DEFAULT NULL COMMENT '0未读 1已读',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发送时间',
  `voice_length` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '语音秒数',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1495 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat_content
-- ----------------------------
INSERT INTO `chat_content` VALUES (1134, 506, '0.0.0', 1, NULL, NULL, 117320, 0, '2024-01-09 14:25:58', NULL);

-- ----------------------------
-- Table structure for chat_conversation
-- ----------------------------
DROP TABLE IF EXISTS `chat_conversation`;
CREATE TABLE `chat_conversation`  (
  `chat_conversation_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '聊天会话id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发送用户id',
  `focused_user_id` int(11) NULL DEFAULT NULL COMMENT '接受用户id',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `is_wx_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `is_send_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `user_type` int(255) NULL DEFAULT NULL COMMENT '1用户 2商家 3师傅',
  `is_delete` int(11) NULL DEFAULT NULL COMMENT '是否删除 1是',
  PRIMARY KEY (`chat_conversation_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 658 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat_conversation
-- ----------------------------

-- ----------------------------
-- Table structure for chats
-- ----------------------------
DROP TABLE IF EXISTS `chats`;
CREATE TABLE `chats`  (
  `chat_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `user_count` int(20) NULL DEFAULT 0 COMMENT '用户未读条数',
  `user_count2` int(20) NULL DEFAULT 0 COMMENT '好友未读条数',
  `user_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户头像',
  `user_head2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '好友头像',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(20) NULL DEFAULT NULL COMMENT '好友id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `user_name2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '好友昵称',
  `store_count` int(11) NULL DEFAULT 0 COMMENT '后台未读条数',
  `store_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '后台头像',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '总后台id(总后台传0',
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商户昵称',
  `user_type` int(255) NULL DEFAULT NULL COMMENT '1用户 2商家 3师傅',
  PRIMARY KEY (`chat_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4066 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chats
-- ----------------------------
INSERT INTO `chats` VALUES (1017, '2023-09-19 17:14:39', NULL, 0, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '省钱兄电竞', 0, '', 3);
INSERT INTO `chats` VALUES (4065, '2024-06-02 23:04:42', 0, 0, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2023/01/29/2cb37f4f8e57995fb1a0385ba3ed6ad8.jpg', NULL, 117468, NULL, '132****6541', NULL, 0, '码兄家政', 0, '', 1);

-- ----------------------------
-- Table structure for chats_content
-- ----------------------------
DROP TABLE IF EXISTS `chats_content`;
CREATE TABLE `chats_content`  (
  `chat_content_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会话内容id',
  `chat_id` bigint(20) NULL DEFAULT NULL COMMENT '会话Id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '聊天内容',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `send_type` bigint(20) NULL DEFAULT NULL COMMENT '消息来源（1用户消息 2好友消息）',
  `status` int(11) NULL DEFAULT 1 COMMENT '是否已读(1未读 2已读)',
  `type` int(1) NULL DEFAULT NULL COMMENT '类型（1文字 2图片 3链接）',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(20) NULL DEFAULT NULL COMMENT '好友id',
  `store_id` bigint(20) NULL DEFAULT NULL COMMENT '后台id（总后台传0）',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1685 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '聊天会话内容' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chats_content
-- ----------------------------

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `comment_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '评论id',
  `parent_id` int(11) NULL DEFAULT 0,
  `talk_id` int(11) NULL DEFAULT NULL COMMENT '动态id',
  `by_user_id` int(11) NULL DEFAULT NULL,
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容id',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '时间',
  `good_num` int(11) NULL DEFAULT NULL,
  `content_img` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `user_id_str` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `is_delete` int(11) NULL DEFAULT NULL,
  `is_recommend` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`comment_id`) USING BTREE,
  INDEX `talk_id`(`talk_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3814 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of comment
-- ----------------------------
INSERT INTO `comment` VALUES (1021, 1014, 55381, NULL, 1829, 'DD', '2024-04-09 18:19:16', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for common_info
-- ----------------------------
DROP TABLE IF EXISTS `common_info`;
CREATE TABLE `common_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '配置文件id',
  `create_at` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '创建时间',
  `max` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL,
  `min` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '配置文件名称',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型',
  `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '值',
  `condition_from` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '分类',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 854 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of common_info
-- ----------------------------
INSERT INTO `common_info` VALUES (1, '2023-05-05 10:51:15', NULL, '客服二维码', 1, '', 'image');
INSERT INTO `common_info` VALUES (2, '2020-02-21 21:17:17', NULL, '公众号二维码', 2, '', 'image');
INSERT INTO `common_info` VALUES (3, '2020-02-21 21:17:17', NULL, '官方邀请码', 3, '', 'xitong');
INSERT INTO `common_info` VALUES (4, '2020-02-21 21:17:17', NULL, '注册邀请码必填', 4, '', 'kaiguans');
INSERT INTO `common_info` VALUES (6, '2023-01-28 11:22:24', NULL, '微信公众号APPID	', 5, '', 'weixin');
INSERT INTO `common_info` VALUES (7, '2023-04-03 19:55:04', NULL, '短信签名', 6, '', 'duanxin');
INSERT INTO `common_info` VALUES (16, '2020-02-25 20:43:38', NULL, '微信公众号秘钥	', 21, '', 'weixin');
INSERT INTO `common_info` VALUES (17, '2020-02-25 20:43:59', NULL, '公众号Token', 16, '', 'weixin');
INSERT INTO `common_info` VALUES (18, '2020-02-25 20:44:15', NULL, '公众号EncodingAESKey	', 17, '', 'weixin');
INSERT INTO `common_info` VALUES (19, '2025-12-22 16:40:57', NULL, '用户端h5域名配置', 19, '', 'xitong');
INSERT INTO `common_info` VALUES (20, '2025-12-22 16:40:39', NULL, '后台管理平台域名配置	', 20, '', 'xitong');
INSERT INTO `common_info` VALUES (22, '2023-08-26 14:25:16', NULL, '短信服务商（1 腾讯云 2 阿里云 3短信宝）', 79, '', 'duanxin');
INSERT INTO `common_info` VALUES (23, '2023-04-03 20:01:13', NULL, '后台服务名称	', 12, '', 'xitong');
INSERT INTO `common_info` VALUES (27, '2020-03-09 20:46:10', NULL, '用户端apk下载地址', 25, '', 'xitong');
INSERT INTO `common_info` VALUES (33, '2021-03-15 21:19:27', NULL, '腾讯云短信clientId	', 31, '', 'duanxin');
INSERT INTO `common_info` VALUES (34, '2020-03-28 00:47', NULL, '腾讯云短信clientSecret	', 32, '', 'duanxins');
INSERT INTO `common_info` VALUES (47, '2023-04-03 20:04:24', NULL, '微信小程序APPID', 45, '', 'weixin');
INSERT INTO `common_info` VALUES (48, '2023-04-03 20:04:36', NULL, '微信小程序秘钥', 46, '', 'weixin');
INSERT INTO `common_info` VALUES (51, '2020-03-29 00:21', NULL, '分享安卓下载地址', 49, '', 'xitong');
INSERT INTO `common_info` VALUES (52, '2020-03-29 00:21', NULL, '分享苹果下载地址', 50, '', 'xitong');
INSERT INTO `common_info` VALUES (58, '2024-05-10 09:37:47', NULL, '开启微信登录', 53, '', 'kaiguan');
INSERT INTO `common_info` VALUES (69, '2020-06-04 16:34', NULL, 'APP用户端消息推送PushAppKey', 60, '', 'push');
INSERT INTO `common_info` VALUES (70, '2020-06-04 16:34', NULL, 'APP用户端消息推送PushAppId', 61, '', 'push');
INSERT INTO `common_info` VALUES (71, '2020-06-04 16:34', NULL, 'APP用户端消息推送PushMasterSecret', 62, '', 'push');
INSERT INTO `common_info` VALUES (72, '2020-06-04 16:34', NULL, '企业支付宝APPID', 63, '', 'zhifubao');
INSERT INTO `common_info` VALUES (73, '2020-06-04 16:34', NULL, '企业支付宝公钥', 64, '', 'zhifubaos');
INSERT INTO `common_info` VALUES (74, '2020-06-04 16:34', NULL, '企业支付宝商户秘钥', 65, '', 'zhifubao');
INSERT INTO `common_info` VALUES (77, '2021-03-15 21:22:30', NULL, '文件上传阿里云Endpoint', 68, '', 'oss');
INSERT INTO `common_info` VALUES (78, '2021-03-15 21:22:38', NULL, '文件上传阿里云账号accessKeyId', 69, '', 'oss');
INSERT INTO `common_info` VALUES (79, '2021-03-15 21:22:46', NULL, '文件上传阿里云账号accessKeySecret', 70, '', 'oss');
INSERT INTO `common_info` VALUES (80, '2021-03-15 21:22:53', NULL, '文件上传阿里云Bucket名称', 71, '', 'oss');
INSERT INTO `common_info` VALUES (81, '2021-03-15 21:23:00', NULL, '文件上传阿里云Bucket域名', 72, '', 'oss');
INSERT INTO `common_info` VALUES (83, '2020-07-27 15:17', NULL, '微信APPappId', 74, '', 'weixin');
INSERT INTO `common_info` VALUES (84, '2020-07-27 15:17', NULL, '微信商户key', 75, '', 'weixins');
INSERT INTO `common_info` VALUES (85, '2020-07-27 15:17', NULL, '微信商户号mchId', 76, '', 'weixin');
INSERT INTO `common_info` VALUES (89, '2024-03-08 13:28:38', NULL, '百度云appId', 89, '', 'xitong');
INSERT INTO `common_info` VALUES (90, '2024-03-08 13:28:23', NULL, '百度云apiKey', 90, '', 'xitong');
INSERT INTO `common_info` VALUES (91, '2024-03-08 13:28:31', NULL, '百度云secretKey', 91, '', 'xitong');
INSERT INTO `common_info` VALUES (96, '2023-03-31 11:45:48', NULL, '阿里云登陆或注册模板code（开启阿里云短信必须配置）', 80, '', 'duanxin');
INSERT INTO `common_info` VALUES (97, '2023-03-31 11:46:16', NULL, '阿里云找回密码模板code（开启阿里云短信必须配置）', 81, '', 'duanxin');
INSERT INTO `common_info` VALUES (98, '2023-03-31 11:46:37', NULL, '阿里云绑定手机号模板code（开启阿里云短信必须配置）', 82, '', 'duanxin');
INSERT INTO `common_info` VALUES (99, '2023-03-31 11:46:55', NULL, '阿里云短信accessKeyId', 83, '', 'duanxin');
INSERT INTO `common_info` VALUES (100, '2023-03-31 11:47:11', NULL, '阿里云短信accessSecret', 84, '', 'duanxin');
INSERT INTO `common_info` VALUES (102, '2022-04-21 19:39:21', NULL, '转账方式 1支付宝证书  2支付宝秘钥 3手动', 98, '', 'zhifubao');
INSERT INTO `common_info` VALUES (108, '2023-02-20 16:30:30', NULL, '公众号是否自动登录', 108, '', 'kaiguan');
INSERT INTO `common_info` VALUES (116, '2026-01-23 10:20:54', NULL, '分享文案', 116, '', 'xitong');
INSERT INTO `common_info` VALUES (118, '2020-07-27 15:17', NULL, '邀请赚钱推广内容', 101, '', 'xitongs');
INSERT INTO `common_info` VALUES (120, '2020-07-27 15:17', NULL, '邀请赚钱微信分享内容', 103, '', 'xitongs');
INSERT INTO `common_info` VALUES (130, '2026-01-23 14:20:51', NULL, '提现最低额度', 112, '', 'fuwufei');
INSERT INTO `common_info` VALUES (131, '2025-01-06 16:55:04', NULL, '万能任务平台抽成', 120, '', 'fuwufei');
INSERT INTO `common_info` VALUES (140, '2020-07-27 15:17', NULL, '用户端腾讯地图key', 128, '', 'weixin');
INSERT INTO `common_info` VALUES (154, '2020-11-04 10:31:40', NULL, '是否开启APP微信分享', 136, '', 'kaiguan');
INSERT INTO `common_info` VALUES (159, '2021-11-02 14:53:27', NULL, 'H5推广是否分享APP下载页面', 141, '', 'kaiguan');
INSERT INTO `common_info` VALUES (170, '2026-01-23 14:20:35', NULL, '提现手续费', 152, '', 'fuwufei');
INSERT INTO `common_info` VALUES (171, '2021-09-06 16:19:51', NULL, '最高提现金额', 153, '', 'fuwufei');
INSERT INTO `common_info` VALUES (172, '2020-11-04 10:31:40', NULL, '金币比列(充值的钱比例默认1:1)', 154, '', 'fuwufei');
INSERT INTO `common_info` VALUES (173, '2025-03-20 11:55:17', NULL, '平台费率0.3表示百分之30，', 155, '', 'fuwufei');
INSERT INTO `common_info` VALUES (174, '2026-01-23 14:20:21', NULL, '会员费率会员特权的折扣费用', 156, '', 'fuwufei');
INSERT INTO `common_info` VALUES (182, '2023-04-03 20:07:09', NULL, '短信宝用户名', 164, '', 'duanxin');
INSERT INTO `common_info` VALUES (183, '2023-04-03 20:07:18', NULL, '短信宝密码', 165, '', 'duanxins');
INSERT INTO `common_info` VALUES (200, '2021-11-17 00:45:40', NULL, '帮助中心', 175, '', 'xieyi');
INSERT INTO `common_info` VALUES (201, '2021-08-14 19:10:04', NULL, '隐私政策', 176, '', 'xieyi');
INSERT INTO `common_info` VALUES (202, '2021-08-14 19:09:54', NULL, '注册协议', 177, '', 'xieyi');
INSERT INTO `common_info` VALUES (203, '2021-08-14 19:09:54', NULL, '关于我们', 187, '', 'xieyi');
INSERT INTO `common_info` VALUES (204, '2021-08-14 19:09:54', NULL, '登录是否获取手机号', 188, '', 'kaiguan');
INSERT INTO `common_info` VALUES (205, '2024-11-23 19:03:17', NULL, '邀请赏金(邀请用户可以获得的赏金)', 189, '', 'fuwufei');
INSERT INTO `common_info` VALUES (217, '2024-12-30 18:23:29', NULL, '商家端微信腾讯地图key', 217, '', 'weixins');
INSERT INTO `common_info` VALUES (234, '2024-08-28 11:29:41', NULL, '上传方式 1阿里云oss  2本地  3腾讯云oss', 234, '', 'oss');
INSERT INTO `common_info` VALUES (236, '2020-11-04 10:31:40', NULL, '用户端退款通知', 236, '', 'weixin');
INSERT INTO `common_info` VALUES (237, '2023-08-22 14:40:13', NULL, '是否开启公众号', 237, '', 'kaiguan');
INSERT INTO `common_info` VALUES (238, '2024-08-14 16:24:03', NULL, '小程序上架是否显示1', 238, '', 'kaiguan');
INSERT INTO `common_info` VALUES (241, '2020-03-29 00:21', NULL, '家政万能任务协议', 241, '', 'xieyi');
INSERT INTO `common_info` VALUES (243, '2020-11-04 10:31:40', NULL, '是否开启微信提现', 243, '', 'kaiguan');
INSERT INTO `common_info` VALUES (244, '2026-01-30 17:43:55', NULL, '微信提现方式 1自动 2手动', 244, '', 'weixins');
INSERT INTO `common_info` VALUES (245, '2024-05-29 10:52:50', NULL, '是否开启支付宝提现', 245, '', 'kaiguan');
INSERT INTO `common_info` VALUES (247, '2024-11-23 19:03:36', NULL, '万能任务最低金额', 202, '', 'fuwufei');
INSERT INTO `common_info` VALUES (249, '2022-03-30 09:07:10', NULL, '用户端私聊消息通知', 249, '', 'weixin');
INSERT INTO `common_info` VALUES (250, '2020-11-04 10:31:40', NULL, '超时几分钟短信通知', 250, '', 'duanxin');
INSERT INTO `common_info` VALUES (251, '2020-11-04 10:31:40', NULL, '几条未读短信通知', 251, '', 'duanxin');
INSERT INTO `common_info` VALUES (252, '2025-01-06 16:55:19', NULL, '一级佣金', 207, '', 'yongjin');
INSERT INTO `common_info` VALUES (253, '2025-01-06 16:55:24', NULL, '二级佣金', 208, '', 'yongjin');
INSERT INTO `common_info` VALUES (254, '2024-11-17 14:00:10', NULL, '是否开启佣金', 209, '', 'kaiguan');
INSERT INTO `common_info` VALUES (255, '2026-01-23 10:21:10', NULL, '分享提示语', 255, '', 'xitong');
INSERT INTO `common_info` VALUES (256, '2025-01-06 16:54:54', NULL, '佣金', 206, '', 'yongjin');
INSERT INTO `common_info` VALUES (257, '2024-04-14 20:20:08', NULL, '小程序上架是否显示2', 257, '', 'kaiguan');
INSERT INTO `common_info` VALUES (258, '2022-05-06 12:35:13', NULL, '支付宝方式 1证书 2秘钥', 258, '', 'zhifubao');
INSERT INTO `common_info` VALUES (259, '2022-05-06 12:35:13', NULL, '支付宝证书方式 证书地址', 259, '', 'zhifubao');
INSERT INTO `common_info` VALUES (260, '2022-05-06 12:35:13', NULL, '是否开启我的团队', 260, '', 'kaiguan');
INSERT INTO `common_info` VALUES (261, '2022-05-06 12:35:13', NULL, '师傅私聊消息通知', 261, '', 'weixin');
INSERT INTO `common_info` VALUES (266, '2020-06-04 16:34', NULL, 'APP师傅端消息推送PushAppKey', 266, '', 'push');
INSERT INTO `common_info` VALUES (267, '2020-06-04 16:34', NULL, 'APP师傅端消息推送PushAppId', 267, '', 'push');
INSERT INTO `common_info` VALUES (268, '2020-06-04 16:34', NULL, 'APP师傅端消息推送PushMasterSecret', 268, '', 'push');
INSERT INTO `common_info` VALUES (299, '2026-11-23 16:00:21', NULL, '订单显示数量', 299, '', 'xitong');
INSERT INTO `common_info` VALUES (300, '2023-01-29 16:54:13', NULL, '用户端聊天配置', 300, '', 'xitong');
INSERT INTO `common_info` VALUES (303, '2020-07-27 15:17', NULL, '师傅端微信小程序APPID', 303, '', 'weixin');
INSERT INTO `common_info` VALUES (304, '2020-07-27 15:17', NULL, '师傅端微信小程序秘钥', 304, '', 'weixins');
INSERT INTO `common_info` VALUES (305, '2026-01-23 10:21:24', NULL, '师傅端h5域名配置', 305, '', 'xitong');
INSERT INTO `common_info` VALUES (312, '2023-04-04 15:28:00', NULL, '用户端订单状态通知', 312, '', 'weixin');
INSERT INTO `common_info` VALUES (313, '2023-04-04 15:28:00', NULL, '师傅端订单状态通知', 313, '', 'weixin');
INSERT INTO `common_info` VALUES (315, '2023-03-31 11:46:37', NULL, '阿里云未读消息模板code（开启阿里云短信必须配置）', 315, '', 'duanxin');
INSERT INTO `common_info` VALUES (316, '2023-03-31 11:46:37', NULL, '阿里云派单通知模板code（开启阿里云短信必须配置）', 316, '', 'duanxin');
INSERT INTO `common_info` VALUES (416, '2024-12-26 13:52:59', NULL, '地图方式 1腾讯 2天地图', 414, '', 'xitong');
INSERT INTO `common_info` VALUES (417, '2023-07-26 16:27:15', NULL, '天地图key', 415, '', 'xitong');
INSERT INTO `common_info` VALUES (602, '2022-09-30 16:18:48', NULL, '聊天关键词过滤', 602, '', 'xitong');
INSERT INTO `common_info` VALUES (603, '2022-09-30 16:18:48', NULL, '用户端聊天配置', 603, '', 'xitong');
INSERT INTO `common_info` VALUES (604, '2024-05-29 13:14:23', NULL, '师傅端小程序是否上线', 604, '', 'kaiguan');
INSERT INTO `common_info` VALUES (605, '2024-04-24 16:56:25', NULL, '师傅端小程序是否上线2', 605, '', 'kaiguan');
INSERT INTO `common_info` VALUES (606, '2023-01-28 14:07:55', NULL, '发布协议', 606, '', 'xitong');
INSERT INTO `common_info` VALUES (608, '2023-11-15 17:30:20', NULL, '跳转师傅小程序appid', 608, '', 'xitong');
INSERT INTO `common_info` VALUES (610, '2023-02-09 10:02:43', NULL, '未支付订单多久后自动取消(单位:分钟)', 610, '', 'xitong');
INSERT INTO `common_info` VALUES (611, '2022-09-01 10:31:04', NULL, '企业微信链接', 611, '', 'weixin');
INSERT INTO `common_info` VALUES (612, '2022-09-01 10:30:52', NULL, '企业微信客服APPID', 612, '', 'weixin');
INSERT INTO `common_info` VALUES (613, '2024-08-14 13:55:49', NULL, '联系客服方式 1，手机号 2，企业微信  3，客服二维码 4在线客服', 613, '', 'xitong');
INSERT INTO `common_info` VALUES (614, '2023-05-05 10:52:23', NULL, '客服电话', 614, '', 'xitong');
INSERT INTO `common_info` VALUES (615, '2024-04-22 15:55:40', NULL, '发布接单单位', 615, '', 'xitong');
INSERT INTO `common_info` VALUES (616, '2026-01-23 13:28:24', NULL, '接单保证金金额(单位:元,0为无需缴纳)', 616, '', 'xitong');
INSERT INTO `common_info` VALUES (617, '2026-01-23 10:21:42', NULL, '保证金缴纳协议', 617, '', 'xitong');
INSERT INTO `common_info` VALUES (618, '2026-01-23 10:21:49', NULL, '保证金退款协议', 618, '', 'xitong');
INSERT INTO `common_info` VALUES (619, '2023-08-16 10:42:21', NULL, '充值金额配置', 619, '', 'xitong');
INSERT INTO `common_info` VALUES (620, '2025-04-11 17:08:42', NULL, '是否开启会员', 620, '', 'kaiguan');
INSERT INTO `common_info` VALUES (621, '2023-08-17 17:20:51', NULL, '派单成功通知', 621, '', 'weixin');
INSERT INTO `common_info` VALUES (623, '2023-04-04 15:28:00', NULL, '商家端订单状态通知', 623, '', 'weixins');
INSERT INTO `common_info` VALUES (624, '2024-03-25 15:12:49', NULL, '默认头像', 624, '', 'image');
INSERT INTO `common_info` VALUES (625, '2024-11-15 17:36:36', NULL, '是否开启推荐师傅', 625, '', 'kaiguans');
INSERT INTO `common_info` VALUES (627, '2024-03-01 13:58:23', NULL, '是否开启优惠专区', 627, '', 'kaiguans');
INSERT INTO `common_info` VALUES (629, '2024-09-05 15:07:28', NULL, '微信转账证书路径（pem格式）', 629, '', 'weixin');
INSERT INTO `common_info` VALUES (630, '2024-09-05 15:07:28', NULL, '商户证书序列号', 630, '', 'weixin');
INSERT INTO `common_info` VALUES (631, '2024-09-05 15:07:28', NULL, '商户APIV3密钥', 631, '', 'weixins');
INSERT INTO `common_info` VALUES (632, '2024-09-05 15:07:28', NULL, '表情包数量', 632, '', 'xitong');
INSERT INTO `common_info` VALUES (633, '2024-11-11 15:24:15', NULL, '是否开启小程序自动登录', 633, '', 'kaiguan');
INSERT INTO `common_info` VALUES (634, '2024-11-18 18:16:23', NULL, '报价下单是否展示期望价格', 634, '', 'kaiguan');
INSERT INTO `common_info` VALUES (636, '2024-12-30 22:42:03', NULL, '用户端分类 1报价 2一口价', 636, '', 'xitong');
INSERT INTO `common_info` VALUES (638, '2024-11-18 18:16:23', NULL, '报价规则配置', 638, '', 'xieyi');
INSERT INTO `common_info` VALUES (640, '2024-11-18 18:16:23', NULL, '服务内容配置', 640, '', 'xitong');
INSERT INTO `common_info` VALUES (641, '2024-11-18 18:16:23', NULL, '一口价规则配置', 641, '', 'xieyi');
INSERT INTO `common_info` VALUES (642, '2024-12-31 10:19:29', NULL, '是否开启报价师傅人数', 642, '', 'kaiguan');
INSERT INTO `common_info` VALUES (643, '2024-12-31 10:19:29', NULL, '下单地址提示文字配置', 643, '', 'xitong');
INSERT INTO `common_info` VALUES (644, '2024-12-31 10:19:29', NULL, '确认码补充文字说明配置', 644, '', 'xitong');
INSERT INTO `common_info` VALUES (645, '2024-12-31 10:19:29', NULL, '服务详情服务标签', 645, '', 'xitong');
INSERT INTO `common_info` VALUES (646, '2024-12-31 10:19:29', NULL, '订单结束不能发送消息提示语', 646, '', 'xitong');
INSERT INTO `common_info` VALUES (647, '2024-12-31 10:19:29', NULL, '用户安全协议', 647, '', 'xieyi');
INSERT INTO `common_info` VALUES (648, '2025-01-02 12:28:04', NULL, '师傅隐私政策', 648, '', 'xieyi');
INSERT INTO `common_info` VALUES (649, '2025-01-02 12:28:14', NULL, '师傅服务协议', 649, '', 'xieyi');
INSERT INTO `common_info` VALUES (650, '2024-12-31 10:19:29', NULL, '师傅安全协议', 650, '', 'xieyi');
INSERT INTO `common_info` VALUES (651, '2024-12-31 10:19:29', NULL, '师傅分享提示语', 651, '', 'xieyi');
INSERT INTO `common_info` VALUES (652, '2025-01-08 06:41:17', NULL, '师傅服务承诺协议', 652, '', 'xieyi');
INSERT INTO `common_info` VALUES (653, '2025-01-08 06:41:17', NULL, '会员服务协议', 653, '', 'xieyi');
INSERT INTO `common_info` VALUES (654, '2025-01-08 06:41:17', NULL, '报价模式弹框提示文字配置', 654, '', 'xitong');
INSERT INTO `common_info` VALUES (655, '2025-01-08 06:41:17', NULL, '用户端首页配置图', 655, '', 'image');
INSERT INTO `common_info` VALUES (658, '2025-03-06 13:22:56', NULL, '公司介绍', 658, '', 'xieyi');
INSERT INTO `common_info` VALUES (659, '2023-09-05 16:20:04', NULL, '小程序师傅新订单通知', 659, '', 'weixin');
INSERT INTO `common_info` VALUES (660, '2023-09-05 16:20:04', NULL, '小程序师傅审核通知', 660, '', 'weixin');
INSERT INTO `common_info` VALUES (807, '2020-06-04 16:34', NULL, '是否开启微信v3商家转账（实时到账）', 807, '', 'kaiguan');
INSERT INTO `common_info` VALUES (809, '2022-11-01 11:18:00', NULL, '腾讯云oss AccessKey', 809, '', 'oss');
INSERT INTO `common_info` VALUES (810, '2022-11-01 11:18:00', NULL, '腾讯云oss SecretKey', 810, '', 'oss');
INSERT INTO `common_info` VALUES (811, '2022-11-01 11:18:00', NULL, '腾讯云oss bucket', 811, '', 'oss');
INSERT INTO `common_info` VALUES (812, '2022-11-01 11:18:00', NULL, '腾讯云oss bucketName', 812, '', 'oss');
INSERT INTO `common_info` VALUES (813, '2022-11-01 11:18:00', NULL, '腾讯云oss Bucket域名', 813, '', 'oss');
INSERT INTO `common_info` VALUES (820, '2024-09-05 15:07:28', NULL, '微信公钥证书路径（pem格式）', 820, '', 'weixin');
INSERT INTO `common_info` VALUES (821, '2024-09-05 15:07:28', NULL, '微信公钥证书Id', 821, '', 'weixin');
INSERT INTO `common_info` VALUES (850, '2024-07-29 09:41:34', NULL, '是否开启百度ai审核', 850, '', 'kaiguan');
INSERT INTO `common_info` VALUES (851, '2025-12-09 14:36:41', NULL, '分享图片配置', 851, '', 'image');
INSERT INTO `common_info` VALUES (852, '2025-12-09 14:36:41', NULL, '热门搜索', 852, '', 'xitong');
INSERT INTO `common_info` VALUES (853, '2025-12-09 14:36:41', NULL, '会员折扣', 853, '', 'xitong');

-- ----------------------------
-- Table structure for coupon_card
-- ----------------------------
DROP TABLE IF EXISTS `coupon_card`;
CREATE TABLE `coupon_card`  (
  `coupon_card_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '卡密优惠券',
  `coupon_card_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '卡密',
  `coupon_card_type_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '卡密类型id',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1待使用 2已领取',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '领取用户id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`coupon_card_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37408 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coupon_card
-- ----------------------------
INSERT INTO `coupon_card` VALUES (1006, '13157215', '3', 1, NULL, '2024-12-24 21:47:28');

-- ----------------------------
-- Table structure for coupon_card_type
-- ----------------------------
DROP TABLE IF EXISTS `coupon_card_type`;
CREATE TABLE `coupon_card_type`  (
  `coupon_card_type_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '卡密类型id',
  `coupon_card_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '卡密类型名称',
  `coupon_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包含优惠券',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态 1开启 2关闭',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`coupon_card_type_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coupon_card_type
-- ----------------------------
INSERT INTO `coupon_card_type` VALUES (3, '卡密1', '1', '1', '2024-12-24 17:03:23');
INSERT INTO `coupon_card_type` VALUES (4, 'kami 24', '12', '1', '2024-12-24 17:16:41');
INSERT INTO `coupon_card_type` VALUES (5, 'w wre', '11', '1', '2025-05-22 22:37:57');

-- ----------------------------
-- Table structure for fixed_classify
-- ----------------------------
DROP TABLE IF EXISTS `fixed_classify`;
CREATE TABLE `fixed_classify`  (
  `classify_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '分类id',
  `parent_id` int(11) NULL DEFAULT NULL COMMENT '父id(表示为一级菜单)',
  `classify_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `is_enable` int(1) NULL DEFAULT NULL COMMENT '是否启用  0不启用 1启用',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '一口价价格',
  `min_offer_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '悬赏最低价',
  `min_quote_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '报价最低价',
  `min_master_money` decimal(10, 2) NULL DEFAULT NULL,
  `sort` int(1) NULL DEFAULT NULL COMMENT '排序',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '图片',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型 1视频 2图片',
  PRIMARY KEY (`classify_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 54 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of fixed_classify
-- ----------------------------
INSERT INTO `fixed_classify` VALUES (1, 0, '影视剧剪辑', 1, NULL, NULL, NULL, NULL, 1, '2025-12-17 15:21:30', NULL, 1);
INSERT INTO `fixed_classify` VALUES (2, 1, '电影剪辑', 1, 100.00, 100.00, 80.00, 100.00, 1, '2025-12-17 15:21:37', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/c20e42b12a02b23d2762a639b6b1094d.png', 1);
INSERT INTO `fixed_classify` VALUES (4, 1, '电视剧剪辑', 1, 150.00, 150.00, 150.00, 80.00, 3, '2025-12-17 15:21:49', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/c520c6fc60d921e6ab90f6dc15af4dcc.png', 1);
INSERT INTO `fixed_classify` VALUES (5, 1, '预告片剪辑', 1, 150.00, 50.00, 80.00, NULL, 4, '2025-12-17 15:22:05', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/934691badfdaf358cfeefdd90ef744f3.png', 1);
INSERT INTO `fixed_classify` VALUES (6, 0, '视频剪辑', 1, NULL, NULL, NULL, NULL, 2, '2025-12-17 15:25:19', '', 1);
INSERT INTO `fixed_classify` VALUES (7, 6, '影视解说', 1, 150.00, 50.00, 80.00, NULL, 1, '2025-12-17 15:25:25', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/1747dcfac5867b58429c57f448ed1a25.png', 1);
INSERT INTO `fixed_classify` VALUES (8, 6, '生活百科', 1, 150.00, 50.00, 80.00, NULL, 2, '2025-12-17 15:26:40', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/e3cd76de3680e25057181e47ef7b5e85.png', 1);
INSERT INTO `fixed_classify` VALUES (9, 1, '宣传片剪辑', 1, 0.01, 0.01, 0.01, NULL, 4, '2025-12-17 15:22:15', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/3df0ea59dcdb59704f2b4053291b6b55.png', 1);
INSERT INTO `fixed_classify` VALUES (10, 1, '网剧剪辑', 1, 10.00, 10.00, 10.00, NULL, 5, '2025-12-17 15:22:23', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/a09e42f43c16b42f974fee4c7f0c2bc7.png', 1);
INSERT INTO `fixed_classify` VALUES (11, 6, '混剪', 1, 150.00, 50.00, 80.00, NULL, 1, '2025-12-17 15:25:44', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/6da0f59316e85f935fc0b7fed3f5ea0a.png', 1);
INSERT INTO `fixed_classify` VALUES (14, 6, '知识科普类', 1, 5000.00, 800.00, 500.00, NULL, 1, '2025-12-17 15:26:28', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/01/19/943a0c0e6e1a5969c2441e55994dc7a6.png', 1);
INSERT INTO `fixed_classify` VALUES (15, 15, '修蹄服务', 1, 30.00, 30.00, 30.00, 30.00, 0, '2023-08-25 14:16:24', 'https://jiazhengv5.xianmaxiong.com/img/20230825/a467e7ba19e94ee28394223acd17db87.jpg', 1);
INSERT INTO `fixed_classify` VALUES (16, 0, '企业宣传', 1, NULL, NULL, NULL, NULL, 0, '2025-12-17 15:20:41', NULL, 1);
INSERT INTO `fixed_classify` VALUES (17, 16, '企业宣传片', 1, 0.00, 20.00, 50.00, 50.00, 0, '2025-12-17 15:21:13', 'https://jiazhengv5.xianmaxiong.com/img/20230825/a1caeabbfcba4128b0e41fefe06dbf8e.jpg', 1);
INSERT INTO `fixed_classify` VALUES (26, 0, '广告剪辑', 1, NULL, NULL, NULL, NULL, NULL, '2025-12-17 15:18:35', NULL, 1);
INSERT INTO `fixed_classify` VALUES (27, 0, '短视频', 1, NULL, NULL, NULL, NULL, NULL, '2025-12-17 15:19:23', NULL, 1);
INSERT INTO `fixed_classify` VALUES (28, 27, '知识科普类', 1, 50.00, 80.00, 40.00, 30.00, NULL, '2025-12-17 15:20:17', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/02/01/593311be3750622756ff2b2d709d9a0e.jpg', 1);
INSERT INTO `fixed_classify` VALUES (29, 27, 'Vlog/生活类', 1, 50.00, 10.00, 10.00, 20.00, NULL, '2025-12-17 15:20:25', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/02/01/15ede894c2f4fefbe5efa4be59f85794.jpg', 1);
INSERT INTO `fixed_classify` VALUES (37, 26, '广告片', 1, 50.00, 80.00, 80.00, 100.00, 1, '2025-12-22 17:13:18', 'https://jianji.xianmaxiong.com/file/uploadPath/2025/12/22/6bdfde6c7da5b79d4d9b92c1e973dcfa.jpeg', 1);
INSERT INTO `fixed_classify` VALUES (38, 0, '新媒体剪辑', 1, NULL, NULL, NULL, NULL, 1, '2025-12-17 15:24:20', NULL, 1);
INSERT INTO `fixed_classify` VALUES (39, 38, '娱乐搞笑类', 1, 99.00, 10.00, 20.00, 30.00, 1, '2025-12-17 15:24:29', 'https://jzsf.xianmxkj.com/file/uploadPath/2025/01/26/00eca0754dfadc82e2c5ce4a32e214fd.jpg', 1);
INSERT INTO `fixed_classify` VALUES (40, 38, '产品评测剪辑', 1, 10.00, 20.00, 30.00, 40.00, 2, '2025-12-17 15:24:39', NULL, 1);
INSERT INTO `fixed_classify` VALUES (41, 0, '图片处理', 1, NULL, NULL, NULL, NULL, 1, '2025-12-17 15:21:30', NULL, 2);
INSERT INTO `fixed_classify` VALUES (42, 41, '人物抠图', 1, 100.00, 100.00, 80.00, 100.00, 1, '2025-12-17 15:21:37', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/c20e42b12a02b23d2762a639b6b1094d.png', 2);
INSERT INTO `fixed_classify` VALUES (43, 41, '人物美化', 1, 150.00, 150.00, 150.00, 80.00, 3, '2025-12-17 15:21:49', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/c520c6fc60d921e6ab90f6dc15af4dcc.png', 2);
INSERT INTO `fixed_classify` VALUES (44, 41, '图片排版', 1, 150.00, 50.00, 80.00, NULL, 4, '2025-12-17 15:22:05', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/934691badfdaf358cfeefdd90ef744f3.png', 2);
INSERT INTO `fixed_classify` VALUES (45, 0, 'logo设计', 1, NULL, NULL, NULL, NULL, 2, '2025-12-17 15:25:19', '', 2);
INSERT INTO `fixed_classify` VALUES (46, 45, '动物logo', 1, 150.00, 50.00, 80.00, NULL, 1, '2025-12-17 15:25:25', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/1747dcfac5867b58429c57f448ed1a25.png', 2);
INSERT INTO `fixed_classify` VALUES (47, 45, '图形logo', 1, 150.00, 50.00, 80.00, NULL, 2, '2025-12-17 15:26:40', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2022/11/17/e3cd76de3680e25057181e47ef7b5e85.png', 2);
INSERT INTO `fixed_classify` VALUES (48, 0, '图片翻新', 1, NULL, NULL, NULL, NULL, 1, '2026-01-23 11:37:31', NULL, 2);
INSERT INTO `fixed_classify` VALUES (49, 48, '老图片翻新', 1, 100.00, 90.00, 80.00, 70.00, 2, '2026-01-23 11:40:05', 'https://jianji.xianmaxiong.com/file/uploadPath/2026/01/23/3ff34ccf2dde0981adf67f6650a92fdf.png', 2);
INSERT INTO `fixed_classify` VALUES (50, 0, '个人写真视频跟拍', 1, NULL, NULL, NULL, NULL, 2, '2026-01-26 15:06:14', NULL, 1);
INSERT INTO `fixed_classify` VALUES (51, 50, '女性写真视频跟拍', 1, 200.00, 180.00, 150.00, 120.00, 2, '2026-01-26 15:06:57', 'https://jianji.xianmaxiong.com/file/uploadPath/2026/01/26/e97db0a6cce0199be5044250a5130166.png', 1);
INSERT INTO `fixed_classify` VALUES (52, 0, '广告设计', 1, NULL, NULL, NULL, NULL, 1, '2026-07-10 14:47:03', NULL, 2);
INSERT INTO `fixed_classify` VALUES (53, 52, '门头设计', 1, 150.00, NULL, 0.00, NULL, 1, '2026-07-10 14:55:28', 'https://jianji.xianmaxiong.com/file/uploadPath/2026/07/10/0fed68d31cbaee58a82b019f33aa020c.png', 2);

-- ----------------------------
-- Table structure for good_comment
-- ----------------------------
DROP TABLE IF EXISTS `good_comment`;
CREATE TABLE `good_comment`  (
  `good_comment_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '点赞id',
  `comment_id` int(11) NULL DEFAULT NULL COMMENT '评论id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '时间',
  PRIMARY KEY (`good_comment_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 814 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of good_comment
-- ----------------------------

-- ----------------------------
-- Table structure for good_talk
-- ----------------------------
DROP TABLE IF EXISTS `good_talk`;
CREATE TABLE `good_talk`  (
  `good_talk_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '点赞id',
  `talk_id` int(11) NULL DEFAULT NULL COMMENT '动态id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '时间',
  PRIMARY KEY (`good_talk_id`) USING BTREE,
  INDEX `talk_id`(`talk_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 633 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of good_talk
-- ----------------------------

-- ----------------------------
-- Table structure for help_bidding
-- ----------------------------
DROP TABLE IF EXISTS `help_bidding`;
CREATE TABLE `help_bidding`  (
  `bidding_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '竞价记录id',
  `helper_id` int(11) NULL DEFAULT NULL COMMENT '万能任务id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '竞价人id',
  `offer_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '出价',
  `status` int(1) NULL DEFAULT NULL COMMENT '0未雇佣 1已雇佣 2未选中',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `user_type` int(255) NULL DEFAULT NULL COMMENT '接单人类型 3师傅 2商家',
  `rider_money` decimal(10, 2) NULL DEFAULT NULL,
  PRIMARY KEY (`bidding_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 364 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_bidding
-- ----------------------------

-- ----------------------------
-- Table structure for help_classify
-- ----------------------------
DROP TABLE IF EXISTS `help_classify`;
CREATE TABLE `help_classify`  (
  `help_classify_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帮助中心分类',
  `help_classify_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `parent_id` int(11) NULL DEFAULT NULL COMMENT '上级id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `types` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`help_classify_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_classify
-- ----------------------------
INSERT INTO `help_classify` VALUES (7, '登录问题', 0, NULL, '2022-07-06', 1);
INSERT INTO `help_classify` VALUES (8, '商家端入驻申请流程', 0, NULL, '2022-07-06', 2);
INSERT INTO `help_classify` VALUES (9, '商家端怎么发起服务？', 0, NULL, '2022-07-06', 2);
INSERT INTO `help_classify` VALUES (10, '注册分类', 0, NULL, '2024-12-30 17:03:07', 1);
INSERT INTO `help_classify` VALUES (11, '1', 0, NULL, '2025-01-03 10:30:07', 2);

-- ----------------------------
-- Table structure for help_order
-- ----------------------------
DROP TABLE IF EXISTS `help_order`;
CREATE TABLE `help_order`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '剪辑需求id',
  `help_take_id` int(11) NULL DEFAULT NULL COMMENT '接单id',
  `order_no` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `video_title` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '视频标题',
  `video_duration` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '视频时长',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '需求描述',
  `delivery_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '交付时间',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '发单人id',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态(1待接单 2进行中 3待验收 4已完成 5已取消 6重新拍)',
  `pay_type` int(11) NULL DEFAULT NULL COMMENT '支付方式 1微信  2支付宝',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `commission` decimal(10, 2) NULL DEFAULT NULL COMMENT '佣金',
  `money` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '实际发布金额',
  `pay_way` int(11) NULL DEFAULT NULL COMMENT '支付方式 1零钱 2微信 3支付宝',
  `task_type` int(11) NULL DEFAULT NULL COMMENT '1悬赏 2报价 3一口价',
  `max_people` int(11) NULL DEFAULT NULL COMMENT '最多报价人数',
  `winning_user_id` int(11) NULL DEFAULT NULL COMMENT '最终选中的商家',
  `fixed_classify_id` int(11) NULL DEFAULT NULL COMMENT '分类id',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '备注',
  `is_pay` int(1) NULL DEFAULT 0 COMMENT '是否支付 0未支付 1已支付',
  `master_user_id` int(11) NULL DEFAULT NULL COMMENT '师傅id',
  `refund_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '已退款金额',
  `pay_sum_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '支付总金额',
  `refund_sum_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '退款总金额',
  `coupon_id` int(11) NULL DEFAULT NULL COMMENT '优惠券id',
  `coupon_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `refund_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '退费备注',
  `fee_content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '补费备注',
  `type` int(11) NULL DEFAULT NULL,
  `pay_money` decimal(11, 2) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1325 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_order
-- ----------------------------

-- ----------------------------
-- Table structure for help_take
-- ----------------------------
DROP TABLE IF EXISTS `help_take`;
CREATE TABLE `help_take`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '接单id',
  `order_id` int(11) NULL DEFAULT NULL COMMENT '订单id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `money` decimal(11, 2) NULL DEFAULT NULL COMMENT '实际收益',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态  1已接单 2待审核 3已完成 4已取消 5重新拍',
  `create_time` datetime NULL DEFAULT NULL COMMENT '接单时间',
  `end_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '完成时间',
  `task_type` int(1) NULL DEFAULT NULL COMMENT '1悬赏 2报价 3一口价',
  `zhi_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '一级收益',
  `zhi_user_id` int(11) NULL DEFAULT NULL COMMENT '一级用户',
  `fei_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '二级收益',
  `fei_user_id` int(11) NULL DEFAULT NULL COMMENT '二级用户id',
  `ping_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '平台收益',
  `zhi_master_user_id` int(11) NULL DEFAULT NULL COMMENT '一级师傅用户id',
  `zhi_master_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '二级师傅佣金',
  `fei_master_user_id` int(11) NULL DEFAULT NULL COMMENT '二级师傅用户id',
  `fei_master_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '二级师傅佣金',
  `video_url` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '视频',
  `user_audit_content` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户重新拍原因',
  `image_url` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 813 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_take
-- ----------------------------

-- ----------------------------
-- Table structure for help_word
-- ----------------------------
DROP TABLE IF EXISTS `help_word`;
CREATE TABLE `help_word`  (
  `help_word_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帮助文档id',
  `help_word_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '帮助标题',
  `help_word_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '帮助文档内容',
  `help_classify_id` int(11) NULL DEFAULT NULL COMMENT '帮助分类id',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`help_word_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_word
-- ----------------------------
INSERT INTO `help_word` VALUES (1, '为什么提示不支持打开非业务域名', '因为所以科学道理', 2, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (2, '文件类课间如何保存', '不知道', 2, 2, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (3, '已报名的活动可以取消吗', '可以，需要扣除百分之20', 3, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (7, '报名活动呀呀呀呀', '<p>报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀报名活动呀呀呀呀</p>', 6, 0, '2022-07-05');
INSERT INTO `help_word` VALUES (8, '怎么登录呢？', '<p>微信授权即可登录<img src=\"https://jiazheng.xianmxkj.com/file/uploadPath/2022/07/06/0e9d093abb26f9bc85be36e3a206bff5.png\"></p>', 7, 0, '2022-07-06');
INSERT INTO `help_word` VALUES (9, '商户怎么入驻呢？', '<p>登录首页 点击：我要入驻</p>', 8, 1, '2022-10-31 14:46:27');
INSERT INTO `help_word` VALUES (10, '额鹅鹅鹅', '<p>额鹅鹅鹅</p>', 8, 0, '2022-10-31 14:49:57');
INSERT INTO `help_word` VALUES (11, '如何注册用户端?', '<p>我是翁行北荣内容</p>', 10, 0, '2024-12-30 17:03:43');
INSERT INTO `help_word` VALUES (12, '规则', '<p class=\"ql-align-center\"><br></p><p><strong> 一、四不要</strong></p><p> 1.不要向业主兜售任何商品;</p><p> 2.不要向业主乱收取费用、恶意加价或带走业主家里物品;</p><p> 3.不要在客户现场诋毁产品质量、商家品牌; </p><p> 4.不要跟客户透露、谈论服务价格;</p><p> <strong>二、三确认</strong></p><p> 1.必须得到业主确认安装位置或施工位置，才可以施工; </p><p> 2.需要进行改水或钻孔等施工，必须跟业主说明原因，并得到业主确认才可以施工;</p><p> 3.必须得到业主确认安装完工后才可以离开施工现场;</p><p> <strong>三、三规范</strong></p><p> 1.要守时;接单2小时内预约服务时间、按时上门服务，不拖延、不爽约;</p><p> 2.要专业;进入业主施工场所，注意礼貌，穿鞋套，带走施工垃圾;多做事，少说话;</p><p> 3.要好体验，服务态度要好;不与业主争吵，安装完成后提醒业主给产品好评;</p><p> <strong>四、零容忍</strong></p><p> 1.不能威胁业主 </p><p> 2.不能辱骂业主</p><p> 3.不能骚扰业主</p><p> 4.不能引导业主线下交易</p><p> 5.不能提前向业主索要核销确认码 </p><p> 6.不能偷盗业主物品。</p>', 9, 0, '2024-12-31 15:47:49');
INSERT INTO `help_word` VALUES (13, '1', '<p>1</p>', 11, 0, '2025-01-03 10:30:19');

-- ----------------------------
-- Table structure for invite
-- ----------------------------
DROP TABLE IF EXISTS `invite`;
CREATE TABLE `invite`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '邀请者id',
  `invitee_user_id` int(11) NULL DEFAULT NULL COMMENT '被邀请者id',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '收益',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `money_type` int(1) NULL DEFAULT NULL COMMENT '1会员2陪玩',
  `state` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2049 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '邀请信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of invite
-- ----------------------------
INSERT INTO `invite` VALUES (1061, 66, 115444, 0.00, '2022-04-27 19:17:11', NULL, 0);

-- ----------------------------
-- Table structure for invite_money
-- ----------------------------
DROP TABLE IF EXISTS `invite_money`;
CREATE TABLE `invite_money`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '收益钱包id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `money_sum` decimal(10, 2) NULL DEFAULT NULL COMMENT '总获取收益',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '当前金额',
  `cash_out` decimal(10, 2) NULL DEFAULT NULL COMMENT '累计提现',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 135 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of invite_money
-- ----------------------------

-- ----------------------------
-- Table structure for member
-- ----------------------------
DROP TABLE IF EXISTS `member`;
CREATE TABLE `member`  (
  `member_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '会员特权id',
  `member_img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '特权图标',
  `member_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '特权名称',
  `sort` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '排序',
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '内容',
  PRIMARY KEY (`member_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of member
-- ----------------------------
INSERT INTO `member` VALUES (4, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/11/08/a4dd17b83dfe597bac587e466fab9e14.png', '月月领券', '1', '超值礼包月月领');
INSERT INTO `member` VALUES (6, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/11/08/541b6110b4f5c93e719a91305aba52d6.png', '星级管家', '4', '1v1专线星级服务');
INSERT INTO `member` VALUES (7, 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/11/08/1dd5a9b6eed18ea24b3c793d8ea5e9d0.png', '订单加速', '3', '优先匹配师傅');

-- ----------------------------
-- Table structure for message_info
-- ----------------------------
DROP TABLE IF EXISTS `message_info`;
CREATE TABLE `message_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '内容',
  `create_at` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `image` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片',
  `is_see` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `send_state` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `send_time` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `state` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `title` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `type` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `audit_content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `status` int(11) NULL DEFAULT NULL,
  `by_user_id` int(11) NULL DEFAULT NULL,
  `platform_id` int(11) NULL DEFAULT NULL,
  `type_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `type_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12850 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message_info
-- ----------------------------
INSERT INTO `message_info` VALUES (6037, '恭喜您，账号注册成功！', '2022-04-27 19:16:46', NULL, '0', NULL, NULL, '5', '系统通知', NULL, NULL, NULL, '115432', '低调', NULL, 0, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for msg
-- ----------------------------
DROP TABLE IF EXISTS `msg`;
CREATE TABLE `msg`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '短信验证码',
  `phone` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '电话',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `index_name`(`code`, `phone`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = big5 COLLATE = big5_chinese_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of msg
-- ----------------------------

-- ----------------------------
-- Table structure for pay_details
-- ----------------------------
DROP TABLE IF EXISTS `pay_details`;
CREATE TABLE `pay_details`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '充值id',
  `classify` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类（ 1app微信 2微信公众号 3微信小程序 4 app支付宝 5支付宝H5）',
  `order_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `trade_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝支付单号',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '充值金额',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `state` int(4) NULL DEFAULT NULL COMMENT '0待支付 1支付成功 2失败',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `pay_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付时间',
  `type` int(4) NULL DEFAULT NULL COMMENT '支付类型 1 用户  2会员',
  `remark` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL,
  `relation_id` int(1) NULL DEFAULT NULL COMMENT '关联id（例如:竞价类型的订单关联的报价记录id）',
  `order_type` int(1) NULL DEFAULT NULL COMMENT '订单类型 1万能任务 2接单任务',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1163 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pay_details
-- ----------------------------

-- ----------------------------
-- Table structure for pay_order
-- ----------------------------
DROP TABLE IF EXISTS `pay_order`;
CREATE TABLE `pay_order`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `orders_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `trade_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝支付单号',
  `money` decimal(11, 2) NULL DEFAULT NULL COMMENT '金币金额',
  `pay_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '支付金额',
  `pay_way` int(11) NULL DEFAULT NULL COMMENT '支付方式 1微信小程序  2微信公众号 3微信App 4支付宝',
  `state` int(11) NULL DEFAULT NULL COMMENT '状态 0待支付  1已支付  2已退款',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `refund_content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '退款原因',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pay_order
-- ----------------------------

-- ----------------------------
-- Table structure for repair_record
-- ----------------------------
DROP TABLE IF EXISTS `repair_record`;
CREATE TABLE `repair_record`  (
  `record_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '记录id',
  `order_type` int(1) NULL DEFAULT NULL COMMENT '1万能任务 2接单任务',
  `order_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户昵称',
  `pay_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '补费金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '实际到账金额',
  `status` int(1) NULL DEFAULT NULL COMMENT '1已支付 2已退回',
  `ride_id` int(11) NULL DEFAULT NULL COMMENT '接收的用户id',
  `ride_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '接收的用户昵称',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `return_time` datetime NULL DEFAULT NULL COMMENT '退回时间',
  `pay_way` int(1) NULL DEFAULT NULL COMMENT '0余额 1微信 2支付宝',
  `refund_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '已退款金额',
  `pay_orders_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付订单号',
  PRIMARY KEY (`record_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 106 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of repair_record
-- ----------------------------

-- ----------------------------
-- Table structure for search
-- ----------------------------
DROP TABLE IF EXISTS `search`;
CREATE TABLE `search`  (
  `search_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '搜索id',
  `search_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '搜索名称',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`search_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7706 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of search
-- ----------------------------

-- ----------------------------
-- Table structure for sys_captcha
-- ----------------------------
DROP TABLE IF EXISTS `sys_captcha`;
CREATE TABLE `sys_captcha`  (
  `uuid` char(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'uuid',
  `code` varchar(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '验证码',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`uuid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_captcha
-- ----------------------------
INSERT INTO `sys_captcha` VALUES ('000e08ee-96e7-4c58-82ec-8f86436c31ad', '7f8w6', '2024-03-16 05:15:18');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `param_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'key',
  `param_value` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'value',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态   0：隐藏   1：显示',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `param_key`(`param_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统配置信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'CLOUD_STORAGE_CONFIG_KEY', '{\"aliyunAccessKeyId\":\"\",\"aliyunAccessKeySecret\":\"\",\"aliyunBucketName\":\"\",\"aliyunDomain\":\"\",\"aliyunEndPoint\":\"\",\"aliyunPrefix\":\"\",\"qcloudBucketName\":\"\",\"qcloudDomain\":\"\",\"qcloudPrefix\":\"\",\"qcloudSecretId\":\"\",\"qcloudSecretKey\":\"\",\"qiniuAccessKey\":\"NrgMfABZxWLo5B-YYSjoE8-AZ1EISdi1Z3ubLOeZ\",\"qiniuBucketName\":\"ios-app\",\"qiniuDomain\":\"http://7xqbwh.dl1.z0.glb.clouddn.com\",\"qiniuPrefix\":\"upload\",\"qiniuSecretKey\":\"uIwJHevMRWU0VLxFvgy0tAcOdGqasdtVlJkdy6vV\",\"type\":1}', 0, '云存储配置信息');

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典名称',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典类型',
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典码',
  `value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '字典值',
  `order_num` int(11) NULL DEFAULT 0 COMMENT '排序',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `del_flag` tinyint(4) NULL DEFAULT 0 COMMENT '删除标记  -1：已删除  0：正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `type`(`type`, `code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '数据字典表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------

-- ----------------------------
-- Table structure for sys_evaluate
-- ----------------------------
DROP TABLE IF EXISTS `sys_evaluate`;
CREATE TABLE `sys_evaluate`  (
  `evaluate_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id(评分人)',
  `rider_user_id` int(11) NULL DEFAULT NULL COMMENT '接单人id(被评分人)',
  `indent_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `evaluate_message` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '评价内容',
  `satisfaction_flag` int(1) NULL DEFAULT NULL COMMENT '评级 1:非常差 2:差 3:一般 4:满意 5:非常满意',
  `create_time` datetime NULL DEFAULT NULL COMMENT '评价时间',
  `evaluate_type` int(1) NULL DEFAULT NULL COMMENT '评价类型 1万能任务 2服务',
  `order_taking_id` int(11) NULL DEFAULT NULL COMMENT '服务id',
  `evaluate_img` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '评价图片',
  `status` int(1) NULL DEFAULT 0 COMMENT '0待审核 1审核通过 2审核不通过',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '审核原因',
  PRIMARY KEY (`evaluate_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3259 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_evaluate
-- ----------------------------

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `operation` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方法',
  `params` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求参数',
  `time` bigint(20) NOT NULL COMMENT '执行时长(毫秒)',
  `ip` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `create_date` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 506 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES (1, 'admin', '保存菜单', 'com.sqx.modules.sys.controller.SysMenuController.save()', '[{\"menuId\":32,\"parentId\":0,\"name\":\"用户中心\",\"url\":\"userList\",\"perms\":\"\",\"type\":1,\"icon\":\"geren\",\"orderNum\":0}]', 67, '192.168.1.105', '2020-09-27 14:33:26');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) NULL DEFAULT NULL COMMENT '父菜单ID，一级菜单为0',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单URL',
  `perms` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：user:list,user:create)',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型   0：目录   1：菜单   2：按钮',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `order_num` int(11) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 221 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '菜单管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (2, 102, '管理员列表', 'sys/user', NULL, 1, 'admin', 10);
INSERT INTO `sys_menu` VALUES (3, 102, '角色管理', 'sys/role', NULL, 1, 'role', 11);
INSERT INTO `sys_menu` VALUES (4, 102, '菜单管理', 'sys/menu', NULL, 1, 'menu', 12);
INSERT INTO `sys_menu` VALUES (15, 2, '查看', NULL, 'sys:user:list,sys:user:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (16, 2, '新增', NULL, 'sys:user:save,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (17, 2, '修改', NULL, 'sys:user:update,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (18, 2, '删除', NULL, 'sys:user:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (19, 3, '查看', NULL, 'sys:role:list,sys:role:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (20, 3, '新增', NULL, 'sys:role:save,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (21, 3, '修改', NULL, 'sys:role:update,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (22, 3, '删除', NULL, 'sys:role:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (23, 4, '查看', NULL, 'sys:menu:list,sys:menu:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (24, 4, '新增', NULL, 'sys:menu:save,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (25, 4, '修改', NULL, 'sys:menu:update,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (26, 4, '删除', NULL, 'sys:menu:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (32, 0, '用户中心', 'userList', '', 1, 'yonghul', 1);
INSERT INTO `sys_menu` VALUES (33, 0, '数据中心', 'home', '', 1, 'shuju', 0);
INSERT INTO `sys_menu` VALUES (34, 0, '财务中心', 'financeList', '', 1, 'caiwu', 1);
INSERT INTO `sys_menu` VALUES (35, 34, '查看', '', 'financeList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (36, 34, '转账', '', 'financeList:transfer', 2, '', 0);
INSERT INTO `sys_menu` VALUES (37, 34, '退款', '', 'financeList:refund', 2, '', 0);
INSERT INTO `sys_menu` VALUES (39, 34, '修改', '', 'financeList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (40, 34, '删除', '', 'financeList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (41, 0, '消息中心', 'message', '', 1, 'xiaoxi', 1);
INSERT INTO `sys_menu` VALUES (42, 41, '查看', '', 'message:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (43, 41, '消息推送', '', 'message:push', 2, '', 0);
INSERT INTO `sys_menu` VALUES (50, 0, '首页装修', 'bannerList', '', 1, 'shangpin', 2);
INSERT INTO `sys_menu` VALUES (51, 50, '查看', '', 'bannerList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (52, 50, '添加', '', 'bannerList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (53, 50, '修改', '', 'bannerList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (54, 50, '删除', '', 'bannerList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (57, 0, '系统配置', 'allocationList', '', 1, 'menu', 19);
INSERT INTO `sys_menu` VALUES (58, 57, '查看', '', 'allocationList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (59, 57, '修改', '', 'allocationList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (60, 32, '查看', '', 'userList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (61, 32, '删除', '', 'userList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (69, 41, '添加', '', 'message:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (70, 41, '修改', '', 'message:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (71, 41, '删除', '', 'message:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (80, 125, '会员配置', 'memberDetails', '', 1, 'fenleilist', 8);
INSERT INTO `sys_menu` VALUES (81, 80, '查看', '', 'memberDetails:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (82, 80, '添加', '', 'memberDetails:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (83, 80, '修改', '', 'memberDetails:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (84, 80, '删除', '', 'memberDetails:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (85, 125, '会员特权', 'vipPrivilege', '', 1, 'geren', 8);
INSERT INTO `sys_menu` VALUES (86, 85, '列表', '', 'vipPrivilege:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (87, 85, '添加', '', 'vipPrivilege:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (88, 85, '修改', '', 'vipPrivilege:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (89, 85, '删除', '', 'vipPrivilege:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (90, 32, '修改积分', '', 'userList:updatejf', 2, '', 0);
INSERT INTO `sys_menu` VALUES (91, 32, '修改用户状态', '', 'userList:updateStatus', 2, '', 0);
INSERT INTO `sys_menu` VALUES (94, 102, '升级配置', 'app', '', 1, 'sql', 0);
INSERT INTO `sys_menu` VALUES (95, 94, '查看', '', 'app:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (96, 94, '添加', '', 'app:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (97, 94, '修改', '', 'app:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (98, 94, '删除', '', 'app:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (102, 0, '系统管理', '', '', 0, 'menu', 20);
INSERT INTO `sys_menu` VALUES (103, 0, '派单管理', 'universalMission', '', 1, 'renwu', 4);
INSERT INTO `sys_menu` VALUES (104, 103, '查看', '', 'universalMission:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (105, 103, '添加', '', 'universalMission:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (106, 103, '修改', '', 'universalMission:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (107, 103, '删除', '', 'universalMission:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (110, 32, '修改佣金', '', 'userList:updatebl', 2, '', 0);
INSERT INTO `sys_menu` VALUES (111, 0, '帮助中心', 'materialsList', '', 1, 'menu', 7);
INSERT INTO `sys_menu` VALUES (112, 111, '查看', '', 'materialsList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (113, 111, '添加', '', 'materialsList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (114, 111, '修改', '', 'materialsList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (115, 111, '删除', '', 'materialsList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (117, 0, '接单管理', 'dispatchMission', '', 1, 'order', 4);
INSERT INTO `sys_menu` VALUES (118, 117, '查看', '', 'dispatchMission:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (119, 0, '任务分类', 'classification', '', 1, 'mudedi', 4);
INSERT INTO `sys_menu` VALUES (120, 119, '查看', '', 'classification:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (121, 119, '添加', '', 'classification:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (122, 119, '修改', '', 'classification:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (123, 119, '删除', '', 'classification:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (125, 0, '会员配置', '', '', 0, 'sql', 8);
INSERT INTO `sys_menu` VALUES (143, 0, '个人认证', 'autonymPeople', NULL, 1, 'ordercenter', 5);
INSERT INTO `sys_menu` VALUES (147, 143, '列表', NULL, 'autonympop:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (148, 143, '通过', NULL, 'autonympop:tongguo', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (149, 143, '拒绝', NULL, 'autonympop:jujue', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (157, 32, '设置会员', NULL, 'userList:updateVip', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (158, 34, '导出', NULL, 'financeList:daochu', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (165, 0, '注销中心', 'messageZx', NULL, 1, 'shuju', 6);
INSERT INTO `sys_menu` VALUES (166, 165, '查看', NULL, 'messageZx:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (168, 165, '注销用户', NULL, 'messageZx:shenhe', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (213, 0, '动态管理', 'dynamic', NULL, 1, 'editor', 6);
INSERT INTO `sys_menu` VALUES (214, 213, '查看', NULL, 'dynamic:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (215, 213, '添加', NULL, 'dynamic:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (216, 213, '修改', NULL, 'dynamic:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (217, 213, '删除', NULL, 'dynamic:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (218, 213, '审核', NULL, 'dynamic:shehe', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (219, 143, '修改', NULL, 'autonymPeople:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (220, 143, '删除', NULL, 'autonymPeople:delete', 2, NULL, 0);

-- ----------------------------
-- Table structure for sys_oss
-- ----------------------------
DROP TABLE IF EXISTS `sys_oss`;
CREATE TABLE `sys_oss`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'URL地址',
  `create_date` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '文件上传' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oss
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_user_id` bigint(20) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'super', 37, '2021-06-04 17:38:28');
INSERT INTO `sys_role` VALUES (4, '普通用户', '普通用户', 37, '2021-09-10 15:33:47');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NULL DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7107 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色与菜单对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (6931, 1, 33);
INSERT INTO `sys_role_menu` VALUES (6932, 1, 32);
INSERT INTO `sys_role_menu` VALUES (6933, 1, 60);
INSERT INTO `sys_role_menu` VALUES (6934, 1, 61);
INSERT INTO `sys_role_menu` VALUES (6935, 1, 90);
INSERT INTO `sys_role_menu` VALUES (6936, 1, 91);
INSERT INTO `sys_role_menu` VALUES (6937, 1, 110);
INSERT INTO `sys_role_menu` VALUES (6938, 1, 157);
INSERT INTO `sys_role_menu` VALUES (6939, 1, 34);
INSERT INTO `sys_role_menu` VALUES (6940, 1, 35);
INSERT INTO `sys_role_menu` VALUES (6941, 1, 36);
INSERT INTO `sys_role_menu` VALUES (6942, 1, 37);
INSERT INTO `sys_role_menu` VALUES (6943, 1, 39);
INSERT INTO `sys_role_menu` VALUES (6944, 1, 40);
INSERT INTO `sys_role_menu` VALUES (6945, 1, 158);
INSERT INTO `sys_role_menu` VALUES (6946, 1, 41);
INSERT INTO `sys_role_menu` VALUES (6947, 1, 42);
INSERT INTO `sys_role_menu` VALUES (6948, 1, 43);
INSERT INTO `sys_role_menu` VALUES (6949, 1, 69);
INSERT INTO `sys_role_menu` VALUES (6950, 1, 70);
INSERT INTO `sys_role_menu` VALUES (6951, 1, 71);
INSERT INTO `sys_role_menu` VALUES (6952, 1, 50);
INSERT INTO `sys_role_menu` VALUES (6953, 1, 51);
INSERT INTO `sys_role_menu` VALUES (6954, 1, 52);
INSERT INTO `sys_role_menu` VALUES (6955, 1, 53);
INSERT INTO `sys_role_menu` VALUES (6956, 1, 54);
INSERT INTO `sys_role_menu` VALUES (6957, 1, 103);
INSERT INTO `sys_role_menu` VALUES (6958, 1, 104);
INSERT INTO `sys_role_menu` VALUES (6959, 1, 105);
INSERT INTO `sys_role_menu` VALUES (6960, 1, 106);
INSERT INTO `sys_role_menu` VALUES (6961, 1, 107);
INSERT INTO `sys_role_menu` VALUES (6962, 1, 117);
INSERT INTO `sys_role_menu` VALUES (6963, 1, 118);
INSERT INTO `sys_role_menu` VALUES (6964, 1, 119);
INSERT INTO `sys_role_menu` VALUES (6965, 1, 120);
INSERT INTO `sys_role_menu` VALUES (6966, 1, 121);
INSERT INTO `sys_role_menu` VALUES (6967, 1, 122);
INSERT INTO `sys_role_menu` VALUES (6968, 1, 123);
INSERT INTO `sys_role_menu` VALUES (6969, 1, 143);
INSERT INTO `sys_role_menu` VALUES (6970, 1, 147);
INSERT INTO `sys_role_menu` VALUES (6971, 1, 148);
INSERT INTO `sys_role_menu` VALUES (6972, 1, 149);
INSERT INTO `sys_role_menu` VALUES (6973, 1, 219);
INSERT INTO `sys_role_menu` VALUES (6974, 1, 220);
INSERT INTO `sys_role_menu` VALUES (6975, 1, 165);
INSERT INTO `sys_role_menu` VALUES (6976, 1, 166);
INSERT INTO `sys_role_menu` VALUES (6977, 1, 168);
INSERT INTO `sys_role_menu` VALUES (6978, 1, 213);
INSERT INTO `sys_role_menu` VALUES (6979, 1, 214);
INSERT INTO `sys_role_menu` VALUES (6980, 1, 215);
INSERT INTO `sys_role_menu` VALUES (6981, 1, 216);
INSERT INTO `sys_role_menu` VALUES (6982, 1, 217);
INSERT INTO `sys_role_menu` VALUES (6983, 1, 218);
INSERT INTO `sys_role_menu` VALUES (6984, 1, 111);
INSERT INTO `sys_role_menu` VALUES (6985, 1, 112);
INSERT INTO `sys_role_menu` VALUES (6986, 1, 113);
INSERT INTO `sys_role_menu` VALUES (6987, 1, 114);
INSERT INTO `sys_role_menu` VALUES (6988, 1, 115);
INSERT INTO `sys_role_menu` VALUES (6989, 1, 80);
INSERT INTO `sys_role_menu` VALUES (6990, 1, 81);
INSERT INTO `sys_role_menu` VALUES (6991, 1, 82);
INSERT INTO `sys_role_menu` VALUES (6992, 1, 83);
INSERT INTO `sys_role_menu` VALUES (6993, 1, 84);
INSERT INTO `sys_role_menu` VALUES (6994, 1, 85);
INSERT INTO `sys_role_menu` VALUES (6995, 1, 86);
INSERT INTO `sys_role_menu` VALUES (6996, 1, 87);
INSERT INTO `sys_role_menu` VALUES (6997, 1, 88);
INSERT INTO `sys_role_menu` VALUES (6998, 1, 89);
INSERT INTO `sys_role_menu` VALUES (6999, 1, 57);
INSERT INTO `sys_role_menu` VALUES (7000, 1, 58);
INSERT INTO `sys_role_menu` VALUES (7001, 1, 59);
INSERT INTO `sys_role_menu` VALUES (7002, 1, 102);
INSERT INTO `sys_role_menu` VALUES (7003, 1, 94);
INSERT INTO `sys_role_menu` VALUES (7004, 1, 95);
INSERT INTO `sys_role_menu` VALUES (7005, 1, 96);
INSERT INTO `sys_role_menu` VALUES (7006, 1, 97);
INSERT INTO `sys_role_menu` VALUES (7007, 1, 98);
INSERT INTO `sys_role_menu` VALUES (7008, 1, 2);
INSERT INTO `sys_role_menu` VALUES (7009, 1, 15);
INSERT INTO `sys_role_menu` VALUES (7010, 1, 16);
INSERT INTO `sys_role_menu` VALUES (7011, 1, 17);
INSERT INTO `sys_role_menu` VALUES (7012, 1, 18);
INSERT INTO `sys_role_menu` VALUES (7013, 1, 3);
INSERT INTO `sys_role_menu` VALUES (7014, 1, 19);
INSERT INTO `sys_role_menu` VALUES (7015, 1, 20);
INSERT INTO `sys_role_menu` VALUES (7016, 1, 21);
INSERT INTO `sys_role_menu` VALUES (7017, 1, 22);
INSERT INTO `sys_role_menu` VALUES (7018, 1, 4);
INSERT INTO `sys_role_menu` VALUES (7019, 1, 23);
INSERT INTO `sys_role_menu` VALUES (7020, 1, 24);
INSERT INTO `sys_role_menu` VALUES (7021, 1, 25);
INSERT INTO `sys_role_menu` VALUES (7022, 1, 26);
INSERT INTO `sys_role_menu` VALUES (7023, 1, -666666);
INSERT INTO `sys_role_menu` VALUES (7024, 1, 125);
INSERT INTO `sys_role_menu` VALUES (7025, 4, 33);
INSERT INTO `sys_role_menu` VALUES (7026, 4, 60);
INSERT INTO `sys_role_menu` VALUES (7027, 4, 91);
INSERT INTO `sys_role_menu` VALUES (7028, 4, 110);
INSERT INTO `sys_role_menu` VALUES (7029, 4, 157);
INSERT INTO `sys_role_menu` VALUES (7030, 4, 34);
INSERT INTO `sys_role_menu` VALUES (7031, 4, 35);
INSERT INTO `sys_role_menu` VALUES (7032, 4, 36);
INSERT INTO `sys_role_menu` VALUES (7033, 4, 37);
INSERT INTO `sys_role_menu` VALUES (7034, 4, 39);
INSERT INTO `sys_role_menu` VALUES (7035, 4, 40);
INSERT INTO `sys_role_menu` VALUES (7036, 4, 158);
INSERT INTO `sys_role_menu` VALUES (7037, 4, 42);
INSERT INTO `sys_role_menu` VALUES (7038, 4, 43);
INSERT INTO `sys_role_menu` VALUES (7039, 4, 69);
INSERT INTO `sys_role_menu` VALUES (7040, 4, 51);
INSERT INTO `sys_role_menu` VALUES (7046, 4, 103);
INSERT INTO `sys_role_menu` VALUES (7047, 4, 104);
INSERT INTO `sys_role_menu` VALUES (7048, 4, 105);
INSERT INTO `sys_role_menu` VALUES (7049, 4, 106);
INSERT INTO `sys_role_menu` VALUES (7050, 4, 107);
INSERT INTO `sys_role_menu` VALUES (7051, 4, 117);
INSERT INTO `sys_role_menu` VALUES (7052, 4, 118);
INSERT INTO `sys_role_menu` VALUES (7053, 4, 120);
INSERT INTO `sys_role_menu` VALUES (7054, 4, 121);
INSERT INTO `sys_role_menu` VALUES (7055, 4, 122);
INSERT INTO `sys_role_menu` VALUES (7056, 4, 143);
INSERT INTO `sys_role_menu` VALUES (7057, 4, 147);
INSERT INTO `sys_role_menu` VALUES (7058, 4, 148);
INSERT INTO `sys_role_menu` VALUES (7059, 4, 149);
INSERT INTO `sys_role_menu` VALUES (7060, 4, 219);
INSERT INTO `sys_role_menu` VALUES (7061, 4, 220);
INSERT INTO `sys_role_menu` VALUES (7062, 4, 165);
INSERT INTO `sys_role_menu` VALUES (7063, 4, 166);
INSERT INTO `sys_role_menu` VALUES (7064, 4, 168);
INSERT INTO `sys_role_menu` VALUES (7065, 4, 213);
INSERT INTO `sys_role_menu` VALUES (7066, 4, 214);
INSERT INTO `sys_role_menu` VALUES (7067, 4, 215);
INSERT INTO `sys_role_menu` VALUES (7068, 4, 216);
INSERT INTO `sys_role_menu` VALUES (7069, 4, 217);
INSERT INTO `sys_role_menu` VALUES (7070, 4, 218);
INSERT INTO `sys_role_menu` VALUES (7071, 4, 111);
INSERT INTO `sys_role_menu` VALUES (7072, 4, 112);
INSERT INTO `sys_role_menu` VALUES (7073, 4, 113);
INSERT INTO `sys_role_menu` VALUES (7074, 4, 114);
INSERT INTO `sys_role_menu` VALUES (7075, 4, 115);
INSERT INTO `sys_role_menu` VALUES (7076, 4, 80);
INSERT INTO `sys_role_menu` VALUES (7077, 4, 81);
INSERT INTO `sys_role_menu` VALUES (7078, 4, 82);
INSERT INTO `sys_role_menu` VALUES (7079, 4, 83);
INSERT INTO `sys_role_menu` VALUES (7080, 4, 84);
INSERT INTO `sys_role_menu` VALUES (7081, 4, 85);
INSERT INTO `sys_role_menu` VALUES (7082, 4, 86);
INSERT INTO `sys_role_menu` VALUES (7083, 4, 87);
INSERT INTO `sys_role_menu` VALUES (7084, 4, 88);
INSERT INTO `sys_role_menu` VALUES (7085, 4, 89);
INSERT INTO `sys_role_menu` VALUES (7088, 4, 58);
INSERT INTO `sys_role_menu` VALUES (7089, 4, 95);
INSERT INTO `sys_role_menu` VALUES (7090, 4, 15);
INSERT INTO `sys_role_menu` VALUES (7091, 4, 19);
INSERT INTO `sys_role_menu` VALUES (7092, 4, 23);
INSERT INTO `sys_role_menu` VALUES (7093, 4, -666666);
INSERT INTO `sys_role_menu` VALUES (7094, 4, 32);
INSERT INTO `sys_role_menu` VALUES (7095, 4, 41);
INSERT INTO `sys_role_menu` VALUES (7096, 4, 50);
INSERT INTO `sys_role_menu` VALUES (7097, 4, 119);
INSERT INTO `sys_role_menu` VALUES (7098, 4, 125);
INSERT INTO `sys_role_menu` VALUES (7101, 4, 57);
INSERT INTO `sys_role_menu` VALUES (7102, 4, 102);
INSERT INTO `sys_role_menu` VALUES (7103, 4, 94);
INSERT INTO `sys_role_menu` VALUES (7104, 4, 2);
INSERT INTO `sys_role_menu` VALUES (7105, 4, 3);
INSERT INTO `sys_role_menu` VALUES (7106, 4, 4);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '盐',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint(4) NULL DEFAULT NULL COMMENT '状态  0：禁用   1：正常',
  `create_user_id` bigint(20) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 38 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', 'd70c45dd6f4a617495ec4b6cfe441795f38d5d4d97da396223b68c8c50057479', 'YKJpTRPDurwTYVsIhd0P', 'root@11.com', '13612345678', 1, 2, '2016-11-11 11:11:11');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `role_id` bigint(20) NULL DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 77 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户与角色对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (2, 4, 1);
INSERT INTO `sys_user_role` VALUES (3, 5, 1);
INSERT INTO `sys_user_role` VALUES (4, 6, 1);
INSERT INTO `sys_user_role` VALUES (5, 7, 1);
INSERT INTO `sys_user_role` VALUES (7, 9, 1);
INSERT INTO `sys_user_role` VALUES (8, 8, 1);
INSERT INTO `sys_user_role` VALUES (10, 11, 1);
INSERT INTO `sys_user_role` VALUES (24, 13, 1);
INSERT INTO `sys_user_role` VALUES (27, 1, 1);
INSERT INTO `sys_user_role` VALUES (28, 15, 1);
INSERT INTO `sys_user_role` VALUES (29, 16, 4);
INSERT INTO `sys_user_role` VALUES (37, 20, 4);
INSERT INTO `sys_user_role` VALUES (38, 25, 4);
INSERT INTO `sys_user_role` VALUES (40, 29, 4);
INSERT INTO `sys_user_role` VALUES (41, 30, 4);
INSERT INTO `sys_user_role` VALUES (42, 31, 4);
INSERT INTO `sys_user_role` VALUES (43, 28, 4);
INSERT INTO `sys_user_role` VALUES (44, 32, 4);
INSERT INTO `sys_user_role` VALUES (45, 33, 4);
INSERT INTO `sys_user_role` VALUES (47, 10, 1);
INSERT INTO `sys_user_role` VALUES (48, 34, 1);
INSERT INTO `sys_user_role` VALUES (65, 36, 1);
INSERT INTO `sys_user_role` VALUES (66, 39, 1);
INSERT INTO `sys_user_role` VALUES (67, 42, 4);
INSERT INTO `sys_user_role` VALUES (68, 43, 1);
INSERT INTO `sys_user_role` VALUES (69, 35, 1);
INSERT INTO `sys_user_role` VALUES (71, 2, 1);
INSERT INTO `sys_user_role` VALUES (72, 12, 4);
INSERT INTO `sys_user_role` VALUES (74, 44, 1);
INSERT INTO `sys_user_role` VALUES (75, 14, 1);
INSERT INTO `sys_user_role` VALUES (76, 37, 1);

-- ----------------------------
-- Table structure for sys_user_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_token`;
CREATE TABLE `sys_user_token`  (
  `user_id` bigint(20) NOT NULL,
  `token` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'token',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `token`(`token`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统用户Token' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_token
-- ----------------------------
INSERT INTO `sys_user_token` VALUES (1, 'e7d38475937d46130e127fd019683a3b', '2023-04-03 10:02:09', '2023-04-02 22:02:09');

-- ----------------------------
-- Table structure for talk
-- ----------------------------
DROP TABLE IF EXISTS `talk`;
CREATE TABLE `talk`  (
  `talk_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '动态id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `gambit_id` int(11) NULL DEFAULT NULL COMMENT '话题id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '内容',
  `img` varchar(5000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片',
  `status` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '状态 1待审核 2已发布 3已下架',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `share_num` int(11) NULL DEFAULT NULL COMMENT '分享次数',
  `audit_content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `is_delete` int(11) NULL DEFAULT NULL,
  `video_url` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `activity_id` int(11) NULL DEFAULT NULL COMMENT '活动id',
  `city` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '城市',
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `longitude` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `latitude` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `district` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `province` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `good_num` int(11) NULL DEFAULT NULL,
  `admin_browse_count` int(11) NULL DEFAULT NULL,
  `is_recommend` int(11) NULL DEFAULT NULL,
  `popular_value` int(5) NULL DEFAULT NULL COMMENT '人气值',
  `virtual_view_count` int(5) NULL DEFAULT 0 COMMENT '虚拟浏览次数',
  `is_auto_comment` int(5) NULL DEFAULT 0 COMMENT '是否自动评论 0 否 1是',
  `is_auto_good` int(2) NULL DEFAULT 0 COMMENT '是否自动点赞 0 否 1是',
  `is_auto_view` int(2) NULL DEFAULT 0 COMMENT '是否自动浏览 0 否 1是',
  `group_plan_id` int(11) NULL DEFAULT NULL COMMENT '圈子id',
  `auto_comment_count` int(5) NULL DEFAULT NULL COMMENT '自动评论数量',
  `auto_comment_time` datetime NULL DEFAULT NULL COMMENT '上次自动评论时间',
  `next_comment_interval` int(5) NULL DEFAULT NULL COMMENT '下次评论时间（分钟后）',
  `group_plan_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '圈子名称',
  PRIMARY KEY (`talk_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `status`(`status`) USING BTREE,
  INDEX `is_delete`(`is_delete`) USING BTREE,
  INDEX `city`(`city`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 55656 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of talk
-- ----------------------------

-- ----------------------------
-- Table structure for talk_reward
-- ----------------------------
DROP TABLE IF EXISTS `talk_reward`;
CREATE TABLE `talk_reward`  (
  `reward_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '打赏id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `talk_id` int(11) NULL DEFAULT NULL COMMENT '动态id',
  `money` int(11) NULL DEFAULT NULL COMMENT '金额',
  `create_time` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '时间',
  PRIMARY KEY (`reward_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `talk_id`(`talk_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of talk_reward
-- ----------------------------

-- ----------------------------
-- Table structure for tb_coupon
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon`;
CREATE TABLE `tb_coupon`  (
  `coupon_id` int(11) NOT NULL AUTO_INCREMENT,
  `coupon_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券图片',
  `valid_days` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '有效期天数',
  `min_money` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券抵扣金额',
  `delete_flag` int(1) NULL DEFAULT NULL COMMENT '是否删除 0未删除 1已删除',
  `is_enable` int(1) NULL DEFAULT NULL COMMENT '是否启用 0未启用 1已启用',
  `coupon_type` int(1) NULL DEFAULT NULL COMMENT '1新手赠送  3免费领取',
  `max_receive` int(11) NULL DEFAULT NULL COMMENT '最多领取或购买数量(0为不限制数量)',
  `coupon_num` int(11) NULL DEFAULT NULL COMMENT '优惠券数量',
  PRIMARY KEY (`coupon_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_coupon
-- ----------------------------
INSERT INTO `tb_coupon` VALUES (17, '新手优惠劵', NULL, '1', '100', 10.00, 0, 1, 1, 1, 1000);
INSERT INTO `tb_coupon` VALUES (18, '免费赠送优惠卷', NULL, '3', '100', 1.00, 0, 1, 3, 1, 1000);

-- ----------------------------
-- Table structure for tb_coupon_list
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon_list`;
CREATE TABLE `tb_coupon_list`  (
  `tb_coupon_list_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '劵包id',
  `tb_coupon_list_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '劵包名称',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '售价',
  `old_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '原价',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图片',
  `coupon_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券ids',
  `status` int(255) NULL DEFAULT NULL COMMENT '状态 1正常 2关闭',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`tb_coupon_list_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '劵包' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_coupon_list
-- ----------------------------
INSERT INTO `tb_coupon_list` VALUES (1, '超值劵包', 10.00, 50.00, 'https://img1.baidu.com/it/u=3009731526,373851691&amp;fm=253&amp;fmt=auto&amp;app=138&amp;f=JPEG?w=800&amp;h=500', '1,6', 1, '2023-12-12 12:12:12');

-- ----------------------------
-- Table structure for tb_coupon_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon_user`;
CREATE TABLE `tb_coupon_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `coupon_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '优惠券图片',
  `create_time` datetime NULL DEFAULT NULL COMMENT '优惠券领取时间',
  `employ_time` datetime NULL DEFAULT NULL COMMENT '优惠券使用时间',
  `expiration_time` datetime NULL DEFAULT NULL COMMENT '优惠券过期时间',
  `min_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `status` int(11) NULL DEFAULT NULL COMMENT '优惠券状态 0正常  1已使用  2已失效',
  `valid_days` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '有效天数',
  `coupon_id` int(11) NULL DEFAULT NULL COMMENT '绑定的优惠券id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 27547 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_coupon_user
-- ----------------------------
INSERT INTO `tb_coupon_user` VALUES (12167, 117383, '1.99', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/02/29/10e18781e44123b559e4cdcdeec9d96b.png', '2024-02-29 19:28:37', NULL, NULL, 2.00, 1.99, 0, '0', 11);

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `user_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '头像',
  `sex` int(11) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(4) NULL DEFAULT NULL COMMENT '年龄',
  `open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信小程序openId',
  `wx_open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信App  openId',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `apple_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '苹果id',
  `sys_phone` int(11) NULL DEFAULT NULL COMMENT '手机类型 1安卓 2ios',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态 1正常 2禁用',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '来源 APP 小程序  公众号',
  `jifen` int(11) NULL DEFAULT NULL COMMENT '积分',
  `invitation_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请码',
  `inviter_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请人邀请码',
  `clientid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'app消息推送',
  `zhi_fu_bao_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝名称',
  `zhi_fu_bao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `is_authentication` int(11) NULL DEFAULT NULL COMMENT '是否认证',
  `shop_open_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商户小程序openId',
  `details` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '简介',
  `details_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主页轮播图',
  `certification_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '资质',
  `wx_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信二维码',
  `shop_img` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺轮播图',
  `shop_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺名称',
  `address_img` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺地址图',
  `start_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结束时间',
  `shop_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺类型',
  `longitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '经度',
  `latitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '纬度',
  `address` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `shop_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '店铺手机号',
  `is_send_msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '佣金',
  `zhi_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '直属佣金',
  `fei_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '非直属佣金',
  `user_type` int(1) NULL DEFAULT NULL COMMENT '1用户 2商家 3员工',
  `company_id` int(11) NULL DEFAULT NULL,
  `msg` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `final_score` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '5.0' COMMENT '评分',
  `master_open_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅端小程序openId',
  `Is_new_people` int(1) NULL DEFAULT 1 COMMENT '是否是新人 1是 0不是',
  `is_safety_money` int(1) NULL DEFAULT 0 COMMENT '是否缴纳保证金 0否 1是',
  `master_longitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `master_latitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `master_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `user_background_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 117797 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_user
-- ----------------------------
INSERT INTO `tb_user` VALUES (117515, '178****2349', '17831122349', 'https://jiazhengv5.xianmaxiong.com/file/uploadPath/2024/03/25/4e1c0a7cd25f29ba5d24b42d8b30a669.png', 0, NULL, 'otlsY5cgtIlpWjbSZatJMoDJnDtA', NULL, '632e97009891878efe50342e1b91f3964a9a920ce1702834b37c8f223a3fcb33', '2024-04-01 09:36:51', NULL, NULL, NULL, 1, '小程序', NULL, 'ZE2XKS', 'ZEHYKS', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0.70, 0.10, 0.05, 1, NULL, NULL, '5.0', NULL, 1, 0, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for user_browse
-- ----------------------------
DROP TABLE IF EXISTS `user_browse`;
CREATE TABLE `user_browse`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `by_browse_id` bigint(20) NULL DEFAULT NULL COMMENT '浏览用户id',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  `taking_id` bigint(20) NULL DEFAULT NULL COMMENT '接单id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5385 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_browse
-- ----------------------------

-- ----------------------------
-- Table structure for user_certification
-- ----------------------------
DROP TABLE IF EXISTS `user_certification`;
CREATE TABLE `user_certification`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户实名认证id',
  `name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `id_number` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '身份证号码',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `front` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '正面照',
  `back` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '反面照',
  `status` int(255) NULL DEFAULT NULL COMMENT '0审核中1审核成功2拒绝',
  `remek` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '说明',
  `update_time` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改时间',
  `classify` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '1 用户  2企业',
  `address` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '地址',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '电话',
  `shop_img` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺轮播图',
  `shop_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺名称',
  `address_img` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺地址图',
  `start_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结束时间',
  `shop_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '商铺类型',
  `longitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '经度',
  `latitude` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '纬度',
  `is_recommend` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否推荐 1是',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅头像',
  `label` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅标签',
  `age` int(11) NULL DEFAULT NULL COMMENT '师傅年龄',
  `service_num` int(11) NULL DEFAULT NULL COMMENT '销量',
  `on_line` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否在线 1是2否',
  `score` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '师傅评分',
  `details` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `now_address` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '当前地址',
  `city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市',
  `sex` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 355 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_certification
-- ----------------------------

-- ----------------------------
-- Table structure for user_follow
-- ----------------------------
DROP TABLE IF EXISTS `user_follow`;
CREATE TABLE `user_follow`  (
  `follow_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `follow_user_id` bigint(20) NULL DEFAULT NULL COMMENT '关注用户id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`follow_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `follow_user_id`(`follow_user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 526 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of user_follow
-- ----------------------------

-- ----------------------------
-- Table structure for user_money
-- ----------------------------
DROP TABLE IF EXISTS `user_money`;
CREATE TABLE `user_money`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '钱包id',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '钱包金额',
  `user_id` bigint(11) NULL DEFAULT NULL COMMENT '用户id',
  `safety_money` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '保证金金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2608 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money
-- ----------------------------
INSERT INTO `user_money` VALUES (1703, 0.00, 116895, 0.00);

-- ----------------------------
-- Table structure for user_money_details
-- ----------------------------
DROP TABLE IF EXISTS `user_money_details`;
CREATE TABLE `user_money_details`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '钱包详情id',
  `user_id` int(11) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` int(11) NULL DEFAULT NULL COMMENT '邀请用户id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `classify` int(11) NULL DEFAULT NULL COMMENT '1注册   2购买 3提现',
  `type` int(11) NULL DEFAULT NULL COMMENT '类型（1充值 2.提现）',
  `state` int(11) NULL DEFAULT 1 COMMENT '状态 1待支付 2已到账 3取消',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4503 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money_details
-- ----------------------------
INSERT INTO `user_money_details` VALUES (2658, 116962, NULL, '缴纳保证金', 5, 1, 1, 0.02, '缴纳保证金金额0.02元,当前保证金0.02元', '2023-07-15 17:02:13');

-- ----------------------------
-- Table structure for user_vip
-- ----------------------------
DROP TABLE IF EXISTS `user_vip`;
CREATE TABLE `user_vip`  (
  `vip_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '会员id',
  `vip_name_type` int(2) NULL DEFAULT NULL COMMENT '会员类型0月1季2年 3自定义',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '购买时间',
  `end_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '到期时间',
  `is_vip` int(255) NULL DEFAULT NULL COMMENT '1是会员2不是',
  PRIMARY KEY (`vip_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 76 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_vip
-- ----------------------------

-- ----------------------------
-- Table structure for user_visitor
-- ----------------------------
DROP TABLE IF EXISTS `user_visitor`;
CREATE TABLE `user_visitor`  (
  `id` bigint(32) NOT NULL AUTO_INCREMENT COMMENT '访客id',
  `user_id` bigint(32) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` bigint(32) NULL DEFAULT NULL COMMENT '访问用户id',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2845 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_visitor
-- ----------------------------
INSERT INTO `user_visitor` VALUES (1019, 116463, 116432, '2023-02-12 23:44:16');

-- ----------------------------
-- Table structure for vip_details
-- ----------------------------
DROP TABLE IF EXISTS `vip_details`;
CREATE TABLE `vip_details`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `vip_name_type` int(2) NULL DEFAULT NULL COMMENT '会员类型0月1季2年',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价格',
  `old_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '原价',
  `vip_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '会员名称',
  `award` decimal(10, 2) NULL DEFAULT NULL COMMENT '赏金',
  `coupon_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '赠送优惠券ids',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vip_details
-- ----------------------------
INSERT INTO `vip_details` VALUES (2, 1, 3.00, 100.00, '季会员', 0.01, '1,6');
INSERT INTO `vip_details` VALUES (3, 2, 4.00, 200.00, '年会员', 0.01, '8,1,6');
INSERT INTO `vip_details` VALUES (8, 0, 0.01, 50.00, '月会员', 0.01, '10,11');

-- ----------------------------
-- Table structure for vip_discount
-- ----------------------------
DROP TABLE IF EXISTS `vip_discount`;
CREATE TABLE `vip_discount`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `discount` decimal(10, 0) NULL DEFAULT NULL COMMENT '优惠金币',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vip_discount
-- ----------------------------
INSERT INTO `vip_discount` VALUES (1, 3);

SET FOREIGN_KEY_CHECKS = 1;

-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: chongwufxn170ga
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `chongwufxn170ga`
--

/*!40000 DROP DATABASE IF EXISTS `chongwufxn170ga`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `chongwufxn170ga` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `chongwufxn170ga`;

--
-- Table structure for table `aboutus`
--

DROP TABLE IF EXISTS `aboutus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `aboutus` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `subtitle` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '副标题',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `picture1` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片1',
  `picture2` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片2',
  `picture3` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片3',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='关于我们';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `aboutus`
--

LOCK TABLES `aboutus` WRITE;
/*!40000 ALTER TABLE `aboutus` DISABLE KEYS */;
INSERT INTO `aboutus` VALUES (1,'2026-03-18 05:59:41','关于我们','ABOUT US','当你设想门外是寒冷可怕的世界时，你还应该开门出去看看，是否真的如此。如果你有信心，你对前途就不犹豫了。如果你有勇气，你就不怕前途是否有困难或危险了每个人心中都应有两盏灯，一盏是希望的灯，一盏是勇气的灯。有了这两盏灯，我们就不怕海上的黑暗和风涛的险恶了。人的一生很像是在雾中行走。远远望去，只是迷蒙一片，辨不出方向和吉凶。可是，当你鼓起勇气，放下恐惧和怀疑，一步一步向前走去的时候，你就会发现，每走一步，你都能把下一步路看得清楚一点。“往前走，别站在远远的地方观望！”你就可以找到你的方向。','upload/aboutus_picture1.jpg','upload/aboutus_picture2.jpg','upload/1773813903850_923.jpeg');
/*!40000 ALTER TABLE `aboutus` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chat`
--

DROP TABLE IF EXISTS `chat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chat` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `adminid` bigint(20) DEFAULT NULL COMMENT '管理员id',
  `ask` longtext COLLATE utf8mb4_unicode_ci COMMENT '提问',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复',
  `isreply` int(11) DEFAULT NULL COMMENT '是否回复',
  `isread` int(11) DEFAULT '0' COMMENT '已读/未读(1:已读,0:未读)',
  `uname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `uimage` longtext COLLATE utf8mb4_unicode_ci COMMENT '用户头像',
  `type` int(11) DEFAULT '1' COMMENT '内容类型(1:文本,2:图片,3:视频,4:文件,5:表情)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='在线咨询';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat`
--

LOCK TABLES `chat` WRITE;
/*!40000 ALTER TABLE `chat` DISABLE KEYS */;
INSERT INTO `chat` VALUES (1,'2026-03-18 05:59:41',1,1,'提问1','回复1',1,1,'用户名1','upload/chat_uimage1.jpg,upload/chat_uimage2.jpg,upload/chat_uimage3.jpg',1),(2,'2026-03-18 05:59:41',2,2,'提问2','回复2',2,2,'用户名2','upload/chat_uimage2.jpg,upload/chat_uimage3.jpg,upload/chat_uimage4.jpg',2),(3,'2026-03-18 05:59:41',3,3,'提问3','回复3',3,3,'用户名3','upload/chat_uimage3.jpg,upload/chat_uimage4.jpg,upload/chat_uimage5.jpg',3),(4,'2026-03-18 05:59:41',4,4,'提问4','回复4',4,4,'用户名4','upload/chat_uimage4.jpg,upload/chat_uimage5.jpg,upload/chat_uimage6.jpg',4),(5,'2026-03-18 05:59:41',5,5,'提问5','回复5',5,5,'用户名5','upload/chat_uimage5.jpg,upload/chat_uimage6.jpg,upload/chat_uimage7.jpg',5),(6,'2026-03-18 05:59:41',6,6,'提问6','回复6',6,6,'用户名6','upload/chat_uimage6.jpg,upload/chat_uimage7.jpg,upload/chat_uimage8.jpg',6),(7,'2026-03-18 05:59:41',7,7,'提问7','回复7',7,7,'用户名7','upload/chat_uimage7.jpg,upload/chat_uimage8.jpg,upload/chat_uimage1.jpg',7),(8,'2026-03-18 05:59:41',8,8,'提问8','回复8',8,8,'用户名8','upload/chat_uimage8.jpg,upload/chat_uimage1.jpg,upload/chat_uimage2.jpg',8),(9,'2026-03-18 06:06:19',1773813721811,NULL,'阿斯蒂芬阿斯蒂芬',NULL,0,1,'11','upload/1773813720682_271.jpg',1),(10,'2026-03-18 06:08:19',1773813721811,1,NULL,'对方过后电饭',NULL,1,'admin','upload/1773813814488_148.jpeg',1);
/*!40000 ALTER TABLE `chat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chongwuzhonglei`
--

DROP TABLE IF EXISTS `chongwuzhonglei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chongwuzhonglei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物种类',
  PRIMARY KEY (`id`),
  UNIQUE KEY `chongwuzhonglei` (`chongwuzhonglei`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='宠物种类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chongwuzhonglei`
--

LOCK TABLES `chongwuzhonglei` WRITE;
/*!40000 ALTER TABLE `chongwuzhonglei` DISABLE KEYS */;
INSERT INTO `chongwuzhonglei` VALUES (1,'2026-03-18 05:59:40','狗'),(2,'2026-03-18 05:59:40','猫'),(3,'2026-03-18 05:59:40','宠物种类3'),(4,'2026-03-18 05:59:40','宠物种类4'),(5,'2026-03-18 05:59:40','宠物种类5'),(6,'2026-03-18 05:59:40','宠物种类6'),(7,'2026-03-18 05:59:40','宠物猪'),(8,'2026-03-18 05:59:40','其他类型');
/*!40000 ALTER TABLE `chongwuzhonglei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg','https://www.iqiyi.com',1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(26,'fLoginBackgroundImg','',NULL,3),(27,'fRegisterBackgroudImg','',NULL,3),(28,'fTopLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussjiuzhuchuli`
--

DROP TABLE IF EXISTS `discussjiuzhuchuli`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussjiuzhuchuli` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='救助处理评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussjiuzhuchuli`
--

LOCK TABLES `discussjiuzhuchuli` WRITE;
/*!40000 ALTER TABLE `discussjiuzhuchuli` DISABLE KEYS */;
INSERT INTO `discussjiuzhuchuli` VALUES (1,'2026-03-18 06:09:22',9,1773813721811,'upload/1773813720682_271.jpg','11','<p>对方过后电饭</p>',5,NULL,0,0,0,NULL,NULL);
/*!40000 ALTER TABLE `discussjiuzhuchuli` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussliulangdongwu`
--

DROP TABLE IF EXISTS `discussliulangdongwu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussliulangdongwu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='流浪动物评论';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussliulangdongwu`
--

LOCK TABLES `discussliulangdongwu` WRITE;
/*!40000 ALTER TABLE `discussliulangdongwu` DISABLE KEYS */;
INSERT INTO `discussliulangdongwu` VALUES (1,'2026-03-18 06:08:48',9,1773813721811,'upload/1773813720682_271.jpg','11','<p>阿斯蒂芬阿斯蒂芬</p>',NULL,0,0,0,NULL,NULL),(2,'2026-03-18 06:09:03',9,1773813721811,'upload/1773813720682_271.jpg','11','<p>**,**,**,**,**,**,**阿斯蒂芬</p>',NULL,0,0,0,NULL,NULL);
/*!40000 ALTER TABLE `discussliulangdongwu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forum`
--

DROP TABLE IF EXISTS `forum`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forum` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '帖子标题',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '帖子内容',
  `parentid` bigint(20) DEFAULT NULL COMMENT '父节点id',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `isdone` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `istop` int(11) DEFAULT '0' COMMENT '是否置顶',
  `toptime` datetime DEFAULT NULL COMMENT '置顶时间',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `isanon` int(11) DEFAULT '0' COMMENT '是否匿名',
  `delflag` int(11) DEFAULT '0' COMMENT '是否删除',
  `typename` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `userid` bigint(20) DEFAULT NULL COMMENT '用户id',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  KEY `typename` (`typename`),
  CONSTRAINT `forum_ibfk_1` FOREIGN KEY (`typename`) REFERENCES `forumtype` (`typename`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forum`
--

LOCK TABLES `forum` WRITE;
/*!40000 ALTER TABLE `forum` DISABLE KEYS */;
INSERT INTO `forum` VALUES (1,'2026-03-18 05:59:41','活泼柴犬训练秘籍','涵盖柴犬基础指令训练（坐、卧、随行）、拆家行为纠正技巧，附分阶段训练计划和奖励机制',0,'用户名1','upload/forum_avatarurl1.jpg,upload/forum_avatarurl2.jpg,upload/forum_avatarurl3.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_活泼柴犬训练秘籍1.jpg,upload/forum_活泼柴犬训练秘籍2.jpg,upload/forum_活泼柴犬训练秘籍3.jpg',1,0,'宠物训练','是','',1,1,1,1),(2,'2026-03-18 05:59:41','鹦鹉语言训练技巧','从基础发音引导到简单词汇教学，介绍鹦鹉训练的最佳时间、奖励方式和常见问题解决方案',0,'用户名2','upload/forum_avatarurl2.jpg,upload/forum_avatarurl3.jpg,upload/forum_avatarurl4.jpg','开放',1,'2026-03-18 13:59:41','upload/forum_鹦鹉语言训练技巧1.jpg,upload/forum_鹦鹉语言训练技巧2.jpg,upload/forum_鹦鹉语言训练技巧3.jpg',2,0,'宠物互动','是','',3,2,2,3),(3,'2026-03-18 05:59:41','泰迪犬泪痕去除全攻略','分析泪痕产生的饮食、遗传因素，分享清洁工具选择、饮食调整和日常护理步骤，附一周改善计划',0,'用户名3','upload/forum_avatarurl3.jpg,upload/forum_avatarurl4.jpg,upload/forum_avatarurl5.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_泰迪犬泪痕去除全攻略1.jpg,upload/forum_泰迪犬泪痕去除全攻略2.jpg,upload/forum_泰迪犬泪痕去除全攻略3.jpg',3,0,'宠物护理','是','',3,3,3,3),(4,'2026-03-18 05:59:41','鬃狮蜥饲养环境搭建','讲解鬃狮蜥饲养箱尺寸选择、温度湿度控制、垫材和躲避屋搭配，推荐适合新手的设备清单',0,'用户名4','upload/forum_avatarurl4.jpg,upload/forum_avatarurl5.jpg,upload/forum_avatarurl6.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_鬃狮蜥饲养环境搭建1.jpg,upload/forum_鬃狮蜥饲养环境搭建2.jpg,upload/forum_鬃狮蜥饲养环境搭建3.jpg',4,0,'爬行宠物','是','',4,4,4,4),(5,'2026-03-18 05:59:41','萌系仓鼠habitat搭建','讲解仓鼠笼子选择、垫料铺设、玩具搭配要点，推荐适合不同体型仓鼠的habitat组合',0,'用户名5','upload/forum_avatarurl5.jpg,upload/forum_avatarurl6.jpg,upload/forum_avatarurl7.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_萌系仓鼠habitat搭建1.jpg,upload/forum_萌系仓鼠habitat搭建2.jpg,upload/forum_萌系仓鼠habitat搭建3.jpg',5,0,'宠物环境','是','',5,5,5,5),(6,'2026-03-18 05:59:41','可爱布偶猫饲养指南','详细介绍布偶猫的饮食搭配、毛发护理、健康监测方法，包括日常喂食频率、梳毛工具选择和常见疾病预防',0,'用户名6','upload/forum_avatarurl6.jpg,upload/forum_avatarurl7.jpg,upload/forum_avatarurl8.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_可爱布偶猫饲养指南1.jpg,upload/forum_可爱布偶猫饲养指南2.jpg,upload/forum_可爱布偶猫饲养指南3.jpg',6,0,'宠物饲养','是','',6,6,6,6),(7,'2026-03-18 05:59:41','猫咪口腔护理实用技巧','介绍猫咪口腔问题的危害，分享牙刷、漱口水等清洁工具的使用方式，以及预防牙结石的饮食建议',0,'用户名7','upload/forum_avatarurl7.jpg,upload/forum_avatarurl8.jpg,upload/forum_avatarurl1.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_猫咪口腔护理实用技巧1.jpg,upload/forum_猫咪口腔护理实用技巧2.jpg,upload/forum_猫咪口腔护理实用技巧3.jpg',7,0,'宠物健康','是','',7,7,7,7),(8,'2026-03-18 05:59:41','柯基犬髋关节养护指南','针对柯基犬易患髋关节问题的特点，提供运动控制、营养补充（软骨素、钙）和定期检查的方案',0,'用户名8','upload/forum_avatarurl8.jpg,upload/forum_avatarurl1.jpg,upload/forum_avatarurl2.jpg','开放',0,'2026-03-18 13:59:41','upload/forum_柯基犬髋关节养护指南1.jpg,upload/forum_柯基犬髋关节养护指南2.jpg,upload/forum_柯基犬髋关节养护指南3.jpg',8,0,'宠物养护','是','',8,8,8,8),(9,'2026-03-18 06:05:45',NULL,'<p>编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>',2,'11','upload/1773813720682_271.jpg',NULL,0,NULL,NULL,0,0,'宠物互动','待审核',NULL,0,0,1773813721811,0),(10,'2026-03-18 06:06:10','阿斯蒂芬阿斯蒂芬','<p>阿斯蒂芬阿斯蒂芬阿萨德编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>',0,'11','upload/1773813720682_271.jpg','开放',0,'2026-03-18 14:06:12','upload/1773813963868_273.jpeg',0,0,'宠物饲养','是','阿斯蒂芬',0,0,1773813721811,0);
/*!40000 ALTER TABLE `forum` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `forumtype`
--

DROP TABLE IF EXISTS `forumtype`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `forumtype` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `typename` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '分类名称',
  PRIMARY KEY (`id`),
  KEY `forumtype_d9vz` (`typename`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='论坛类型';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `forumtype`
--

LOCK TABLES `forumtype` WRITE;
/*!40000 ALTER TABLE `forumtype` DISABLE KEYS */;
INSERT INTO `forumtype` VALUES (1,'2026-03-18 05:59:41','宠物训练'),(2,'2026-03-18 05:59:41','宠物互动'),(3,'2026-03-18 05:59:41','宠物护理'),(4,'2026-03-18 05:59:41','爬行宠物'),(5,'2026-03-18 05:59:41','宠物环境'),(6,'2026-03-18 05:59:41','宠物饲养'),(7,'2026-03-18 05:59:41','宠物健康'),(8,'2026-03-18 05:59:41','宠物养护');
/*!40000 ALTER TABLE `forumtype` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `huifangjilu`
--

DROP TABLE IF EXISTS `huifangjilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `huifangjilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `lingyangbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '领养编号',
  `chongwumingcheng` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物名称',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '宠物种类',
  `jiuzhuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '救助账号',
  `tupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `xingqing` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性情',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `jilushijian` datetime DEFAULT NULL COMMENT '记录时间',
  `jiluxiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '记录详情',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='回访记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `huifangjilu`
--

LOCK TABLES `huifangjilu` WRITE;
/*!40000 ALTER TABLE `huifangjilu` DISABLE KEYS */;
INSERT INTO `huifangjilu` VALUES (1,'2026-03-18 05:59:40','领养编号1','泰迪犬','狗','101','upload/huifangjilu_泰迪犬1.jpg,upload/huifangjilu_泰迪犬2.jpg,upload/huifangjilu_泰迪犬3.jpg','毛色棕褐色体型娇小毛发卷曲耳朵下垂','001','王若曦','2026-03-18 13:59:40','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。'),(2,'2026-03-18 05:59:40','领养编号2','英短蓝猫','猫','103','upload/huifangjilu_英短蓝猫1.jpg,upload/huifangjilu_英短蓝猫2.jpg,upload/huifangjilu_英短蓝猫3.jpg','通体蓝灰色毛发短而致密眼睛铜色','002','朱琳','2026-03-18 13:59:40','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​'),(3,'2026-03-18 05:59:40','领养编号3','布偶猫','猫','108','upload/huifangjilu_布偶猫1.jpg,upload/huifangjilu_布偶猫2.jpg,upload/huifangjilu_布偶猫3.jpg','毛发以白色为主耳尖和尾巴呈浅灰色眼睛蓝色','007','孙雨晴','2026-03-18 13:59:40','编辑框中展示的默认内容仅为示例，您可任意修改其中的文字表述，比如更换词语、调整语句顺序等；当需要插入图片时，点击编辑框上方的 “插入图片” 按钮，上传图片后即可直接在编辑框中展示。'),(4,'2026-03-18 05:59:40','领养编号4','美短猫','猫','102','upload/huifangjilu_美短猫1.jpg,upload/huifangjilu_美短猫2.jpg,upload/huifangjilu_美短猫3.jpg','银虎斑毛色毛发短而光滑眼睛绿色','006','陈浩','2026-03-18 13:59:40','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。'),(5,'2026-03-18 05:59:40','领养编号5','加菲猫','猫','104','upload/huifangjilu_加菲猫1.jpg,upload/huifangjilu_加菲猫2.jpg,upload/huifangjilu_加菲猫3.jpg','橘白相间毛色面部扁平眼睛大而圆呈铜色','004','刘芳','2026-03-18 13:59:40','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n'),(6,'2026-03-18 05:59:40','领养编号6','萨摩耶犬','狗','106','upload/huifangjilu_萨摩耶犬1.jpg,upload/huifangjilu_萨摩耶犬2.jpg,upload/huifangjilu_萨摩耶犬3.jpg','通体白色毛发蓬松眼睛呈深棕色','008','林小雨','2026-03-18 13:59:40','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。'),(7,'2026-03-18 05:59:40','领养编号7','柯基犬','狗','107','upload/huifangjilu_柯基犬1.jpg,upload/huifangjilu_柯基犬2.jpg,upload/huifangjilu_柯基犬3.jpg','黄白相间毛色短腿大屁股耳朵直立','003','王强','2026-03-18 13:59:40','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​'),(8,'2026-03-18 05:59:40','领养编号8','边牧犬','狗','105','upload/huifangjilu_边牧犬1.jpg,upload/huifangjilu_边牧犬2.jpg,upload/huifangjilu_边牧犬3.jpg','黑白毛色毛发中等长度耳朵半直立','005','刘浩然','2026-03-18 13:59:40','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。'),(9,'2026-03-18 06:10:44','1773814113899','某某宠物','宠物种类8','22','upload/1773813770570_730.jpeg','阿斯蒂芬阿萨德','11','张三','2026-03-18 14:10:42','<p>编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>');
/*!40000 ALTER TABLE `huifangjilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiuzhuchuli`
--

DROP TABLE IF EXISTS `jiuzhuchuli`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiuzhuchuli` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiuzhuchongwu` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助宠物',
  `tupian` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `jiuzhujianjie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助简介',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物种类',
  `chuliqingkuang` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '处理情况',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `jiuzhuzhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '救助账号',
  `jiuzhurenming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '救助人名',
  `dengjishijian` datetime DEFAULT NULL COMMENT '登记时间',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='救助处理';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiuzhuchuli`
--

LOCK TABLES `jiuzhuchuli` WRITE;
/*!40000 ALTER TABLE `jiuzhuchuli` DISABLE KEYS */;
INSERT INTO `jiuzhuchuli` VALUES (1,'2026-03-18 05:59:40','暹罗','upload/jiuzhuchuli_tupian1.jpg,upload/jiuzhuchuli_tupian2.jpg,upload/jiuzhuchuli_tupian3.jpg','健康','狗','活泼聪明叫声清脆喜欢与人互动适应力强','001','101','刘芳','2026-03-18 13:59:40',0,0),(2,'2026-03-18 05:59:40','雪球','upload/jiuzhuchuli_tupian2.jpg,upload/jiuzhuchuli_tupian3.jpg,upload/jiuzhuchuli_tupian4.jpg','健康','猫','毛发长而蓬松性格安静温顺对环境适应力强','002','103','赵敏','2026-03-18 13:59:40',0,0),(3,'2026-03-18 05:59:40','煤球','upload/jiuzhuchuli_tupian3.jpg,upload/jiuzhuchuli_tupian4.jpg,upload/jiuzhuchuli_tupian5.jpg','健康','猫','皮肤光滑性格黏人怕冷喜欢待在温暖的怀抱里','007','108','李娜','2026-03-18 13:59:40',0,0),(4,'2026-03-18 05:59:40','金金','upload/jiuzhuchuli_tupian4.jpg,upload/jiuzhuchuli_tupian5.jpg,upload/jiuzhuchuli_tupian6.jpg','健康','猫','毛发呈浅金色性格亲人活泼爱玩耍','006','102','李娜与','2026-03-18 13:59:40',0,0),(5,'2026-03-18 05:59:40','虎子','upload/jiuzhuchuli_tupian5.jpg,upload/jiuzhuchuli_tupian6.jpg,upload/jiuzhuchuli_tupian7.jpg','健康','猫','身上有清晰虎斑纹路活泼好动擅长攀爬','004','104','王明','2026-03-18 13:59:40',0,0),(6,'2026-03-18 05:59:40','大毛','upload/jiuzhuchuli_tupian6.jpg,upload/jiuzhuchuli_tupian7.jpg,upload/jiuzhuchuli_tupian8.jpg','健康','狗','体型较大性格温顺稳重对人友善不凶人','008','106','王磊','2026-03-18 13:59:40',0,0),(7,'2026-03-18 05:59:40','折折','upload/jiuzhuchuli_tupian7.jpg,upload/jiuzhuchuli_tupian8.jpg,upload/jiuzhuchuli_tupian1.jpg','健康','狗','耳朵折叠性格温柔安静喜欢被抚摸不爱运动','003','107','李军','2026-03-18 13:59:40',0,0),(8,'2026-03-18 05:59:40','团团','upload/jiuzhuchuli_tupian8.jpg,upload/jiuzhuchuli_tupian1.jpg,upload/jiuzhuchuli_tupian2.jpg','健康','狗','性格温顺亲人喜欢蹭人日常爱晒太阳不挑食','005','105','王强','2026-03-18 13:59:40',0,0),(9,'2026-03-18 06:07:19','阿斯蒂芬阿斯蒂芬','upload/1773814006797_396.png','阿斯蒂芬阿萨德','其他类型','<p>编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>','11','22','李四','2026-03-18 14:07:16',1,5);
/*!40000 ALTER TABLE `jiuzhuchuli` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiuzhuxinxi`
--

DROP TABLE IF EXISTS `jiuzhuxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiuzhuxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiuzhuchongwu` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助宠物',
  `tupian` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `jiuzhujianjie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助简介',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物种类',
  `jiuzhuxiangqing` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助详情',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `zhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '状态',
  `riqi` date DEFAULT NULL COMMENT '日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='救助信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiuzhuxinxi`
--

LOCK TABLES `jiuzhuxinxi` WRITE;
/*!40000 ALTER TABLE `jiuzhuxinxi` DISABLE KEYS */;
INSERT INTO `jiuzhuxinxi` VALUES (1,'2026-03-18 05:59:40','暹罗','upload/jiuzhuxinxi_tupian1.jpg,upload/jiuzhuxinxi_tupian2.jpg,upload/jiuzhuxinxi_tupian3.jpg','健康','狗','活泼聪明叫声清脆喜欢与人互动适应力强','001','已完成','2026-03-18'),(2,'2026-03-18 05:59:40','雪球','upload/jiuzhuxinxi_tupian2.jpg,upload/jiuzhuxinxi_tupian3.jpg,upload/jiuzhuxinxi_tupian4.jpg','健康','猫','毛发长而蓬松性格安静温顺对环境适应力强','002','已完成','2026-03-18'),(3,'2026-03-18 05:59:40','煤球','upload/jiuzhuxinxi_tupian3.jpg,upload/jiuzhuxinxi_tupian4.jpg,upload/jiuzhuxinxi_tupian5.jpg','健康','猫','皮肤光滑性格黏人怕冷喜欢待在温暖的怀抱里','007','已完成','2026-03-18'),(4,'2026-03-18 05:59:40','金金','upload/jiuzhuxinxi_tupian4.jpg,upload/jiuzhuxinxi_tupian5.jpg,upload/jiuzhuxinxi_tupian6.jpg','健康','猫','毛发呈浅金色性格亲人活泼爱玩耍','006','已完成','2026-03-18'),(5,'2026-03-18 05:59:40','虎子','upload/jiuzhuxinxi_tupian5.jpg,upload/jiuzhuxinxi_tupian6.jpg,upload/jiuzhuxinxi_tupian7.jpg','健康','猫','身上有清晰虎斑纹路活泼好动擅长攀爬','004','已完成','2026-03-18'),(6,'2026-03-18 05:59:40','大毛','upload/jiuzhuxinxi_tupian6.jpg,upload/jiuzhuxinxi_tupian7.jpg,upload/jiuzhuxinxi_tupian8.jpg','健康','狗','体型较大性格温顺稳重对人友善不凶人','008','已完成','2026-03-18'),(7,'2026-03-18 05:59:40','折折','upload/jiuzhuxinxi_tupian7.jpg,upload/jiuzhuxinxi_tupian8.jpg,upload/jiuzhuxinxi_tupian1.jpg','健康','狗','耳朵折叠性格温柔安静喜欢被抚摸不爱运动','003','已完成','2026-03-18'),(8,'2026-03-18 05:59:40','团团','upload/jiuzhuxinxi_tupian8.jpg,upload/jiuzhuxinxi_tupian1.jpg,upload/jiuzhuxinxi_tupian2.jpg','健康','狗','性格温顺亲人喜欢蹭人日常爱晒太阳不挑食','005','已完成','2026-03-18'),(9,'2026-03-18 06:06:52','阿斯蒂芬阿斯蒂芬','upload/1773814006797_396.png','阿斯蒂芬阿萨德','其他类型','<p>编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>','11','已完成','2026-03-18');
/*!40000 ALTER TABLE `jiuzhuxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiuzhuzhe`
--

DROP TABLE IF EXISTS `jiuzhuzhe`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiuzhuzhe` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `jiuzhuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `jiuzhurenming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '救助人名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `lianxidianhua` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '联系电话',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '头像',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `jiuzhuzhanghao` (`jiuzhuzhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1773813740791 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='救助者';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiuzhuzhe`
--

LOCK TABLES `jiuzhuzhe` WRITE;
/*!40000 ALTER TABLE `jiuzhuzhe` DISABLE KEYS */;
INSERT INTO `jiuzhuzhe` VALUES (21,'2026-03-18 05:59:40','101','123456','刘芳','男','13534567890','upload/jiuzhuzhe_touxiang1.jpg',0),(22,'2026-03-18 05:59:40','103','123456','赵敏','男','13589012345','upload/jiuzhuzhe_touxiang2.jpg',0),(23,'2026-03-18 05:59:40','108','123456','李娜','男','13445678901','upload/jiuzhuzhe_touxiang3.jpg',0),(24,'2026-03-18 05:59:40','102','123456','李娜与','男','13423456789','upload/jiuzhuzhe_touxiang4.jpg',0),(25,'2026-03-18 05:59:40','104','123456','王明','男','13401234567','upload/jiuzhuzhe_touxiang5.jpg',0),(26,'2026-03-18 05:59:40','106','123456','王磊','男','13412345678','upload/jiuzhuzhe_touxiang6.jpg',0),(27,'2026-03-18 05:59:40','107','123456','李军','男','13567890123','upload/jiuzhuzhe_touxiang7.jpg',0),(28,'2026-03-18 05:59:40','105','123456','王强','男','13467890123','upload/jiuzhuzhe_touxiang8.jpg',0),(1773813740790,'2026-03-18 06:02:20','22','22','李四','女','13922228822','upload/1773813738534_162.jpeg',0);
/*!40000 ALTER TABLE `jiuzhuzhe` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lingyanghetong`
--

DROP TABLE IF EXISTS `lingyanghetong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `lingyanghetong` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `lingyangbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '领养编号',
  `chongwumingcheng` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物名称',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '宠物种类',
  `jiuzhuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '救助账号',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `tupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `xingqing` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性情',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shouji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机',
  `lingyanghetong` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '领养合同',
  `dianziqianming` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '电子签名',
  `dengjishijian` datetime DEFAULT NULL COMMENT '登记时间',
  `crossuserid` bigint(20) DEFAULT NULL COMMENT '跨表用户id',
  `crossrefid` bigint(20) DEFAULT NULL COMMENT '跨表主键id',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='领养合同';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lingyanghetong`
--

LOCK TABLES `lingyanghetong` WRITE;
/*!40000 ALTER TABLE `lingyanghetong` DISABLE KEYS */;
INSERT INTO `lingyanghetong` VALUES (1,'2026-03-18 05:59:40','领养编号1','泰迪犬','狗','101','性别1','upload/lingyanghetong_泰迪犬1.jpg,upload/lingyanghetong_泰迪犬2.jpg,upload/lingyanghetong_泰迪犬3.jpg','毛色棕褐色体型娇小毛发卷曲耳朵下垂','001','王若曦','13654321098','','upload/lingyanghetong_dianziqianming1.jpg,upload/lingyanghetong_dianziqianming2.jpg,upload/lingyanghetong_dianziqianming3.jpg','2026-03-18 13:59:40',1,1,'是',''),(2,'2026-03-18 05:59:40','领养编号2','英短蓝猫','猫','103','性别2','upload/lingyanghetong_英短蓝猫1.jpg,upload/lingyanghetong_英短蓝猫2.jpg,upload/lingyanghetong_英短蓝猫3.jpg','通体蓝灰色毛发短而致密眼睛铜色','002','朱琳','13987654321','','upload/lingyanghetong_dianziqianming2.jpg,upload/lingyanghetong_dianziqianming3.jpg,upload/lingyanghetong_dianziqianming4.jpg','2026-03-18 13:59:40',2,2,'是',''),(3,'2026-03-18 05:59:40','领养编号3','布偶猫','猫','108','性别3','upload/lingyanghetong_布偶猫1.jpg,upload/lingyanghetong_布偶猫2.jpg,upload/lingyanghetong_布偶猫3.jpg','毛发以白色为主耳尖和尾巴呈浅灰色眼睛蓝色','007','孙雨晴','13812345678','','upload/lingyanghetong_dianziqianming3.jpg,upload/lingyanghetong_dianziqianming4.jpg,upload/lingyanghetong_dianziqianming5.jpg','2026-03-18 13:59:40',3,3,'是',''),(4,'2026-03-18 05:59:40','领养编号4','美短猫','猫','102','性别4','upload/lingyanghetong_美短猫1.jpg,upload/lingyanghetong_美短猫2.jpg,upload/lingyanghetong_美短猫3.jpg','银虎斑毛色毛发短而光滑眼睛绿色','006','陈浩','13790123456','','upload/lingyanghetong_dianziqianming4.jpg,upload/lingyanghetong_dianziqianming5.jpg,upload/lingyanghetong_dianziqianming6.jpg','2026-03-18 13:59:40',4,4,'是',''),(5,'2026-03-18 05:59:40','领养编号5','加菲猫','猫','104','性别5','upload/lingyanghetong_加菲猫1.jpg,upload/lingyanghetong_加菲猫2.jpg,upload/lingyanghetong_加菲猫3.jpg','橘白相间毛色面部扁平眼睛大而圆呈铜色','004','刘芳','13187654321','','upload/lingyanghetong_dianziqianming5.jpg,upload/lingyanghetong_dianziqianming6.jpg,upload/lingyanghetong_dianziqianming7.jpg','2026-03-18 13:59:40',5,5,'是',''),(6,'2026-03-18 05:59:40','领养编号6','萨摩耶犬','狗','106','性别6','upload/lingyanghetong_萨摩耶犬1.jpg,upload/lingyanghetong_萨摩耶犬2.jpg,upload/lingyanghetong_萨摩耶犬3.jpg','通体白色毛发蓬松眼睛呈深棕色','008','林小雨','13189012345','','upload/lingyanghetong_dianziqianming6.jpg,upload/lingyanghetong_dianziqianming7.jpg,upload/lingyanghetong_dianziqianming8.jpg','2026-03-18 13:59:40',6,6,'是',''),(7,'2026-03-18 05:59:40','领养编号7','柯基犬','狗','107','性别7','upload/lingyanghetong_柯基犬1.jpg,upload/lingyanghetong_柯基犬2.jpg,upload/lingyanghetong_柯基犬3.jpg','黄白相间毛色短腿大屁股耳朵直立','003','王强','13567890123','','upload/lingyanghetong_dianziqianming7.jpg,upload/lingyanghetong_dianziqianming8.jpg,upload/lingyanghetong_dianziqianming1.jpg','2026-03-18 13:59:40',7,7,'是',''),(8,'2026-03-18 05:59:40','领养编号8','边牧犬','狗','105','性别8','upload/lingyanghetong_边牧犬1.jpg,upload/lingyanghetong_边牧犬2.jpg,upload/lingyanghetong_边牧犬3.jpg','黑白毛色毛发中等长度耳朵半直立','005','刘浩然','15267890123','','upload/lingyanghetong_dianziqianming8.jpg,upload/lingyanghetong_dianziqianming1.jpg,upload/lingyanghetong_dianziqianming2.jpg','2026-03-18 13:59:40',8,8,'是',''),(9,'2026-03-18 06:10:13','1773814113899','某某宠物','宠物种类8','22','公','upload/1773813770570_730.jpeg','阿斯蒂芬阿萨德','11','张三','13922228888','upload/1773814201850_562.doc','upload/1773814212572_996.png','2026-03-18 14:08:33',1773813721811,9,'是','阿斯蒂芬阿萨德');
/*!40000 ALTER TABLE `lingyanghetong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `lingyangxinxi`
--

DROP TABLE IF EXISTS `lingyangxinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `lingyangxinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `lingyangbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '领养编号',
  `chongwumingcheng` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物名称',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '宠物种类',
  `jiuzhuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '救助账号',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `tupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `xingqing` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性情',
  `lingyangshijian` datetime NOT NULL COMMENT '领养时间',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shouji` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机',
  `lingyangziliao` longtext COLLATE utf8mb4_unicode_ci COMMENT '领养资料',
  `dengjishijian` datetime DEFAULT NULL COMMENT '登记时间',
  `shouyangdizhi` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '收养地址',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `lingyangbianhao` (`lingyangbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='领养信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lingyangxinxi`
--

LOCK TABLES `lingyangxinxi` WRITE;
/*!40000 ALTER TABLE `lingyangxinxi` DISABLE KEYS */;
INSERT INTO `lingyangxinxi` VALUES (1,'2026-03-18 05:59:40','1111111111','泰迪犬','狗','101','性别1','upload/lingyangxinxi_泰迪犬1.jpg,upload/lingyangxinxi_泰迪犬2.jpg,upload/lingyangxinxi_泰迪犬3.jpg','毛色棕褐色体型娇小毛发卷曲耳朵下垂','2026-03-18 13:59:40','001','王若曦','13654321098','','2026-03-18 13:59:40','山西省太原市小店区亲贤街99号','是',''),(2,'2026-03-18 05:59:40','2222222222','英短蓝猫','猫','103','性别2','upload/lingyangxinxi_英短蓝猫1.jpg,upload/lingyangxinxi_英短蓝猫2.jpg,upload/lingyangxinxi_英短蓝猫3.jpg','通体蓝灰色毛发短而致密眼睛铜色','2026-03-18 13:59:40','002','朱琳','13987654321','','2026-03-18 13:59:40','陕西省西安市雁塔区长安南路45号','是',''),(3,'2026-03-18 05:59:40','3333333333','布偶猫','猫','108','性别3','upload/lingyangxinxi_布偶猫1.jpg,upload/lingyangxinxi_布偶猫2.jpg,upload/lingyangxinxi_布偶猫3.jpg','毛发以白色为主耳尖和尾巴呈浅灰色眼睛蓝色','2026-03-18 13:59:40','007','孙雨晴','13812345678','','2026-03-18 13:59:40','江西省南昌市东湖区八一大道357号','是',''),(4,'2026-03-18 05:59:40','4444444444','美短猫','猫','102','性别4','upload/lingyangxinxi_美短猫1.jpg,upload/lingyangxinxi_美短猫2.jpg,upload/lingyangxinxi_美短猫3.jpg','银虎斑毛色毛发短而光滑眼睛绿色','2026-03-18 13:59:40','006','陈浩','13790123456','','2026-03-18 13:59:40','广东省广州市天河区天河路385号','是',''),(5,'2026-03-18 05:59:40','5555555555','加菲猫','猫','104','性别5','upload/lingyangxinxi_加菲猫1.jpg,upload/lingyangxinxi_加菲猫2.jpg,upload/lingyangxinxi_加菲猫3.jpg','橘白相间毛色面部扁平眼睛大而圆呈铜色','2026-03-18 13:59:40','004','刘芳','13187654321','','2026-03-18 13:59:40','浙江省杭州市西湖区文三路99号','是',''),(6,'2026-03-18 05:59:40','6666666666','萨摩耶犬','狗','106','性别6','upload/lingyangxinxi_萨摩耶犬1.jpg,upload/lingyangxinxi_萨摩耶犬2.jpg,upload/lingyangxinxi_萨摩耶犬3.jpg','通体白色毛发蓬松眼睛呈深棕色','2026-03-18 13:59:40','008','林小雨','13189012345','','2026-03-18 13:59:40','河北省石家庄市长安区中山东路265号','是',''),(7,'2026-03-18 05:59:40','7777777777','柯基犬','狗','107','性别7','upload/lingyangxinxi_柯基犬1.jpg,upload/lingyangxinxi_柯基犬2.jpg,upload/lingyangxinxi_柯基犬3.jpg','黄白相间毛色短腿大屁股耳朵直立','2026-03-18 13:59:40','003','王强','13567890123','','2026-03-18 13:59:40','安徽省合肥市庐阳区长江中路98号','是',''),(8,'2026-03-18 05:59:40','8888888888','边牧犬','狗','105','性别8','upload/lingyangxinxi_边牧犬1.jpg,upload/lingyangxinxi_边牧犬2.jpg,upload/lingyangxinxi_边牧犬3.jpg','黑白毛色毛发中等长度耳朵半直立','2026-03-18 13:59:40','005','刘浩然','15267890123','','2026-03-18 13:59:40','福建省福州市鼓楼区东街口1号','是',''),(9,'2026-03-18 06:08:43','1773814113899','某某宠物','宠物种类8','22','公','upload/1773813770570_730.jpeg','阿斯蒂芬阿萨德','2026-03-18 14:08:43','11','张三','13922228888','upload/1773814119409_965.zip','2026-03-18 14:08:33','江西某某市某某区幸福街道1号','是','暗室逢灯');
/*!40000 ALTER TABLE `lingyangxinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `liulangdongwu`
--

DROP TABLE IF EXISTS `liulangdongwu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `liulangdongwu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `chongwumingcheng` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '宠物名称',
  `tupian` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `chongwuzhonglei` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '宠物种类',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `xingqing` varchar(64) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性情',
  `chongwuxiangqing` longtext COLLATE utf8mb4_unicode_ci COMMENT '宠物详情',
  `zhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `jiuzhuzhanghao` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '救助账号',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='流浪动物';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `liulangdongwu`
--

LOCK TABLES `liulangdongwu` WRITE;
/*!40000 ALTER TABLE `liulangdongwu` DISABLE KEYS */;
INSERT INTO `liulangdongwu` VALUES (1,'2026-03-18 05:59:40','泰迪犬','upload/liulangdongwu_泰迪犬1.jpg,upload/liulangdongwu_泰迪犬2.jpg,upload/liulangdongwu_泰迪犬3.jpg','狗','公','毛色棕褐色体型娇小毛发卷曲耳朵下垂','成年雌性泰迪犬被遗弃毛发打结','已领养','101','是','',0,1),(2,'2026-03-18 05:59:40','英短蓝猫','upload/liulangdongwu_英短蓝猫1.jpg,upload/liulangdongwu_英短蓝猫2.jpg,upload/liulangdongwu_英短蓝猫3.jpg','猫','公','通体蓝灰色毛发短而致密眼睛铜色','未成年雄性英短蓝猫眼睛有分泌物','已领养','103','是','',0,2),(3,'2026-03-18 05:59:40','布偶猫','upload/liulangdongwu_布偶猫1.jpg,upload/liulangdongwu_布偶猫2.jpg,upload/liulangdongwu_布偶猫3.jpg','猫','公','毛发以白色为主耳尖和尾巴呈浅灰色眼睛蓝色','未成年雌性布偶猫毛发杂乱有脱毛现象','已领养','108','是','',0,3),(4,'2026-03-18 05:59:40','美短猫','upload/liulangdongwu_美短猫1.jpg,upload/liulangdongwu_美短猫2.jpg,upload/liulangdongwu_美短猫3.jpg','猫','公','银虎斑毛色毛发短而光滑眼睛绿色','成年雌性美短猫性格独立不亲人','已领养','102','是','',0,4),(5,'2026-03-18 05:59:40','加菲猫','upload/liulangdongwu_加菲猫1.jpg,upload/liulangdongwu_加菲猫2.jpg,upload/liulangdongwu_加菲猫3.jpg','猫','公','橘白相间毛色面部扁平眼睛大而圆呈铜色','成年雌性加菲猫面部扁平有流口水现象','已领养','104','是','',0,5),(6,'2026-03-18 05:59:40','萨摩耶犬','upload/liulangdongwu_萨摩耶犬1.jpg,upload/liulangdongwu_萨摩耶犬2.jpg,upload/liulangdongwu_萨摩耶犬3.jpg','狗','公','通体白色毛发蓬松眼睛呈深棕色','未成年雌性萨摩耶犬毛发杂乱精神萎靡','已领养','106','是','',0,6),(7,'2026-03-18 05:59:40','柯基犬','upload/liulangdongwu_柯基犬1.jpg,upload/liulangdongwu_柯基犬2.jpg,upload/liulangdongwu_柯基犬3.jpg','狗','公','黄白相间毛色短腿大屁股耳朵直立','成年雄性柯基犬毛发有皮屑无严重脱毛','已领养','107','是','',0,7),(8,'2026-03-18 05:59:40','边牧犬','upload/liulangdongwu_边牧犬1.jpg,upload/liulangdongwu_边牧犬2.jpg,upload/liulangdongwu_边牧犬3.jpg','狗','公','黑白毛色毛发中等长度耳朵半直立','成年雄性边牧犬聪明好动反应迅速','已领养','105','是','',0,8),(9,'2026-03-18 06:02:57','某某宠物','upload/1773813770570_730.jpeg','宠物种类8','公','阿斯蒂芬阿萨德','<p>编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>','已领养','22','是','审核通过后前台才可以展示',2,1);
/*!40000 ALTER TABLE `liulangdongwu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `menujson` longtext COLLATE utf8mb4_unicode_ci COMMENT '菜单',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='菜单';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'2026-03-18 05:59:41','[{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"合同签订\"],\"appFrontIcon\":\"cuIcon-phone\",\"buttons\":[\"查看\",\"领养合同签订\",\"合同签订\"],\"menu\":\"领养信息\",\"menuJump\":\"列表\",\"tableName\":\"lingyangxinxi\"}],\"menu\":\"领养信息管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"回访记录\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\"],\"menu\":\"领养合同\",\"menuJump\":\"列表\",\"tableName\":\"lingyanghetong\"}],\"menu\":\"领养合同管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"救助状态情况\",\"救助量情况\",\"首页总数\",\"首页统计\",\"救助处理\"],\"appFrontIcon\":\"cuIcon-keyboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"救助信息\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuxinxi\"}],\"menu\":\"救助信息管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\"],\"menu\":\"救助处理\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuchuli\"}],\"menu\":\"救助处理管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-favor\",\"buttons\":[\"查看\"],\"menu\":\"我的收藏\",\"menuJump\":\"1\",\"tableName\":\"storeup\"}],\"menu\":\"我的收藏管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-shop\",\"buttons\":[\"查看\"],\"menu\":\"我的评论\",\"menuJump\":\"81\",\"tableName\":\"storeup\"}],\"menu\":\"我的评论管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-favor\",\"buttons\":[\"查看\"],\"menu\":\"我的点赞\",\"menuJump\":\"21\",\"tableName\":\"storeup\"}],\"menu\":\"我的点赞管理\"}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"收养比例\",\"收养宠物\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\",\"领养\"],\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"查看\",\"领养\"],\"menu\":\"流浪动物列表\",\"menuJump\":\"列表\",\"tableName\":\"liulangdongwu\"}],\"menu\":\"流浪动物模块\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\"],\"menu\":\"通知公告列表\",\"menuJump\":\"列表\",\"tableName\":\"tongzhigonggao\"}],\"menu\":\"通知公告模块\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-present\",\"buttons\":[\"查看\"],\"menu\":\"论坛\",\"menuJump\":\"列表\",\"tableName\":\"forum\"}],\"menu\":\"论坛模块\"}],\"hasBackLogin\":\"否\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"是\",\"hasFrontRegister\":\"是\",\"roleName\":\"用户\",\"tableName\":\"yonghu\"},{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"收养比例\",\"收养宠物\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\",\"领养\"],\"appFrontIcon\":\"cuIcon-shop\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\"],\"menu\":\"流浪动物\",\"menuJump\":\"列表\",\"tableName\":\"liulangdongwu\"}],\"menu\":\"流浪动物管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"合同签订\"],\"appFrontIcon\":\"cuIcon-phone\",\"buttons\":[\"查看\",\"审核\"],\"menu\":\"领养信息\",\"menuJump\":\"列表\",\"tableName\":\"lingyangxinxi\"}],\"menu\":\"领养信息管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"回访记录\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"审核\",\"回访记录\"],\"menu\":\"领养合同\",\"menuJump\":\"列表\",\"tableName\":\"lingyanghetong\"}],\"menu\":\"领养合同管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\"],\"menu\":\"回访记录\",\"menuJump\":\"列表\",\"tableName\":\"huifangjilu\"}],\"menu\":\"回访记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"救助状态情况\",\"救助量情况\",\"首页总数\",\"首页统计\",\"救助处理\"],\"appFrontIcon\":\"cuIcon-keyboard\",\"buttons\":[\"查看\",\"救助处理\",\"首页总数\",\"首页统计\"],\"menu\":\"救助信息\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuxinxi\"}],\"menu\":\"救助信息管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\"],\"menu\":\"救助处理\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuchuli\"}],\"menu\":\"救助处理管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"查看\"],\"menu\":\"通知公告\",\"menuJump\":\"列表\",\"tableName\":\"tongzhigonggao\"}],\"menu\":\"通知公告管理\"}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"收养比例\",\"收养宠物\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\",\"领养\"],\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"查看\",\"领养\"],\"menu\":\"流浪动物列表\",\"menuJump\":\"列表\",\"tableName\":\"liulangdongwu\"}],\"menu\":\"流浪动物模块\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\"],\"menu\":\"通知公告列表\",\"menuJump\":\"列表\",\"tableName\":\"tongzhigonggao\"}],\"menu\":\"通知公告模块\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-present\",\"buttons\":[\"查看\"],\"menu\":\"论坛\",\"menuJump\":\"列表\",\"tableName\":\"forum\"}],\"menu\":\"论坛模块\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"是\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"救助者\",\"tableName\":\"jiuzhuzhe\"},{\"backMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-cardboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"menu\":\"用户\",\"menuJump\":\"列表\",\"tableName\":\"yonghu\"}],\"menu\":\"用户管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"救助者\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuzhe\"}],\"menu\":\"救助者管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"宠物种类\",\"menuJump\":\"列表\",\"tableName\":\"chongwuzhonglei\"}],\"menu\":\"宠物种类管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"收养比例\",\"收养宠物\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\",\"领养\"],\"appFrontIcon\":\"cuIcon-shop\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\",\"领养\"],\"menu\":\"流浪动物\",\"menuJump\":\"列表\",\"tableName\":\"liulangdongwu\"}],\"menu\":\"流浪动物管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"合同签订\"],\"appFrontIcon\":\"cuIcon-phone\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\",\"合同签订\"],\"menu\":\"领养信息\",\"menuJump\":\"列表\",\"tableName\":\"lingyangxinxi\"}],\"menu\":\"领养信息管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"回访记录\"],\"appFrontIcon\":\"cuIcon-flashlightopen\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\",\"回访记录\"],\"menu\":\"领养合同\",\"menuJump\":\"列表\",\"tableName\":\"lingyanghetong\"}],\"menu\":\"领养合同管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-qrcode\",\"buttons\":[\"查看\",\"修改\",\"删除\"],\"menu\":\"回访记录\",\"menuJump\":\"列表\",\"tableName\":\"huifangjilu\"}],\"menu\":\"回访记录管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"救助状态情况\",\"救助量情况\",\"首页总数\",\"首页统计\",\"救助处理\"],\"appFrontIcon\":\"cuIcon-keyboard\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"救助处理\",\"首页总数\",\"首页统计\"],\"menu\":\"救助信息\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuxinxi\"}],\"menu\":\"救助信息管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"appFrontIcon\":\"cuIcon-goodsnew\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"查看评论\",\"删除评论\"],\"menu\":\"救助处理\",\"menuJump\":\"列表\",\"tableName\":\"jiuzhuchuli\"}],\"menu\":\"救助处理管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-explore\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"通知公告\",\"menuJump\":\"列表\",\"tableName\":\"tongzhigonggao\"}],\"menu\":\"通知公告管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-pay\",\"buttons\":[\"查看\",\"修改\",\"删除\",\"审核\"],\"menu\":\"论坛\",\"menuJump\":\"列表\",\"tableName\":\"forum\"}],\"menu\":\"论坛管理\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-camera\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"论坛类型\",\"menuJump\":\"列表\",\"tableName\":\"forumtype\"}],\"menu\":\"论坛类型管理\"},{\"child\":[{\"allButtons\":[\"查看\",\"修改\"],\"appFrontIcon\":\"cuIcon-phone\",\"buttons\":[\"查看\",\"修改\"],\"menu\":\"敏感词\",\"tableName\":\"sensitivewords\"}],\"menu\":\"敏感词管理\"},{\"child\":[{\"allButtons\":[\"查看\",\"删除\"],\"appFrontIcon\":\"cuIcon-discover\",\"buttons\":[\"查看\",\"删除\"],\"menu\":\"系统日志\",\"tableName\":\"syslog\"},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-album\",\"buttons\":[\"查看\",\"修改\"],\"menu\":\"轮播图管理\",\"tableName\":\"config/1\"},{\"allButtons\":[\"查看\",\"修改\"],\"appFrontIcon\":\"cuIcon-skin\",\"buttons\":[\"查看\",\"修改\"],\"menu\":\"关于我们\",\"tableName\":\"aboutus\"},{\"allButtons\":[\"查看\",\"编辑名称\",\"编辑父级\",\"编辑权限\",\"删除\"],\"appFrontIcon\":\"cuIcon-news\",\"buttons\":[\"查看\",\"编辑权限\"],\"menu\":\"菜单列表\",\"tableName\":\"menu\"},{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-service\",\"buttons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"menu\":\"在线咨询\",\"tableName\":\"chat\"}],\"menu\":\"系统管理\"}],\"frontMenu\":[{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\",\"收养比例\",\"收养宠物\",\"查看评论\",\"删除评论\",\"首页总数\",\"首页统计\",\"领养\"],\"appFrontIcon\":\"cuIcon-addressbook\",\"buttons\":[\"查看\",\"领养\"],\"menu\":\"流浪动物列表\",\"menuJump\":\"列表\",\"tableName\":\"liulangdongwu\"}],\"menu\":\"流浪动物模块\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\"],\"appFrontIcon\":\"cuIcon-link\",\"buttons\":[\"查看\"],\"menu\":\"通知公告列表\",\"menuJump\":\"列表\",\"tableName\":\"tongzhigonggao\"}],\"menu\":\"通知公告模块\"},{\"child\":[{\"allButtons\":[\"新增\",\"查看\",\"修改\",\"删除\",\"审核\"],\"appFrontIcon\":\"cuIcon-present\",\"buttons\":[\"查看\"],\"menu\":\"论坛\",\"menuJump\":\"列表\",\"tableName\":\"forum\"}],\"menu\":\"论坛模块\"}],\"hasBackLogin\":\"是\",\"hasBackRegister\":\"否\",\"hasFrontLogin\":\"否\",\"hasFrontRegister\":\"否\",\"roleName\":\"管理员\",\"tableName\":\"users\"}]');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sensitivewords`
--

DROP TABLE IF EXISTS `sensitivewords`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `sensitivewords` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `content` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '傻逼,二狗,逗比,操,你妈,sb,靠' COMMENT '内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='敏感词';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sensitivewords`
--

LOCK TABLES `sensitivewords` WRITE;
/*!40000 ALTER TABLE `sensitivewords` DISABLE KEYS */;
INSERT INTO `sensitivewords` VALUES (1,'2026-03-18 05:59:41','傻逼,二狗,逗比,操,你妈,sb,靠');
/*!40000 ALTER TABLE `sensitivewords` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '商品id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
INSERT INTO `storeup` VALUES (1,'2026-03-18 06:05:46',1773813721811,2,'forum','鹦鹉语言训练技巧','upload/forum_鹦鹉语言训练技巧1.jpg,upload/forum_鹦鹉语言训练技巧2.jpg,upload/forum_鹦鹉语言训练技巧3.jpg','21',NULL,NULL),(2,'2026-03-18 06:05:47',1773813721811,2,'forum','鹦鹉语言训练技巧','upload/forum_鹦鹉语言训练技巧1.jpg,upload/forum_鹦鹉语言训练技巧2.jpg,upload/forum_鹦鹉语言训练技巧3.jpg','1',NULL,NULL),(3,'2026-03-18 06:08:30',1773813721811,9,'liulangdongwu','某某宠物','upload/1773813770570_730.jpeg','1',NULL,NULL);
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=34 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(500) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1773813740790,'22','jiuzhuzhe','救助者','8qml97t5yij3oun9xyov4te2ul03up45','2026-03-18 06:02:29','2026-03-18 07:09:37'),(2,1,'admin','users','管理员','m7o9j1yqlprst6kwd5pprspcwcc5aynt','2026-03-18 06:03:23','2026-03-18 07:07:29'),(3,1773813721811,'11','yonghu','用户','qno936ntkb8pzyt2uizyiarq16m4mp3y','2026-03-18 06:05:27','2026-03-18 07:05:27');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tongzhigonggao`
--

DROP TABLE IF EXISTS `tongzhigonggao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tongzhigonggao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gonggaobiaoti` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '公告标题',
  `gonggaotupian` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '公告图片',
  `gonggaojianjie` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '公告简介',
  `gonggaoneirong` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '公告内容',
  `fabushijian` date DEFAULT NULL COMMENT '发布时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tongzhigonggao`
--

LOCK TABLES `tongzhigonggao` WRITE;
/*!40000 ALTER TABLE `tongzhigonggao` DISABLE KEYS */;
INSERT INTO `tongzhigonggao` VALUES (1,'2026-03-18 05:59:40','毛孩子救助站','upload/tongzhigonggao_毛孩子救助站1.jpg,upload/tongzhigonggao_毛孩子救助站2.jpg,upload/tongzhigonggao_毛孩子救助站3.jpg','收容救助流浪宠物推动领养代替购买','遗弃宠物流浪猫狗','2026-03-18'),(2,'2026-03-18 05:59:40','仁爱宠物救助站','upload/tongzhigonggao_仁爱宠物救助站1.jpg,upload/tongzhigonggao_仁爱宠物救助站2.jpg,upload/tongzhigonggao_仁爱宠物救助站3.jpg','为流浪受伤宠物提供救助与照料服务','受伤宠物流浪动物','2026-03-18'),(3,'2026-03-18 05:59:40','益宠救助站','upload/tongzhigonggao_益宠救助站1.jpg,upload/tongzhigonggao_益宠救助站2.jpg,upload/tongzhigonggao_益宠救助站3.jpg','为流浪宠物提供医疗护理与安居环境','流浪猫狗伤残宠物','2026-03-18'),(4,'2026-03-18 05:59:40','守护毛孩之家','upload/tongzhigonggao_守护毛孩之家1.jpg,upload/tongzhigonggao_守护毛孩之家2.jpg,upload/tongzhigonggao_守护毛孩之家3.jpg','救助困境宠物开展领养推广与科普宣传','走失宠物遗弃宠物','2026-03-18'),(5,'2026-03-18 05:59:40','宠安救助中心','upload/tongzhigonggao_宠安救助中心1.jpg,upload/tongzhigonggao_宠安救助中心2.jpg,upload/tongzhigonggao_宠安救助中心3.jpg','收容流浪宠物开展领养推广与医疗帮助','流浪猫狗困境宠物','2026-03-18'),(6,'2026-03-18 05:59:41','宠乐救助站','upload/tongzhigonggao_宠乐救助站1.jpg,upload/tongzhigonggao_宠乐救助站2.jpg,upload/tongzhigonggao_宠乐救助站3.jpg','救助困境宠物开展宠物领养与救助科普','走失宠物流浪猫狗','2026-03-18'),(7,'2026-03-18 05:59:41','爱心宠物收容站','upload/tongzhigonggao_爱心宠物收容站1.jpg,upload/tongzhigonggao_爱心宠物收容站2.jpg,upload/tongzhigonggao_爱心宠物收容站3.jpg','为流浪宠物提供临时庇护与医疗支持','流浪动物伤残宠物','2026-03-18'),(8,'2026-03-18 05:59:41','善缘毛孩救助站','upload/tongzhigonggao_善缘毛孩救助站1.jpg,upload/tongzhigonggao_善缘毛孩救助站2.jpg,upload/tongzhigonggao_善缘毛孩救助站3.jpg','收容救助流浪宠物促进领养代替购买','<p>流浪猫狗走失宠物编辑框可以添加图片和文本等测试测试测试测试，测试测试测试测试。测试测试测测试测试测试测试，测试测试测试测试。测试测试测</p><p>测试测试测试测试，测试测试测试测试。测试测试测</p><p><br></p><p><br></p><p><br></p>','2026-03-18');
/*!40000 ALTER TABLE `tongzhigonggao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-03-18 05:59:41','admin','admin','管理员','upload/1773813814488_148.jpeg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `yonghu`
--

DROP TABLE IF EXISTS `yonghu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `yonghu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhanghao` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xingming` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `shouji` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '头像',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  `status` int(11) DEFAULT '0' COMMENT '状态',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhanghao` (`zhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=1773813721812 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `yonghu`
--

LOCK TABLES `yonghu` WRITE;
/*!40000 ALTER TABLE `yonghu` DISABLE KEYS */;
INSERT INTO `yonghu` VALUES (11,'2026-03-18 05:59:40','001','123456','王若曦','男','13654321098','upload/yonghu_touxiang1.jpg','是','',0),(12,'2026-03-18 05:59:40','002','123456','朱琳','男','13987654321','upload/yonghu_touxiang2.jpg','是','',0),(13,'2026-03-18 05:59:40','007','123456','孙雨晴','男','13812345678','upload/yonghu_touxiang3.jpg','是','',0),(14,'2026-03-18 05:59:40','006','123456','陈浩','男','13790123456','upload/yonghu_touxiang4.jpg','是','',0),(15,'2026-03-18 05:59:40','004','123456','刘芳','男','13187654321','upload/yonghu_touxiang5.jpg','是','',0),(16,'2026-03-18 05:59:40','008','123456','林小雨','男','13189012345','upload/yonghu_touxiang6.jpg','是','',0),(17,'2026-03-18 05:59:40','003','123456','王强','男','13567890123','upload/yonghu_touxiang7.jpg','是','',0),(18,'2026-03-18 05:59:40','005','123456','刘浩然','男','15267890123','upload/yonghu_touxiang8.jpg','是','',0),(1773813721811,'2026-03-18 06:02:01','11','11','张三','女','13922228888','upload/1773813720682_271.jpg','是','审核通过后才能登录',0);
/*!40000 ALTER TABLE `yonghu` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-23 23:07:22

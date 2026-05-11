package com.yb.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.*;
import cn.hutool.core.annotation.Alias;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;


/**
 * 救助信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@TableName("jiuzhuxinxi")
@Data
public class JiuzhuxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiuzhuxinxiEntity() {
		
	}
	
	public JiuzhuxinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 救助宠物
	 */
	private String jiuzhuchongwu;
	
	/**
	 * 图片
	 */
	private String tupian;
	
	/**
	 * 救助简介
	 */
	private String jiuzhujianjie;
	
	/**
	 * 宠物种类
	 */
	private String chongwuzhonglei;
	
	/**
	 * 救助详情
	 */
	private String jiuzhuxiangqing;
	
	/**
	 * 账号
	 */
	private String zhanghao;
	
	/**
	 * 状态
	 */
	private String zhuangtai;
	
	/**
	 * 日期
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
	private Date riqi;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}

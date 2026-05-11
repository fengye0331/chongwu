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
 * 流浪动物
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@TableName("liulangdongwu")
@Data
public class LiulangdongwuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public LiulangdongwuEntity() {
		
	}
	
	public LiulangdongwuEntity(T t) {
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
	 * 宠物名称
	 */
	private String chongwumingcheng;
	
	/**
	 * 图片
	 */
	private String tupian;
	
	/**
	 * 宠物种类
	 */
	private String chongwuzhonglei;
	
	/**
	 * 性别
	 */
	private String xingbie;
	
	/**
	 * 性情
	 */
	private String xingqing;
	
	/**
	 * 宠物详情
	 */
	private String chongwuxiangqing;
	
	/**
	 * 状态
	 */
	private String zhuangtai;
	
	/**
	 * 救助账号
	 */
	private String jiuzhuzhanghao;
	
	/**
	 * 是否审核
	 */
	private String sfsh;
	
	/**
	 * 审核回复
	 */
	private String shhf;
	
	/**
	 * 评论数
	 */
	private Integer discussnum;
	
	/**
	 * 收藏数
	 */
	private Integer storeupnum;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}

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
 * 回访记录
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@TableName("huifangjilu")
@Data
public class HuifangjiluEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HuifangjiluEntity() {
		
	}
	
	public HuifangjiluEntity(T t) {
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
	 * 领养编号
	 */
	private String lingyangbianhao;
	
	/**
	 * 宠物名称
	 */
	private String chongwumingcheng;
	
	/**
	 * 宠物种类
	 */
	private String chongwuzhonglei;
	
	/**
	 * 救助账号
	 */
	private String jiuzhuzhanghao;
	
	/**
	 * 图片
	 */
	private String tupian;
	
	/**
	 * 性情
	 */
	private String xingqing;
	
	/**
	 * 账号
	 */
	private String zhanghao;
	
	/**
	 * 姓名
	 */
	private String xingming;
	
	/**
	 * 记录时间
	 */
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date jilushijian;
	
	/**
	 * 记录详情
	 */
	private String jiluxiangqing;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}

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
 * 救助者
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@TableName("jiuzhuzhe")
@Data
public class JiuzhuzheEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiuzhuzheEntity() {
		
	}
	
	public JiuzhuzheEntity(T t) {
		try {
			BeanUtils.copyProperties(t,this);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	/**
	 * 主键id
	 */
    @TableId
	private Long id;
	/**
	 * 救助账号
	 */
	private String jiuzhuzhanghao;
	
	/**
	 * 密码
	 */
	private String mima;
	
	/**
	 * 救助人名
	 */
	private String jiuzhurenming;
	
	/**
	 * 性别
	 */
	private String xingbie;
	
	/**
	 * 联系电话
	 */
	private String lianxidianhua;
	
	/**
	 * 头像
	 */
	private String touxiang;
	
	/**
	 * 状态
	 */
	private Integer status;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

}

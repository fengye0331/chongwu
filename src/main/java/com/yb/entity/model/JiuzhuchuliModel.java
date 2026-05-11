package com.yb.entity.model;

import com.yb.entity.JiuzhuchuliEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 救助处理
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public class JiuzhuchuliModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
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
	 * 处理情况
	 */
	
	private String chuliqingkuang;
		
	/**
	 * 账号
	 */
	
	private String zhanghao;
		
	/**
	 * 救助账号
	 */
	
	private String jiuzhuzhanghao;
		
	/**
	 * 救助人名
	 */
	
	private String jiuzhurenming;
		
	/**
	 * 登记时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date dengjishijian;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 评分
	 */
	
	private Double totalscore;
				
	
	/**
	 * 设置：图片
	 */
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
				
	
	/**
	 * 设置：救助简介
	 */
	 
	public void setJiuzhujianjie(String jiuzhujianjie) {
		this.jiuzhujianjie = jiuzhujianjie;
	}
	
	/**
	 * 获取：救助简介
	 */
	public String getJiuzhujianjie() {
		return jiuzhujianjie;
	}
				
	
	/**
	 * 设置：宠物种类
	 */
	 
	public void setChongwuzhonglei(String chongwuzhonglei) {
		this.chongwuzhonglei = chongwuzhonglei;
	}
	
	/**
	 * 获取：宠物种类
	 */
	public String getChongwuzhonglei() {
		return chongwuzhonglei;
	}
				
	
	/**
	 * 设置：处理情况
	 */
	 
	public void setChuliqingkuang(String chuliqingkuang) {
		this.chuliqingkuang = chuliqingkuang;
	}
	
	/**
	 * 获取：处理情况
	 */
	public String getChuliqingkuang() {
		return chuliqingkuang;
	}
				
	
	/**
	 * 设置：账号
	 */
	 
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}
				
	
	/**
	 * 设置：救助账号
	 */
	 
	public void setJiuzhuzhanghao(String jiuzhuzhanghao) {
		this.jiuzhuzhanghao = jiuzhuzhanghao;
	}
	
	/**
	 * 获取：救助账号
	 */
	public String getJiuzhuzhanghao() {
		return jiuzhuzhanghao;
	}
				
	
	/**
	 * 设置：救助人名
	 */
	 
	public void setJiuzhurenming(String jiuzhurenming) {
		this.jiuzhurenming = jiuzhurenming;
	}
	
	/**
	 * 获取：救助人名
	 */
	public String getJiuzhurenming() {
		return jiuzhurenming;
	}
				
	
	/**
	 * 设置：登记时间
	 */
	 
	public void setDengjishijian(Date dengjishijian) {
		this.dengjishijian = dengjishijian;
	}
	
	/**
	 * 获取：登记时间
	 */
	public Date getDengjishijian() {
		return dengjishijian;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：评分
	 */
	 
	public void setTotalscore(Double totalscore) {
		this.totalscore = totalscore;
	}
	
	/**
	 * 获取：评分
	 */
	public Double getTotalscore() {
		return totalscore;
	}
			
}

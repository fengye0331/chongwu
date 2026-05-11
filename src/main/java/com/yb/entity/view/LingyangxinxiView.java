package com.yb.entity.view;

import com.yb.entity.LingyangxinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 领养信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@TableName("lingyangxinxi")
public class LingyangxinxiView  extends LingyangxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public LingyangxinxiView(){
	}
 
 	public LingyangxinxiView(LingyangxinxiEntity lingyangxinxiEntity){
 	try {
			BeanUtils.copyProperties(lingyangxinxiEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}

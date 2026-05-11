package com.yb.entity.view;

import com.yb.entity.DiscussjiuzhuchuliEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.yb.utils.EncryptUtil;
 

/**
 * 救助处理评论
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-18 13:59:33
 */
@TableName("discussjiuzhuchuli")
public class DiscussjiuzhuchuliView  extends DiscussjiuzhuchuliEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscussjiuzhuchuliView(){
	}
 
 	public DiscussjiuzhuchuliView(DiscussjiuzhuchuliEntity discussjiuzhuchuliEntity){
 	try {
			BeanUtils.copyProperties(discussjiuzhuchuliEntity,this);
		} catch (BeansException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}

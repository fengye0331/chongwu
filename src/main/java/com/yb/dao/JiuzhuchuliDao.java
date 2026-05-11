package com.yb.dao;

import com.yb.entity.JiuzhuchuliEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.JiuzhuchuliVO;
import com.yb.entity.view.JiuzhuchuliView;


/**
 * 救助处理
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface JiuzhuchuliDao extends BaseMapper<JiuzhuchuliEntity> {
	
	List<JiuzhuchuliVO> selectListVO(@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);
	
	JiuzhuchuliVO selectVO(@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);
	
	List<JiuzhuchuliView> selectListView(@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);

	List<JiuzhuchuliView> selectListView(Page page,@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);

	
	JiuzhuchuliView selectView(@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);
	

}

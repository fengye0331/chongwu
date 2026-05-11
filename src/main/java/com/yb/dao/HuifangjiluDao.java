package com.yb.dao;

import com.yb.entity.HuifangjiluEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.HuifangjiluVO;
import com.yb.entity.view.HuifangjiluView;


/**
 * 回访记录
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface HuifangjiluDao extends BaseMapper<HuifangjiluEntity> {
	
	List<HuifangjiluVO> selectListVO(@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);
	
	HuifangjiluVO selectVO(@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);
	
	List<HuifangjiluView> selectListView(@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);

	List<HuifangjiluView> selectListView(Page page,@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);

	
	HuifangjiluView selectView(@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);
	

}

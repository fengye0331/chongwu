package com.yb.dao;

import com.yb.entity.JiuzhuxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.JiuzhuxinxiVO;
import com.yb.entity.view.JiuzhuxinxiView;


/**
 * 救助信息
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface JiuzhuxinxiDao extends BaseMapper<JiuzhuxinxiEntity> {
	
	List<JiuzhuxinxiVO> selectListVO(@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);
	
	JiuzhuxinxiVO selectVO(@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);
	
	List<JiuzhuxinxiView> selectListView(@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);

	List<JiuzhuxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);

	
	JiuzhuxinxiView selectView(@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);



}

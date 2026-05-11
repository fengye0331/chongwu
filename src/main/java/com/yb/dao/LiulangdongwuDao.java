package com.yb.dao;

import com.yb.entity.LiulangdongwuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LiulangdongwuVO;
import com.yb.entity.view.LiulangdongwuView;


/**
 * 流浪动物
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface LiulangdongwuDao extends BaseMapper<LiulangdongwuEntity> {
	
	List<LiulangdongwuVO> selectListVO(@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);
	
	LiulangdongwuVO selectVO(@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);
	
	List<LiulangdongwuView> selectListView(@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);

	List<LiulangdongwuView> selectListView(Page page,@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);

	
	LiulangdongwuView selectView(@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);



}

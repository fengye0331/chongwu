package com.yb.dao;

import com.yb.entity.DiscussliulangdongwuEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussliulangdongwuVO;
import com.yb.entity.view.DiscussliulangdongwuView;


/**
 * 流浪动物评论
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface DiscussliulangdongwuDao extends BaseMapper<DiscussliulangdongwuEntity> {
	
	List<DiscussliulangdongwuVO> selectListVO(@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);
	
	DiscussliulangdongwuVO selectVO(@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);
	
	List<DiscussliulangdongwuView> selectListView(@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);

	List<DiscussliulangdongwuView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);

	
	DiscussliulangdongwuView selectView(@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);
	

}

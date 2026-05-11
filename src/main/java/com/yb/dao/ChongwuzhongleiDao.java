package com.yb.dao;

import com.yb.entity.ChongwuzhongleiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ChongwuzhongleiVO;
import com.yb.entity.view.ChongwuzhongleiView;


/**
 * 宠物种类
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface ChongwuzhongleiDao extends BaseMapper<ChongwuzhongleiEntity> {
	
	List<ChongwuzhongleiVO> selectListVO(@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);
	
	ChongwuzhongleiVO selectVO(@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);
	
	List<ChongwuzhongleiView> selectListView(@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);

	List<ChongwuzhongleiView> selectListView(Page page,@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);

	
	ChongwuzhongleiView selectView(@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);
	

}

package com.yb.dao;

import com.yb.entity.TongzhigonggaoEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.TongzhigonggaoVO;
import com.yb.entity.view.TongzhigonggaoView;


/**
 * 通知公告
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface TongzhigonggaoDao extends BaseMapper<TongzhigonggaoEntity> {
	
	List<TongzhigonggaoVO> selectListVO(@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);
	
	TongzhigonggaoVO selectVO(@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);
	
	List<TongzhigonggaoView> selectListView(@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);

	List<TongzhigonggaoView> selectListView(Page page,@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);

	
	TongzhigonggaoView selectView(@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);
	

}

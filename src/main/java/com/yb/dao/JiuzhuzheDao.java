package com.yb.dao;

import com.yb.entity.JiuzhuzheEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.JiuzhuzheVO;
import com.yb.entity.view.JiuzhuzheView;


/**
 * 救助者
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface JiuzhuzheDao extends BaseMapper<JiuzhuzheEntity> {
	
	List<JiuzhuzheVO> selectListVO(@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);
	
	JiuzhuzheVO selectVO(@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);
	
	List<JiuzhuzheView> selectListView(@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);

	List<JiuzhuzheView> selectListView(Page page,@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);

	
	JiuzhuzheView selectView(@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);
	

}

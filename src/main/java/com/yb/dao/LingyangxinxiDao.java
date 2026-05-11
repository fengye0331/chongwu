package com.yb.dao;

import com.yb.entity.LingyangxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LingyangxinxiVO;
import com.yb.entity.view.LingyangxinxiView;


/**
 * 领养信息
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface LingyangxinxiDao extends BaseMapper<LingyangxinxiEntity> {
	
	List<LingyangxinxiVO> selectListVO(@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);
	
	LingyangxinxiVO selectVO(@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);
	
	List<LingyangxinxiView> selectListView(@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);

	List<LingyangxinxiView> selectListView(Page page,@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);

	
	LingyangxinxiView selectView(@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);
	

}

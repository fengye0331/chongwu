package com.yb.dao;

import com.yb.entity.AboutusEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.AboutusVO;
import com.yb.entity.view.AboutusView;


/**
 * 关于我们
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface AboutusDao extends BaseMapper<AboutusEntity> {
	
	List<AboutusVO> selectListVO(@Param("ew") QueryWrapper<AboutusEntity> wrapper);
	
	AboutusVO selectVO(@Param("ew") QueryWrapper<AboutusEntity> wrapper);
	
	List<AboutusView> selectListView(@Param("ew") QueryWrapper<AboutusEntity> wrapper);

	List<AboutusView> selectListView(Page page,@Param("ew") QueryWrapper<AboutusEntity> wrapper);

	
	AboutusView selectView(@Param("ew") QueryWrapper<AboutusEntity> wrapper);
	

}

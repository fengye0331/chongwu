package com.yb.dao;

import com.yb.entity.LingyanghetongEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LingyanghetongVO;
import com.yb.entity.view.LingyanghetongView;


/**
 * 领养合同
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface LingyanghetongDao extends BaseMapper<LingyanghetongEntity> {
	
	List<LingyanghetongVO> selectListVO(@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);
	
	LingyanghetongVO selectVO(@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);
	
	List<LingyanghetongView> selectListView(@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);

	List<LingyanghetongView> selectListView(Page page,@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);

	
	LingyanghetongView selectView(@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);
	

}

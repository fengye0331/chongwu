package com.yb.dao;

import com.yb.entity.DiscussjiuzhuchuliEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DiscussjiuzhuchuliVO;
import com.yb.entity.view.DiscussjiuzhuchuliView;


/**
 * 救助处理评论
 * 
 * @author 
 * @email 
 * @date 2026-03-18 13:59:33
 */
public interface DiscussjiuzhuchuliDao extends BaseMapper<DiscussjiuzhuchuliEntity> {
	
	List<DiscussjiuzhuchuliVO> selectListVO(@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
	
	DiscussjiuzhuchuliVO selectVO(@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
	
	List<DiscussjiuzhuchuliView> selectListView(@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);

	List<DiscussjiuzhuchuliView> selectListView(Page page,@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);

	
	DiscussjiuzhuchuliView selectView(@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
	

}

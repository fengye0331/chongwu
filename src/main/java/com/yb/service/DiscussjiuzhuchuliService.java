package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussjiuzhuchuliEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussjiuzhuchuliVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussjiuzhuchuliView;


/**
 * 救助处理评论
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:33
 */
public interface DiscussjiuzhuchuliService extends IService<DiscussjiuzhuchuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussjiuzhuchuliVO> selectListVO(QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
   	
   	DiscussjiuzhuchuliVO selectVO(@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
   	
   	List<DiscussjiuzhuchuliView> selectListView(QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
   	
   	DiscussjiuzhuchuliView selectView(@Param("ew") QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussjiuzhuchuliEntity> wrapper);

   	

}


package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.DiscussliulangdongwuEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.DiscussliulangdongwuVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.DiscussliulangdongwuView;


/**
 * 流浪动物评论
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface DiscussliulangdongwuService extends IService<DiscussliulangdongwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussliulangdongwuVO> selectListVO(QueryWrapper<DiscussliulangdongwuEntity> wrapper);
   	
   	DiscussliulangdongwuVO selectVO(@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);
   	
   	List<DiscussliulangdongwuView> selectListView(QueryWrapper<DiscussliulangdongwuEntity> wrapper);
   	
   	DiscussliulangdongwuView selectView(@Param("ew") QueryWrapper<DiscussliulangdongwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<DiscussliulangdongwuEntity> wrapper);

   	

}


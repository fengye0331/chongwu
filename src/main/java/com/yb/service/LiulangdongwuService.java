package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LiulangdongwuEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LiulangdongwuVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LiulangdongwuView;


/**
 * 流浪动物
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface LiulangdongwuService extends IService<LiulangdongwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LiulangdongwuVO> selectListVO(QueryWrapper<LiulangdongwuEntity> wrapper);
   	
   	LiulangdongwuVO selectVO(@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);
   	
   	List<LiulangdongwuView> selectListView(QueryWrapper<LiulangdongwuEntity> wrapper);
   	
   	LiulangdongwuView selectView(@Param("ew") QueryWrapper<LiulangdongwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LiulangdongwuEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<LiulangdongwuEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<LiulangdongwuEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<LiulangdongwuEntity> wrapper);



}


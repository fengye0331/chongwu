package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.JiuzhuxinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.JiuzhuxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.JiuzhuxinxiView;


/**
 * 救助信息
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface JiuzhuxinxiService extends IService<JiuzhuxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiuzhuxinxiVO> selectListVO(QueryWrapper<JiuzhuxinxiEntity> wrapper);
   	
   	JiuzhuxinxiVO selectVO(@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);
   	
   	List<JiuzhuxinxiView> selectListView(QueryWrapper<JiuzhuxinxiEntity> wrapper);
   	
   	JiuzhuxinxiView selectView(@Param("ew") QueryWrapper<JiuzhuxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<JiuzhuxinxiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<JiuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<JiuzhuxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<JiuzhuxinxiEntity> wrapper);



}


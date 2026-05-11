package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.HuifangjiluEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.HuifangjiluVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.HuifangjiluView;


/**
 * 回访记录
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface HuifangjiluService extends IService<HuifangjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HuifangjiluVO> selectListVO(QueryWrapper<HuifangjiluEntity> wrapper);
   	
   	HuifangjiluVO selectVO(@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);
   	
   	List<HuifangjiluView> selectListView(QueryWrapper<HuifangjiluEntity> wrapper);
   	
   	HuifangjiluView selectView(@Param("ew") QueryWrapper<HuifangjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<HuifangjiluEntity> wrapper);

   	

}


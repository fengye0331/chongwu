package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.JiuzhuzheEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.JiuzhuzheVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.JiuzhuzheView;


/**
 * 救助者
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface JiuzhuzheService extends IService<JiuzhuzheEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiuzhuzheVO> selectListVO(QueryWrapper<JiuzhuzheEntity> wrapper);
   	
   	JiuzhuzheVO selectVO(@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);
   	
   	List<JiuzhuzheView> selectListView(QueryWrapper<JiuzhuzheEntity> wrapper);
   	
   	JiuzhuzheView selectView(@Param("ew") QueryWrapper<JiuzhuzheEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<JiuzhuzheEntity> wrapper);

   	

}


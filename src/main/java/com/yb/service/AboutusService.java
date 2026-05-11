package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.AboutusEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.AboutusVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.AboutusView;


/**
 * 关于我们
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface AboutusService extends IService<AboutusEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<AboutusVO> selectListVO(QueryWrapper<AboutusEntity> wrapper);
   	
   	AboutusVO selectVO(@Param("ew") QueryWrapper<AboutusEntity> wrapper);
   	
   	List<AboutusView> selectListView(QueryWrapper<AboutusEntity> wrapper);
   	
   	AboutusView selectView(@Param("ew") QueryWrapper<AboutusEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<AboutusEntity> wrapper);

   	

}


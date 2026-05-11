package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.JiuzhuchuliEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.JiuzhuchuliVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.JiuzhuchuliView;


/**
 * 救助处理
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface JiuzhuchuliService extends IService<JiuzhuchuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiuzhuchuliVO> selectListVO(QueryWrapper<JiuzhuchuliEntity> wrapper);
   	
   	JiuzhuchuliVO selectVO(@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);
   	
   	List<JiuzhuchuliView> selectListView(QueryWrapper<JiuzhuchuliEntity> wrapper);
   	
   	JiuzhuchuliView selectView(@Param("ew") QueryWrapper<JiuzhuchuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<JiuzhuchuliEntity> wrapper);

   	

}


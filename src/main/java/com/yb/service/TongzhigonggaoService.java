package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.TongzhigonggaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.TongzhigonggaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.TongzhigonggaoView;


/**
 * 通知公告
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface TongzhigonggaoService extends IService<TongzhigonggaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TongzhigonggaoVO> selectListVO(QueryWrapper<TongzhigonggaoEntity> wrapper);
   	
   	TongzhigonggaoVO selectVO(@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);
   	
   	List<TongzhigonggaoView> selectListView(QueryWrapper<TongzhigonggaoEntity> wrapper);
   	
   	TongzhigonggaoView selectView(@Param("ew") QueryWrapper<TongzhigonggaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<TongzhigonggaoEntity> wrapper);

   	

}


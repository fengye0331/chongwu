package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LingyangxinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LingyangxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LingyangxinxiView;


/**
 * 领养信息
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface LingyangxinxiService extends IService<LingyangxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LingyangxinxiVO> selectListVO(QueryWrapper<LingyangxinxiEntity> wrapper);
   	
   	LingyangxinxiVO selectVO(@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);
   	
   	List<LingyangxinxiView> selectListView(QueryWrapper<LingyangxinxiEntity> wrapper);
   	
   	LingyangxinxiView selectView(@Param("ew") QueryWrapper<LingyangxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LingyangxinxiEntity> wrapper);

   	

}


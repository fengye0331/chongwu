package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LingyanghetongEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LingyanghetongVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LingyanghetongView;


/**
 * 领养合同
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface LingyanghetongService extends IService<LingyanghetongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LingyanghetongVO> selectListVO(QueryWrapper<LingyanghetongEntity> wrapper);
   	
   	LingyanghetongVO selectVO(@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);
   	
   	List<LingyanghetongView> selectListView(QueryWrapper<LingyanghetongEntity> wrapper);
   	
   	LingyanghetongView selectView(@Param("ew") QueryWrapper<LingyanghetongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LingyanghetongEntity> wrapper);

   	

}


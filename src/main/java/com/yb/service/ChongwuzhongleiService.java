package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ChongwuzhongleiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ChongwuzhongleiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ChongwuzhongleiView;


/**
 * 宠物种类
 *
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
public interface ChongwuzhongleiService extends IService<ChongwuzhongleiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChongwuzhongleiVO> selectListVO(QueryWrapper<ChongwuzhongleiEntity> wrapper);
   	
   	ChongwuzhongleiVO selectVO(@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);
   	
   	List<ChongwuzhongleiView> selectListView(QueryWrapper<ChongwuzhongleiEntity> wrapper);
   	
   	ChongwuzhongleiView selectView(@Param("ew") QueryWrapper<ChongwuzhongleiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ChongwuzhongleiEntity> wrapper);

   	

}


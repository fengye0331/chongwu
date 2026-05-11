package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChongwuzhongleiDao;
import com.yb.entity.ChongwuzhongleiEntity;
import com.yb.service.ChongwuzhongleiService;
import com.yb.entity.vo.ChongwuzhongleiVO;
import com.yb.entity.view.ChongwuzhongleiView;

@Service("chongwuzhongleiService")
public class ChongwuzhongleiServiceImpl extends ServiceImpl<ChongwuzhongleiDao, ChongwuzhongleiEntity> implements ChongwuzhongleiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChongwuzhongleiEntity> page = baseMapper.selectPage(new Query<ChongwuzhongleiEntity>(params).getPage(),new QueryWrapper<ChongwuzhongleiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChongwuzhongleiEntity> wrapper) {
        Page<ChongwuzhongleiEntity> page = baseMapper.selectPage(new Query<ChongwuzhongleiEntity>(params).getPage(),wrapper);
        Page<ChongwuzhongleiView> pageVo = (Page<ChongwuzhongleiView>)page.convert(ChongwuzhongleiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChongwuzhongleiVO> selectListVO(QueryWrapper<ChongwuzhongleiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChongwuzhongleiVO selectVO(QueryWrapper<ChongwuzhongleiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChongwuzhongleiView> selectListView(QueryWrapper<ChongwuzhongleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChongwuzhongleiView selectView(QueryWrapper<ChongwuzhongleiEntity> wrapper) {
        ChongwuzhongleiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChongwuzhongleiView(entity);
        } else {
            return null;
        }
	}


}

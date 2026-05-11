package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.HuifangjiluDao;
import com.yb.entity.HuifangjiluEntity;
import com.yb.service.HuifangjiluService;
import com.yb.entity.vo.HuifangjiluVO;
import com.yb.entity.view.HuifangjiluView;

@Service("huifangjiluService")
public class HuifangjiluServiceImpl extends ServiceImpl<HuifangjiluDao, HuifangjiluEntity> implements HuifangjiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuifangjiluEntity> page = baseMapper.selectPage(new Query<HuifangjiluEntity>(params).getPage(),new QueryWrapper<HuifangjiluEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<HuifangjiluEntity> wrapper) {
        Page<HuifangjiluEntity> page = baseMapper.selectPage(new Query<HuifangjiluEntity>(params).getPage(),wrapper);
        Page<HuifangjiluView> pageVo = (Page<HuifangjiluView>)page.convert(HuifangjiluView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<HuifangjiluVO> selectListVO(QueryWrapper<HuifangjiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuifangjiluVO selectVO(QueryWrapper<HuifangjiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuifangjiluView> selectListView(QueryWrapper<HuifangjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuifangjiluView selectView(QueryWrapper<HuifangjiluEntity> wrapper) {
        HuifangjiluEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new HuifangjiluView(entity);
        } else {
            return null;
        }
	}


}

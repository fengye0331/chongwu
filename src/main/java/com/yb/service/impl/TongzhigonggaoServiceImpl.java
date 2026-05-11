package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.TongzhigonggaoDao;
import com.yb.entity.TongzhigonggaoEntity;
import com.yb.service.TongzhigonggaoService;
import com.yb.entity.vo.TongzhigonggaoVO;
import com.yb.entity.view.TongzhigonggaoView;

@Service("tongzhigonggaoService")
public class TongzhigonggaoServiceImpl extends ServiceImpl<TongzhigonggaoDao, TongzhigonggaoEntity> implements TongzhigonggaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TongzhigonggaoEntity> page = baseMapper.selectPage(new Query<TongzhigonggaoEntity>(params).getPage(),new QueryWrapper<TongzhigonggaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<TongzhigonggaoEntity> wrapper) {
        Page<TongzhigonggaoEntity> page = baseMapper.selectPage(new Query<TongzhigonggaoEntity>(params).getPage(),wrapper);
        Page<TongzhigonggaoView> pageVo = (Page<TongzhigonggaoView>)page.convert(TongzhigonggaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<TongzhigonggaoVO> selectListVO(QueryWrapper<TongzhigonggaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public TongzhigonggaoVO selectVO(QueryWrapper<TongzhigonggaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<TongzhigonggaoView> selectListView(QueryWrapper<TongzhigonggaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TongzhigonggaoView selectView(QueryWrapper<TongzhigonggaoEntity> wrapper) {
        TongzhigonggaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new TongzhigonggaoView(entity);
        } else {
            return null;
        }
	}


}

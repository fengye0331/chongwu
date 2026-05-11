package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussliulangdongwuDao;
import com.yb.entity.DiscussliulangdongwuEntity;
import com.yb.service.DiscussliulangdongwuService;
import com.yb.entity.vo.DiscussliulangdongwuVO;
import com.yb.entity.view.DiscussliulangdongwuView;

@Service("discussliulangdongwuService")
public class DiscussliulangdongwuServiceImpl extends ServiceImpl<DiscussliulangdongwuDao, DiscussliulangdongwuEntity> implements DiscussliulangdongwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussliulangdongwuEntity> page = baseMapper.selectPage(new Query<DiscussliulangdongwuEntity>(params).getPage(),new QueryWrapper<DiscussliulangdongwuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussliulangdongwuEntity> wrapper) {
        Page<DiscussliulangdongwuEntity> page = baseMapper.selectPage(new Query<DiscussliulangdongwuEntity>(params).getPage(),wrapper);
        Page<DiscussliulangdongwuView> pageVo = (Page<DiscussliulangdongwuView>)page.convert(DiscussliulangdongwuView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussliulangdongwuVO> selectListVO(QueryWrapper<DiscussliulangdongwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussliulangdongwuVO selectVO(QueryWrapper<DiscussliulangdongwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussliulangdongwuView> selectListView(QueryWrapper<DiscussliulangdongwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussliulangdongwuView selectView(QueryWrapper<DiscussliulangdongwuEntity> wrapper) {
        DiscussliulangdongwuEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussliulangdongwuView(entity);
        } else {
            return null;
        }
	}


}

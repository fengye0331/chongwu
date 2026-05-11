package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscussjiuzhuchuliDao;
import com.yb.entity.DiscussjiuzhuchuliEntity;
import com.yb.service.DiscussjiuzhuchuliService;
import com.yb.entity.vo.DiscussjiuzhuchuliVO;
import com.yb.entity.view.DiscussjiuzhuchuliView;

@Service("discussjiuzhuchuliService")
public class DiscussjiuzhuchuliServiceImpl extends ServiceImpl<DiscussjiuzhuchuliDao, DiscussjiuzhuchuliEntity> implements DiscussjiuzhuchuliService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjiuzhuchuliEntity> page = baseMapper.selectPage(new Query<DiscussjiuzhuchuliEntity>(params).getPage(),new QueryWrapper<DiscussjiuzhuchuliEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscussjiuzhuchuliEntity> wrapper) {
        Page<DiscussjiuzhuchuliEntity> page = baseMapper.selectPage(new Query<DiscussjiuzhuchuliEntity>(params).getPage(),wrapper);
        Page<DiscussjiuzhuchuliView> pageVo = (Page<DiscussjiuzhuchuliView>)page.convert(DiscussjiuzhuchuliView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscussjiuzhuchuliVO> selectListVO(QueryWrapper<DiscussjiuzhuchuliEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussjiuzhuchuliVO selectVO(QueryWrapper<DiscussjiuzhuchuliEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussjiuzhuchuliView> selectListView(QueryWrapper<DiscussjiuzhuchuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussjiuzhuchuliView selectView(QueryWrapper<DiscussjiuzhuchuliEntity> wrapper) {
        DiscussjiuzhuchuliEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscussjiuzhuchuliView(entity);
        } else {
            return null;
        }
	}


}

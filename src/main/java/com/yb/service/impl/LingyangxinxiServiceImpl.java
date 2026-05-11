package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LingyangxinxiDao;
import com.yb.entity.LingyangxinxiEntity;
import com.yb.service.LingyangxinxiService;
import com.yb.entity.vo.LingyangxinxiVO;
import com.yb.entity.view.LingyangxinxiView;

@Service("lingyangxinxiService")
public class LingyangxinxiServiceImpl extends ServiceImpl<LingyangxinxiDao, LingyangxinxiEntity> implements LingyangxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LingyangxinxiEntity> page = baseMapper.selectPage(new Query<LingyangxinxiEntity>(params).getPage(),new QueryWrapper<LingyangxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LingyangxinxiEntity> wrapper) {
        Page<LingyangxinxiEntity> page = baseMapper.selectPage(new Query<LingyangxinxiEntity>(params).getPage(),wrapper);
        Page<LingyangxinxiView> pageVo = (Page<LingyangxinxiView>)page.convert(LingyangxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LingyangxinxiVO> selectListVO(QueryWrapper<LingyangxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LingyangxinxiVO selectVO(QueryWrapper<LingyangxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LingyangxinxiView> selectListView(QueryWrapper<LingyangxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LingyangxinxiView selectView(QueryWrapper<LingyangxinxiEntity> wrapper) {
        LingyangxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LingyangxinxiView(entity);
        } else {
            return null;
        }
	}


}

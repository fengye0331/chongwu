package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LingyanghetongDao;
import com.yb.entity.LingyanghetongEntity;
import com.yb.service.LingyanghetongService;
import com.yb.entity.vo.LingyanghetongVO;
import com.yb.entity.view.LingyanghetongView;

@Service("lingyanghetongService")
public class LingyanghetongServiceImpl extends ServiceImpl<LingyanghetongDao, LingyanghetongEntity> implements LingyanghetongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LingyanghetongEntity> page = baseMapper.selectPage(new Query<LingyanghetongEntity>(params).getPage(),new QueryWrapper<LingyanghetongEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LingyanghetongEntity> wrapper) {
        Page<LingyanghetongEntity> page = baseMapper.selectPage(new Query<LingyanghetongEntity>(params).getPage(),wrapper);
        Page<LingyanghetongView> pageVo = (Page<LingyanghetongView>)page.convert(LingyanghetongView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LingyanghetongVO> selectListVO(QueryWrapper<LingyanghetongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LingyanghetongVO selectVO(QueryWrapper<LingyanghetongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LingyanghetongView> selectListView(QueryWrapper<LingyanghetongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LingyanghetongView selectView(QueryWrapper<LingyanghetongEntity> wrapper) {
        LingyanghetongEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LingyanghetongView(entity);
        } else {
            return null;
        }
	}


}

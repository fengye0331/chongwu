package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.JiuzhuzheDao;
import com.yb.entity.JiuzhuzheEntity;
import com.yb.service.JiuzhuzheService;
import com.yb.entity.vo.JiuzhuzheVO;
import com.yb.entity.view.JiuzhuzheView;
import com.yb.service.TokenService;
import com.yb.entity.TokenEntity;

@Service("jiuzhuzheService")
public class JiuzhuzheServiceImpl extends ServiceImpl<JiuzhuzheDao, JiuzhuzheEntity> implements JiuzhuzheService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiuzhuzheEntity> page = baseMapper.selectPage(new Query<JiuzhuzheEntity>(params).getPage(),new QueryWrapper<JiuzhuzheEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<JiuzhuzheEntity> wrapper) {
        Page<JiuzhuzheEntity> page = baseMapper.selectPage(new Query<JiuzhuzheEntity>(params).getPage(),wrapper);
        Page<JiuzhuzheView> pageVo = (Page<JiuzhuzheView>)page.convert(JiuzhuzheView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<JiuzhuzheVO> selectListVO(QueryWrapper<JiuzhuzheEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiuzhuzheVO selectVO(QueryWrapper<JiuzhuzheEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiuzhuzheView> selectListView(QueryWrapper<JiuzhuzheEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiuzhuzheView selectView(QueryWrapper<JiuzhuzheEntity> wrapper) {
        JiuzhuzheEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new JiuzhuzheView(entity);
        } else {
            return null;
        }
	}


}

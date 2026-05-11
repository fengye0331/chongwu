package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.JiuzhuchuliDao;
import com.yb.entity.JiuzhuchuliEntity;
import com.yb.service.JiuzhuchuliService;
import com.yb.entity.vo.JiuzhuchuliVO;
import com.yb.entity.view.JiuzhuchuliView;

@Service("jiuzhuchuliService")
public class JiuzhuchuliServiceImpl extends ServiceImpl<JiuzhuchuliDao, JiuzhuchuliEntity> implements JiuzhuchuliService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiuzhuchuliEntity> page = baseMapper.selectPage(new Query<JiuzhuchuliEntity>(params).getPage(),new QueryWrapper<JiuzhuchuliEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<JiuzhuchuliEntity> wrapper) {
        Page<JiuzhuchuliEntity> page = baseMapper.selectPage(new Query<JiuzhuchuliEntity>(params).getPage(),wrapper);
        Page<JiuzhuchuliView> pageVo = (Page<JiuzhuchuliView>)page.convert(JiuzhuchuliView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<JiuzhuchuliVO> selectListVO(QueryWrapper<JiuzhuchuliEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiuzhuchuliVO selectVO(QueryWrapper<JiuzhuchuliEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiuzhuchuliView> selectListView(QueryWrapper<JiuzhuchuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiuzhuchuliView selectView(QueryWrapper<JiuzhuchuliEntity> wrapper) {
        JiuzhuchuliEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new JiuzhuchuliView(entity);
        } else {
            return null;
        }
	}


}

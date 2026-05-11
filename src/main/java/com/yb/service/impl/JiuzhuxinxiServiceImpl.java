package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.JiuzhuxinxiDao;
import com.yb.entity.JiuzhuxinxiEntity;
import com.yb.service.JiuzhuxinxiService;
import com.yb.entity.vo.JiuzhuxinxiVO;
import com.yb.entity.view.JiuzhuxinxiView;

@Service("jiuzhuxinxiService")
public class JiuzhuxinxiServiceImpl extends ServiceImpl<JiuzhuxinxiDao, JiuzhuxinxiEntity> implements JiuzhuxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiuzhuxinxiEntity> page = baseMapper.selectPage(new Query<JiuzhuxinxiEntity>(params).getPage(),new QueryWrapper<JiuzhuxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<JiuzhuxinxiEntity> wrapper) {
        Page<JiuzhuxinxiEntity> page = baseMapper.selectPage(new Query<JiuzhuxinxiEntity>(params).getPage(),wrapper);
        Page<JiuzhuxinxiView> pageVo = (Page<JiuzhuxinxiView>)page.convert(JiuzhuxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<JiuzhuxinxiVO> selectListVO(QueryWrapper<JiuzhuxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiuzhuxinxiVO selectVO(QueryWrapper<JiuzhuxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiuzhuxinxiView> selectListView(QueryWrapper<JiuzhuxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiuzhuxinxiView selectView(QueryWrapper<JiuzhuxinxiEntity> wrapper) {
        JiuzhuxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new JiuzhuxinxiView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<JiuzhuxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<JiuzhuxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<JiuzhuxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}

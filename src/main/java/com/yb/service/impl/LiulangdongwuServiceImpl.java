package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LiulangdongwuDao;
import com.yb.entity.LiulangdongwuEntity;
import com.yb.service.LiulangdongwuService;
import com.yb.entity.vo.LiulangdongwuVO;
import com.yb.entity.view.LiulangdongwuView;

@Service("liulangdongwuService")
public class LiulangdongwuServiceImpl extends ServiceImpl<LiulangdongwuDao, LiulangdongwuEntity> implements LiulangdongwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LiulangdongwuEntity> page = baseMapper.selectPage(new Query<LiulangdongwuEntity>(params).getPage(),new QueryWrapper<LiulangdongwuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LiulangdongwuEntity> wrapper) {
        Page<LiulangdongwuEntity> page = baseMapper.selectPage(new Query<LiulangdongwuEntity>(params).getPage(),wrapper);
        Page<LiulangdongwuView> pageVo = (Page<LiulangdongwuView>)page.convert(LiulangdongwuView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LiulangdongwuVO> selectListVO(QueryWrapper<LiulangdongwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LiulangdongwuVO selectVO(QueryWrapper<LiulangdongwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LiulangdongwuView> selectListView(QueryWrapper<LiulangdongwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LiulangdongwuView selectView(QueryWrapper<LiulangdongwuEntity> wrapper) {
        LiulangdongwuEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LiulangdongwuView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<LiulangdongwuEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<LiulangdongwuEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<LiulangdongwuEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}

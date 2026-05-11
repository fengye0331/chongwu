package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;
import com.yb.annotation.SysLog;


import com.yb.entity.HuifangjiluEntity;
import com.yb.entity.view.HuifangjiluView;

import com.yb.service.HuifangjiluService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 回访记录
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@RestController
@RequestMapping("/huifangjilu")
public class HuifangjiluController {
    @Autowired
    private HuifangjiluService huifangjiluService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuifangjiluEntity huifangjilu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiuzhuzhe")) {
			huifangjilu.setJiuzhuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			huifangjilu.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<HuifangjiluEntity> ew = new QueryWrapper<HuifangjiluEntity>();


        //查询结果
		PageUtils page = huifangjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huifangjilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HuifangjiluEntity huifangjilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date jilushijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<HuifangjiluEntity> ew = new QueryWrapper<HuifangjiluEntity>();
        if(jilushijianstart!=null) ew.ge("jilushijian", jilushijianstart);
        if(jilushijianend!=null) ew.le("jilushijian", jilushijianend);

        //查询结果
		PageUtils page = huifangjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huifangjilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuifangjiluEntity huifangjilu){
       	QueryWrapper<HuifangjiluEntity> ew = new QueryWrapper<HuifangjiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huifangjilu, "huifangjilu"));
        return R.ok().put("data", huifangjiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuifangjiluEntity huifangjilu){
        QueryWrapper< HuifangjiluEntity> ew = new QueryWrapper< HuifangjiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huifangjilu, "huifangjilu"));
		HuifangjiluView huifangjiluView =  huifangjiluService.selectView(ew);
		return R.ok("查询回访记录成功").put("data", huifangjiluView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuifangjiluEntity huifangjilu = huifangjiluService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(huifangjilu,deSens);
        return R.ok().put("data", huifangjilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuifangjiluEntity huifangjilu = huifangjiluService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(huifangjilu,deSens);
        return R.ok().put("data", huifangjilu);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增回访记录")
    public R save(@RequestBody HuifangjiluEntity huifangjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huifangjilu);
        huifangjiluService.save(huifangjilu);
        return R.ok().put("data",huifangjilu.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增回访记录")
    @RequestMapping("/add")
    public R add(@RequestBody HuifangjiluEntity huifangjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huifangjilu);
        huifangjiluService.save(huifangjilu);
        return R.ok().put("data",huifangjilu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改回访记录")
    public R update(@RequestBody HuifangjiluEntity huifangjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huifangjilu);
        //全部更新
        huifangjiluService.updateById(huifangjilu);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除回访记录")
    public R delete(@RequestBody Long[] ids){
        huifangjiluService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}

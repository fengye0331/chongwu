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


import com.yb.entity.ChongwuzhongleiEntity;
import com.yb.entity.view.ChongwuzhongleiView;

import com.yb.service.ChongwuzhongleiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 宠物种类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@RestController
@RequestMapping("/chongwuzhonglei")
public class ChongwuzhongleiController {
    @Autowired
    private ChongwuzhongleiService chongwuzhongleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongwuzhongleiEntity chongwuzhonglei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ChongwuzhongleiEntity> ew = new QueryWrapper<ChongwuzhongleiEntity>();


        //查询结果
		PageUtils page = chongwuzhongleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongwuzhonglei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChongwuzhongleiEntity chongwuzhonglei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ChongwuzhongleiEntity> ew = new QueryWrapper<ChongwuzhongleiEntity>();

        //查询结果
		PageUtils page = chongwuzhongleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongwuzhonglei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChongwuzhongleiEntity chongwuzhonglei){
       	QueryWrapper<ChongwuzhongleiEntity> ew = new QueryWrapper<ChongwuzhongleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongwuzhonglei, "chongwuzhonglei"));
        return R.ok().put("data", chongwuzhongleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChongwuzhongleiEntity chongwuzhonglei){
        QueryWrapper< ChongwuzhongleiEntity> ew = new QueryWrapper< ChongwuzhongleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongwuzhonglei, "chongwuzhonglei"));
		ChongwuzhongleiView chongwuzhongleiView =  chongwuzhongleiService.selectView(ew);
		return R.ok("查询宠物种类成功").put("data", chongwuzhongleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongwuzhongleiEntity chongwuzhonglei = chongwuzhongleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(chongwuzhonglei,deSens);
        return R.ok().put("data", chongwuzhonglei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongwuzhongleiEntity chongwuzhonglei = chongwuzhongleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(chongwuzhonglei,deSens);
        return R.ok().put("data", chongwuzhonglei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增宠物种类")
    public R save(@RequestBody ChongwuzhongleiEntity chongwuzhonglei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(chongwuzhongleiService.count(new QueryWrapper<ChongwuzhongleiEntity>().eq("chongwuzhonglei", chongwuzhonglei.getChongwuzhonglei()))>0) {
            return R.error("宠物种类已存在");
        }
        //ValidatorUtils.validateEntity(chongwuzhonglei);
        chongwuzhongleiService.save(chongwuzhonglei);
        return R.ok().put("data",chongwuzhonglei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增宠物种类")
    @RequestMapping("/add")
    public R add(@RequestBody ChongwuzhongleiEntity chongwuzhonglei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(chongwuzhongleiService.count(new QueryWrapper<ChongwuzhongleiEntity>().eq("chongwuzhonglei", chongwuzhonglei.getChongwuzhonglei()))>0) {
            return R.error("宠物种类已存在");
        }
        //ValidatorUtils.validateEntity(chongwuzhonglei);
        chongwuzhongleiService.save(chongwuzhonglei);
        return R.ok().put("data",chongwuzhonglei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改宠物种类")
    public R update(@RequestBody ChongwuzhongleiEntity chongwuzhonglei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chongwuzhonglei);
        //验证字段唯一性，否则返回错误信息
        if(chongwuzhongleiService.count(new QueryWrapper<ChongwuzhongleiEntity>().ne("id", chongwuzhonglei.getId()).eq("chongwuzhonglei", chongwuzhonglei.getChongwuzhonglei()))>0) {
            return R.error("宠物种类已存在");
        }
        //全部更新
        chongwuzhongleiService.updateById(chongwuzhonglei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除宠物种类")
    public R delete(@RequestBody Long[] ids){
        chongwuzhongleiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}

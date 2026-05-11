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


import com.yb.entity.LingyanghetongEntity;
import com.yb.entity.view.LingyanghetongView;

import com.yb.service.LingyanghetongService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 领养合同
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@RestController
@RequestMapping("/lingyanghetong")
public class LingyanghetongController {
    @Autowired
    private LingyanghetongService lingyanghetongService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LingyanghetongEntity lingyanghetong,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiuzhuzhe")) {
			lingyanghetong.setJiuzhuzhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			lingyanghetong.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<LingyanghetongEntity> ew = new QueryWrapper<LingyanghetongEntity>();


        //查询结果
		PageUtils page = lingyanghetongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingyanghetong), params), params));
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
    public R list(@RequestParam Map<String, Object> params,LingyanghetongEntity lingyanghetong,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<LingyanghetongEntity> ew = new QueryWrapper<LingyanghetongEntity>();
        if(dengjishijianstart!=null) ew.ge("dengjishijian", dengjishijianstart);
        if(dengjishijianend!=null) ew.le("dengjishijian", dengjishijianend);

        //查询结果
		PageUtils page = lingyanghetongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingyanghetong), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LingyanghetongEntity lingyanghetong){
       	QueryWrapper<LingyanghetongEntity> ew = new QueryWrapper<LingyanghetongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lingyanghetong, "lingyanghetong"));
        return R.ok().put("data", lingyanghetongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LingyanghetongEntity lingyanghetong){
        QueryWrapper< LingyanghetongEntity> ew = new QueryWrapper< LingyanghetongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lingyanghetong, "lingyanghetong"));
		LingyanghetongView lingyanghetongView =  lingyanghetongService.selectView(ew);
		return R.ok("查询领养合同成功").put("data", lingyanghetongView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LingyanghetongEntity lingyanghetong = lingyanghetongService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(lingyanghetong,deSens);
        return R.ok().put("data", lingyanghetong);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LingyanghetongEntity lingyanghetong = lingyanghetongService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(lingyanghetong,deSens);
        return R.ok().put("data", lingyanghetong);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增领养合同")
    public R save(@RequestBody LingyanghetongEntity lingyanghetong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingyanghetong);
        lingyanghetongService.save(lingyanghetong);
        return R.ok().put("data",lingyanghetong.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增领养合同")
    @RequestMapping("/add")
    public R add(@RequestBody LingyanghetongEntity lingyanghetong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingyanghetong);
        lingyanghetongService.save(lingyanghetong);
        return R.ok().put("data",lingyanghetong.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改领养合同")
    public R update(@RequestBody LingyanghetongEntity lingyanghetong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingyanghetong);
        //全部更新
        lingyanghetongService.updateById(lingyanghetong);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核领养合同")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<LingyanghetongEntity> list = new ArrayList<LingyanghetongEntity>();
        for(Long id : ids) {
            LingyanghetongEntity lingyanghetong = lingyanghetongService.getById(id);
            lingyanghetong.setSfsh(sfsh);
            lingyanghetong.setShhf(shhf);
            list.add(lingyanghetong);
        }
        lingyanghetongService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除领养合同")
    public R delete(@RequestBody Long[] ids){
        lingyanghetongService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}

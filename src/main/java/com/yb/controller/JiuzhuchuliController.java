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


import com.yb.entity.JiuzhuchuliEntity;
import com.yb.entity.view.JiuzhuchuliView;

import com.yb.service.JiuzhuchuliService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 救助处理
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@RestController
@RequestMapping("/jiuzhuchuli")
public class JiuzhuchuliController {
    @Autowired
    private JiuzhuchuliService jiuzhuchuliService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiuzhuchuliEntity jiuzhuchuli,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			jiuzhuchuli.setZhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("jiuzhuzhe")) {
			jiuzhuchuli.setJiuzhuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<JiuzhuchuliEntity> ew = new QueryWrapper<JiuzhuchuliEntity>();


        //查询结果
		PageUtils page = jiuzhuchuliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuchuli), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JiuzhuchuliEntity jiuzhuchuli,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date dengjishijianend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double totalscorestart,
                @RequestParam(required = false) Double totalscoreend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<JiuzhuchuliEntity> ew = new QueryWrapper<JiuzhuchuliEntity>();
        if(dengjishijianstart!=null) ew.ge("dengjishijian", dengjishijianstart);
        if(dengjishijianend!=null) ew.le("dengjishijian", dengjishijianend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(totalscorestart!=null) ew.ge("totalscore", totalscorestart);
        if(totalscoreend!=null) ew.le("totalscore", totalscoreend);

        //查询结果
		PageUtils page = jiuzhuchuliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuchuli), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiuzhuchuliEntity jiuzhuchuli){
       	QueryWrapper<JiuzhuchuliEntity> ew = new QueryWrapper<JiuzhuchuliEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiuzhuchuli, "jiuzhuchuli"));
        return R.ok().put("data", jiuzhuchuliService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiuzhuchuliEntity jiuzhuchuli){
        QueryWrapper< JiuzhuchuliEntity> ew = new QueryWrapper< JiuzhuchuliEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiuzhuchuli, "jiuzhuchuli"));
		JiuzhuchuliView jiuzhuchuliView =  jiuzhuchuliService.selectView(ew);
		return R.ok("查询救助处理成功").put("data", jiuzhuchuliView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiuzhuchuliEntity jiuzhuchuli = jiuzhuchuliService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiuzhuchuli,deSens);
        return R.ok().put("data", jiuzhuchuli);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiuzhuchuliEntity jiuzhuchuli = jiuzhuchuliService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiuzhuchuli,deSens);
        return R.ok().put("data", jiuzhuchuli);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增救助处理")
    public R save(@RequestBody JiuzhuchuliEntity jiuzhuchuli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuchuli);
        jiuzhuchuliService.save(jiuzhuchuli);
        return R.ok().put("data",jiuzhuchuli.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增救助处理")
    @RequestMapping("/add")
    public R add(@RequestBody JiuzhuchuliEntity jiuzhuchuli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuchuli);
        jiuzhuchuliService.save(jiuzhuchuli);
        return R.ok().put("data",jiuzhuchuli.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改救助处理")
    public R update(@RequestBody JiuzhuchuliEntity jiuzhuchuli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuchuli);
        //全部更新
        jiuzhuchuliService.updateById(jiuzhuchuli);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除救助处理")
    public R delete(@RequestBody Long[] ids){
        jiuzhuchuliService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}

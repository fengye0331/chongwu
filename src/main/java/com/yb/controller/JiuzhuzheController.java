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
import com.yb.service.TokenService;
import com.yb.entity.TokenEntity;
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


import com.yb.entity.JiuzhuzheEntity;
import com.yb.entity.view.JiuzhuzheView;

import com.yb.service.JiuzhuzheService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 救助者
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-18 13:59:32
 */
@RestController
@RequestMapping("/jiuzhuzhe")
public class JiuzhuzheController {
    @Autowired
    private JiuzhuzheService jiuzhuzheService;







	@Autowired
	private TokenService tokenService;

	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        JiuzhuzheEntity u = jiuzhuzheService.getOne(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", username));
        // 判断用户锁定状态
        if(u!=null && u.getStatus().intValue()==1) {
            //返回已锁定提示
            return R.error("账号已锁定，请联系管理员。");
        }
        if(u==null || !u.getMima().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"jiuzhuzhe",  "救助者" );
        //返回token
		return R.ok().put("token", token);
	}



	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody JiuzhuzheEntity jiuzhuzhe){
    	//ValidatorUtils.validateEntity(jiuzhuzhe);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	JiuzhuzheEntity u = jiuzhuzheService.getOne(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同救助账号，否则返回错误信息
        if(jiuzhuzheService.count(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()))>0) {
            return R.error("救助账号已存在");
        }
		Long uId = new Date().getTime();
		jiuzhuzhe.setId(uId);
        //保存用户
        jiuzhuzheService.save(jiuzhuzhe);
        return R.ok();
    }



	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}

	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        JiuzhuzheEntity u = jiuzhuzheService.getById(id);
        return R.ok().put("data", u);
    }

    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        JiuzhuzheEntity u = jiuzhuzheService.getOne(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        jiuzhuzheService.updateById(u);
        return R.ok("密码已重置为：123456");
    }

    /**
     * 获取账号列表
     */
    @RequestMapping("/accountList")
    public R getAccountList(@RequestParam Map<String, Object> params,JiuzhuzheEntity jiuzhuzhe){
        QueryWrapper<JiuzhuzheEntity> ew = new QueryWrapper<JiuzhuzheEntity>();
        QueryWrapper<JiuzhuzheEntity> wrapper =MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuzhe), params), params);
        List<Map> list = jiuzhuzheService.list(wrapper).stream().map(v -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", v.getId());
            map.put("account", v.getJiuzhuzhanghao());
            return map;
        }).collect(Collectors.toList());
        return R.ok().put("data", list);
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiuzhuzheEntity jiuzhuzhe,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<JiuzhuzheEntity> ew = new QueryWrapper<JiuzhuzheEntity>();


        //查询结果
		PageUtils page = jiuzhuzheService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuzhe), params), params));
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
    public R list(@RequestParam Map<String, Object> params,JiuzhuzheEntity jiuzhuzhe,
                @RequestParam(required = false) Double statusstart,
                @RequestParam(required = false) Double statusend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<JiuzhuzheEntity> ew = new QueryWrapper<JiuzhuzheEntity>();
        if(statusstart!=null) ew.ge("status", statusstart);
        if(statusend!=null) ew.le("status", statusend);

        //查询结果
		PageUtils page = jiuzhuzheService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiuzhuzhe), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiuzhuzheEntity jiuzhuzhe){
       	QueryWrapper<JiuzhuzheEntity> ew = new QueryWrapper<JiuzhuzheEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiuzhuzhe, "jiuzhuzhe"));
        return R.ok().put("data", jiuzhuzheService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiuzhuzheEntity jiuzhuzhe){
        QueryWrapper< JiuzhuzheEntity> ew = new QueryWrapper< JiuzhuzheEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiuzhuzhe, "jiuzhuzhe"));
		JiuzhuzheView jiuzhuzheView =  jiuzhuzheService.selectView(ew);
		return R.ok("查询救助者成功").put("data", jiuzhuzheView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiuzhuzheEntity jiuzhuzhe = jiuzhuzheService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiuzhuzhe,deSens);
        return R.ok().put("data", jiuzhuzhe);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiuzhuzheEntity jiuzhuzhe = jiuzhuzheService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(jiuzhuzhe,deSens);
        return R.ok().put("data", jiuzhuzhe);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增救助者")
    public R save(@RequestBody JiuzhuzheEntity jiuzhuzhe, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(jiuzhuzheService.count(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()))>0) {
            return R.error("救助账号已存在");
        }
        //ValidatorUtils.validateEntity(jiuzhuzhe);
        //验证账号唯一性，否则返回错误信息
        JiuzhuzheEntity u = jiuzhuzheService.getOne(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	jiuzhuzhe.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		jiuzhuzhe.setId(new Date().getTime());
        jiuzhuzheService.save(jiuzhuzhe);
        return R.ok().put("data",jiuzhuzhe.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增救助者")
    @RequestMapping("/add")
    public R add(@RequestBody JiuzhuzheEntity jiuzhuzhe, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(jiuzhuzheService.count(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()))>0) {
            return R.error("救助账号已存在");
        }
        //ValidatorUtils.validateEntity(jiuzhuzhe);
        //验证账号唯一性，否则返回错误信息
        JiuzhuzheEntity u = jiuzhuzheService.getOne(new QueryWrapper<JiuzhuzheEntity>().eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	jiuzhuzhe.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		jiuzhuzhe.setId(new Date().getTime());
        jiuzhuzheService.save(jiuzhuzhe);
        return R.ok().put("data",jiuzhuzhe.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改救助者")
    public R update(@RequestBody JiuzhuzheEntity jiuzhuzhe, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiuzhuzhe);
        //验证字段唯一性，否则返回错误信息
        if(jiuzhuzheService.count(new QueryWrapper<JiuzhuzheEntity>().ne("id", jiuzhuzhe.getId()).eq("jiuzhuzhanghao", jiuzhuzhe.getJiuzhuzhanghao()))>0) {
            return R.error("救助账号已存在");
        }
        //全部更新
        jiuzhuzheService.updateById(jiuzhuzhe);
        if(null!=jiuzhuzhe.getJiuzhuzhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(jiuzhuzhe.getJiuzhuzhanghao());
            tokenService.update(tokenEntity, new UpdateWrapper<TokenEntity>().eq("userid", jiuzhuzhe.getId()));
        }
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除救助者")
    public R delete(@RequestBody Long[] ids){
        jiuzhuzheService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}

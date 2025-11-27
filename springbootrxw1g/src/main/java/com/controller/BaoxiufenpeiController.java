package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.BaoxiufenpeiEntity;
import com.entity.view.BaoxiufenpeiView;

import com.service.BaoxiufenpeiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 报修分配
 * 后端接口
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@RestController
@RequestMapping("/baoxiufenpei")
public class BaoxiufenpeiController {
    @Autowired
    private BaoxiufenpeiService baoxiufenpeiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,BaoxiufenpeiEntity baoxiufenpei,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			baoxiufenpei.setGonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("weixiugong")) {
			baoxiufenpei.setWeixiuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<BaoxiufenpeiEntity> ew = new EntityWrapper<BaoxiufenpeiEntity>();

		PageUtils page = baoxiufenpeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baoxiufenpei), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,BaoxiufenpeiEntity baoxiufenpei, 
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			baoxiufenpei.setGonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("weixiugong")) {
			baoxiufenpei.setWeixiuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<BaoxiufenpeiEntity> ew = new EntityWrapper<BaoxiufenpeiEntity>();

		PageUtils page = baoxiufenpeiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baoxiufenpei), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( BaoxiufenpeiEntity baoxiufenpei){
       	EntityWrapper<BaoxiufenpeiEntity> ew = new EntityWrapper<BaoxiufenpeiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( baoxiufenpei, "baoxiufenpei")); 
        return R.ok().put("data", baoxiufenpeiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BaoxiufenpeiEntity baoxiufenpei){
        EntityWrapper< BaoxiufenpeiEntity> ew = new EntityWrapper< BaoxiufenpeiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( baoxiufenpei, "baoxiufenpei")); 
		BaoxiufenpeiView baoxiufenpeiView =  baoxiufenpeiService.selectView(ew);
		return R.ok("查询报修分配成功").put("data", baoxiufenpeiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        BaoxiufenpeiEntity baoxiufenpei = baoxiufenpeiService.selectById(id);
        return R.ok().put("data", baoxiufenpei);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        BaoxiufenpeiEntity baoxiufenpei = baoxiufenpeiService.selectById(id);
        return R.ok().put("data", baoxiufenpei);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody BaoxiufenpeiEntity baoxiufenpei, HttpServletRequest request){
    	baoxiufenpei.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(baoxiufenpei);
        baoxiufenpeiService.insert(baoxiufenpei);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody BaoxiufenpeiEntity baoxiufenpei, HttpServletRequest request){
    	baoxiufenpei.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(baoxiufenpei);
    	baoxiufenpei.setUserid((Long)request.getSession().getAttribute("userId"));
        baoxiufenpeiService.insert(baoxiufenpei);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody BaoxiufenpeiEntity baoxiufenpei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(baoxiufenpei);
        baoxiufenpeiService.updateById(baoxiufenpei);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        baoxiufenpeiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}

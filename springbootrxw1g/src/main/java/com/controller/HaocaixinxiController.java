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

import com.entity.HaocaixinxiEntity;
import com.entity.view.HaocaixinxiView;

import com.service.HaocaixinxiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 耗材信息
 * 后端接口
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@RestController
@RequestMapping("/haocaixinxi")
public class HaocaixinxiController {
    @Autowired
    private HaocaixinxiService haocaixinxiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HaocaixinxiEntity haocaixinxi,
		HttpServletRequest request){
        EntityWrapper<HaocaixinxiEntity> ew = new EntityWrapper<HaocaixinxiEntity>();

		PageUtils page = haocaixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, haocaixinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HaocaixinxiEntity haocaixinxi, 
		HttpServletRequest request){
        EntityWrapper<HaocaixinxiEntity> ew = new EntityWrapper<HaocaixinxiEntity>();

		PageUtils page = haocaixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, haocaixinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HaocaixinxiEntity haocaixinxi){
       	EntityWrapper<HaocaixinxiEntity> ew = new EntityWrapper<HaocaixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( haocaixinxi, "haocaixinxi")); 
        return R.ok().put("data", haocaixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HaocaixinxiEntity haocaixinxi){
        EntityWrapper< HaocaixinxiEntity> ew = new EntityWrapper< HaocaixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( haocaixinxi, "haocaixinxi")); 
		HaocaixinxiView haocaixinxiView =  haocaixinxiService.selectView(ew);
		return R.ok("查询耗材信息成功").put("data", haocaixinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HaocaixinxiEntity haocaixinxi = haocaixinxiService.selectById(id);
        return R.ok().put("data", haocaixinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HaocaixinxiEntity haocaixinxi = haocaixinxiService.selectById(id);
        return R.ok().put("data", haocaixinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HaocaixinxiEntity haocaixinxi, HttpServletRequest request){
    	haocaixinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(haocaixinxi);
        haocaixinxiService.insert(haocaixinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HaocaixinxiEntity haocaixinxi, HttpServletRequest request){
    	haocaixinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(haocaixinxi);
        haocaixinxiService.insert(haocaixinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HaocaixinxiEntity haocaixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(haocaixinxi);
        haocaixinxiService.updateById(haocaixinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        haocaixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}

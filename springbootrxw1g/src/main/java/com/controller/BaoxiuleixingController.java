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

import com.entity.BaoxiuleixingEntity;
import com.entity.view.BaoxiuleixingView;

import com.service.BaoxiuleixingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 报修类型
 * 后端接口
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@RestController
@RequestMapping("/baoxiuleixing")
public class BaoxiuleixingController {
    @Autowired
    private BaoxiuleixingService baoxiuleixingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,BaoxiuleixingEntity baoxiuleixing,
		HttpServletRequest request){
        EntityWrapper<BaoxiuleixingEntity> ew = new EntityWrapper<BaoxiuleixingEntity>();

		PageUtils page = baoxiuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baoxiuleixing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,BaoxiuleixingEntity baoxiuleixing, 
		HttpServletRequest request){
        EntityWrapper<BaoxiuleixingEntity> ew = new EntityWrapper<BaoxiuleixingEntity>();

		PageUtils page = baoxiuleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baoxiuleixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( BaoxiuleixingEntity baoxiuleixing){
       	EntityWrapper<BaoxiuleixingEntity> ew = new EntityWrapper<BaoxiuleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( baoxiuleixing, "baoxiuleixing")); 
        return R.ok().put("data", baoxiuleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BaoxiuleixingEntity baoxiuleixing){
        EntityWrapper< BaoxiuleixingEntity> ew = new EntityWrapper< BaoxiuleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( baoxiuleixing, "baoxiuleixing")); 
		BaoxiuleixingView baoxiuleixingView =  baoxiuleixingService.selectView(ew);
		return R.ok("查询报修类型成功").put("data", baoxiuleixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        BaoxiuleixingEntity baoxiuleixing = baoxiuleixingService.selectById(id);
        return R.ok().put("data", baoxiuleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        BaoxiuleixingEntity baoxiuleixing = baoxiuleixingService.selectById(id);
        return R.ok().put("data", baoxiuleixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody BaoxiuleixingEntity baoxiuleixing, HttpServletRequest request){
    	baoxiuleixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(baoxiuleixing);
        baoxiuleixingService.insert(baoxiuleixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody BaoxiuleixingEntity baoxiuleixing, HttpServletRequest request){
    	baoxiuleixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(baoxiuleixing);
        baoxiuleixingService.insert(baoxiuleixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody BaoxiuleixingEntity baoxiuleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(baoxiuleixing);
        baoxiuleixingService.updateById(baoxiuleixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        baoxiuleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}

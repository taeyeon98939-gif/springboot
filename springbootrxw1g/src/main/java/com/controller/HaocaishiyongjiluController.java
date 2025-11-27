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

import com.entity.HaocaishiyongjiluEntity;
import com.entity.view.HaocaishiyongjiluView;

import com.service.HaocaishiyongjiluService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 耗材使用记录
 * 后端接口
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@RestController
@RequestMapping("/haocaishiyongjilu")
public class HaocaishiyongjiluController {
    @Autowired
    private HaocaishiyongjiluService haocaishiyongjiluService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HaocaishiyongjiluEntity haocaishiyongjilu,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date riqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date riqiend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("weixiugong")) {
			haocaishiyongjilu.setWeixiuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<HaocaishiyongjiluEntity> ew = new EntityWrapper<HaocaishiyongjiluEntity>();
                if(riqistart!=null) ew.ge("riqi", riqistart);
                if(riqiend!=null) ew.le("riqi", riqiend);

		PageUtils page = haocaishiyongjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, haocaishiyongjilu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,HaocaishiyongjiluEntity haocaishiyongjilu, 
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date riqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date riqiend,
		HttpServletRequest request){
        EntityWrapper<HaocaishiyongjiluEntity> ew = new EntityWrapper<HaocaishiyongjiluEntity>();
                if(riqistart!=null) ew.ge("riqi", riqistart);
                if(riqiend!=null) ew.le("riqi", riqiend);

		PageUtils page = haocaishiyongjiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, haocaishiyongjilu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HaocaishiyongjiluEntity haocaishiyongjilu){
       	EntityWrapper<HaocaishiyongjiluEntity> ew = new EntityWrapper<HaocaishiyongjiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( haocaishiyongjilu, "haocaishiyongjilu")); 
        return R.ok().put("data", haocaishiyongjiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HaocaishiyongjiluEntity haocaishiyongjilu){
        EntityWrapper< HaocaishiyongjiluEntity> ew = new EntityWrapper< HaocaishiyongjiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( haocaishiyongjilu, "haocaishiyongjilu")); 
		HaocaishiyongjiluView haocaishiyongjiluView =  haocaishiyongjiluService.selectView(ew);
		return R.ok("查询耗材使用记录成功").put("data", haocaishiyongjiluView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HaocaishiyongjiluEntity haocaishiyongjilu = haocaishiyongjiluService.selectById(id);
        return R.ok().put("data", haocaishiyongjilu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HaocaishiyongjiluEntity haocaishiyongjilu = haocaishiyongjiluService.selectById(id);
        return R.ok().put("data", haocaishiyongjilu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HaocaishiyongjiluEntity haocaishiyongjilu, HttpServletRequest request){
    	haocaishiyongjilu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(haocaishiyongjilu);
        haocaishiyongjiluService.insert(haocaishiyongjilu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HaocaishiyongjiluEntity haocaishiyongjilu, HttpServletRequest request){
    	haocaishiyongjilu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(haocaishiyongjilu);
        haocaishiyongjiluService.insert(haocaishiyongjilu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HaocaishiyongjiluEntity haocaishiyongjilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(haocaishiyongjilu);
        haocaishiyongjiluService.updateById(haocaishiyongjilu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        haocaishiyongjiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}

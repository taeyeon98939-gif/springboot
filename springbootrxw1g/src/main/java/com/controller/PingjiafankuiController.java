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

import com.entity.PingjiafankuiEntity;
import com.entity.view.PingjiafankuiView;

import com.service.PingjiafankuiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 评价反馈
 * 后端接口
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@RestController
@RequestMapping("/pingjiafankui")
public class PingjiafankuiController {
    @Autowired
    private PingjiafankuiService pingjiafankuiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PingjiafankuiEntity pingjiafankui,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			pingjiafankui.setGonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("weixiugong")) {
			pingjiafankui.setWeixiuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<PingjiafankuiEntity> ew = new EntityWrapper<PingjiafankuiEntity>();

		PageUtils page = pingjiafankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingjiafankui), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PingjiafankuiEntity pingjiafankui, 
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			pingjiafankui.setGonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("weixiugong")) {
			pingjiafankui.setWeixiuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<PingjiafankuiEntity> ew = new EntityWrapper<PingjiafankuiEntity>();

		PageUtils page = pingjiafankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingjiafankui), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PingjiafankuiEntity pingjiafankui){
       	EntityWrapper<PingjiafankuiEntity> ew = new EntityWrapper<PingjiafankuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( pingjiafankui, "pingjiafankui")); 
        return R.ok().put("data", pingjiafankuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PingjiafankuiEntity pingjiafankui){
        EntityWrapper< PingjiafankuiEntity> ew = new EntityWrapper< PingjiafankuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( pingjiafankui, "pingjiafankui")); 
		PingjiafankuiView pingjiafankuiView =  pingjiafankuiService.selectView(ew);
		return R.ok("查询评价反馈成功").put("data", pingjiafankuiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PingjiafankuiEntity pingjiafankui = pingjiafankuiService.selectById(id);
        return R.ok().put("data", pingjiafankui);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PingjiafankuiEntity pingjiafankui = pingjiafankuiService.selectById(id);
        return R.ok().put("data", pingjiafankui);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PingjiafankuiEntity pingjiafankui, HttpServletRequest request){
    	pingjiafankui.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(pingjiafankui);
        pingjiafankuiService.insert(pingjiafankui);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody PingjiafankuiEntity pingjiafankui, HttpServletRequest request){
    	pingjiafankui.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(pingjiafankui);
    	pingjiafankui.setUserid((Long)request.getSession().getAttribute("userId"));
        pingjiafankuiService.insert(pingjiafankui);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody PingjiafankuiEntity pingjiafankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pingjiafankui);
        pingjiafankuiService.updateById(pingjiafankui);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        pingjiafankuiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}

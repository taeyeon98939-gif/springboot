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

import com.entity.YonghubaoxiuEntity;
import com.entity.view.YonghubaoxiuView;

import com.service.YonghubaoxiuService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 用户报修
 * 后端接口
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@RestController
@RequestMapping("/yonghubaoxiu")
public class YonghubaoxiuController {
    @Autowired
    private YonghubaoxiuService yonghubaoxiuService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YonghubaoxiuEntity yonghubaoxiu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			yonghubaoxiu.setGonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<YonghubaoxiuEntity> ew = new EntityWrapper<YonghubaoxiuEntity>();

		PageUtils page = yonghubaoxiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghubaoxiu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YonghubaoxiuEntity yonghubaoxiu, 
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			yonghubaoxiu.setGonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<YonghubaoxiuEntity> ew = new EntityWrapper<YonghubaoxiuEntity>();

		PageUtils page = yonghubaoxiuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghubaoxiu), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YonghubaoxiuEntity yonghubaoxiu){
       	EntityWrapper<YonghubaoxiuEntity> ew = new EntityWrapper<YonghubaoxiuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yonghubaoxiu, "yonghubaoxiu")); 
        return R.ok().put("data", yonghubaoxiuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YonghubaoxiuEntity yonghubaoxiu){
        EntityWrapper< YonghubaoxiuEntity> ew = new EntityWrapper< YonghubaoxiuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yonghubaoxiu, "yonghubaoxiu")); 
		YonghubaoxiuView yonghubaoxiuView =  yonghubaoxiuService.selectView(ew);
		return R.ok("查询用户报修成功").put("data", yonghubaoxiuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YonghubaoxiuEntity yonghubaoxiu = yonghubaoxiuService.selectById(id);
        return R.ok().put("data", yonghubaoxiu);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YonghubaoxiuEntity yonghubaoxiu = yonghubaoxiuService.selectById(id);
        return R.ok().put("data", yonghubaoxiu);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YonghubaoxiuEntity yonghubaoxiu, HttpServletRequest request){
    	yonghubaoxiu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yonghubaoxiu);
        yonghubaoxiuService.insert(yonghubaoxiu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YonghubaoxiuEntity yonghubaoxiu, HttpServletRequest request){
    	yonghubaoxiu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yonghubaoxiu);
    	yonghubaoxiu.setUserid((Long)request.getSession().getAttribute("userId"));
        yonghubaoxiuService.insert(yonghubaoxiu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YonghubaoxiuEntity yonghubaoxiu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yonghubaoxiu);
        yonghubaoxiuService.updateById(yonghubaoxiu);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YonghubaoxiuEntity> list = new ArrayList<YonghubaoxiuEntity>();
        for(Long id : ids) {
            YonghubaoxiuEntity yonghubaoxiu = yonghubaoxiuService.selectById(id);
            yonghubaoxiu.setSfsh(sfsh);
            yonghubaoxiu.setShhf(shhf);
            list.add(yonghubaoxiu);
        }
        yonghubaoxiuService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yonghubaoxiuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}

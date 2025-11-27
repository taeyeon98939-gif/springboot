package com.entity.model;

import com.entity.HaocaixinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 耗材信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public class HaocaixinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 耗材名称
	 */
	
	private String haocaimingcheng;
		
	/**
	 * 耗材类别
	 */
	
	private String haocaileibie;
		
	/**
	 * 封面
	 */
	
	private String fengmian;
		
	/**
	 * 耗材作用
	 */
	
	private String haocaizuoyong;
		
	/**
	 * 耗材详情
	 */
	
	private String haocaixiangqing;
				
	
	/**
	 * 设置：耗材名称
	 */
	 
	public void setHaocaimingcheng(String haocaimingcheng) {
		this.haocaimingcheng = haocaimingcheng;
	}
	
	/**
	 * 获取：耗材名称
	 */
	public String getHaocaimingcheng() {
		return haocaimingcheng;
	}
				
	
	/**
	 * 设置：耗材类别
	 */
	 
	public void setHaocaileibie(String haocaileibie) {
		this.haocaileibie = haocaileibie;
	}
	
	/**
	 * 获取：耗材类别
	 */
	public String getHaocaileibie() {
		return haocaileibie;
	}
				
	
	/**
	 * 设置：封面
	 */
	 
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
				
	
	/**
	 * 设置：耗材作用
	 */
	 
	public void setHaocaizuoyong(String haocaizuoyong) {
		this.haocaizuoyong = haocaizuoyong;
	}
	
	/**
	 * 获取：耗材作用
	 */
	public String getHaocaizuoyong() {
		return haocaizuoyong;
	}
				
	
	/**
	 * 设置：耗材详情
	 */
	 
	public void setHaocaixiangqing(String haocaixiangqing) {
		this.haocaixiangqing = haocaixiangqing;
	}
	
	/**
	 * 获取：耗材详情
	 */
	public String getHaocaixiangqing() {
		return haocaixiangqing;
	}
			
}

package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 耗材信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@TableName("haocaixinxi")
public class HaocaixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public HaocaixinxiEntity() {
		
	}
	
	public HaocaixinxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 耗材编号
	 */
					
	private String haocaibianhao;
	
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：耗材编号
	 */
	public void setHaocaibianhao(String haocaibianhao) {
		this.haocaibianhao = haocaibianhao;
	}
	/**
	 * 获取：耗材编号
	 */
	public String getHaocaibianhao() {
		return haocaibianhao;
	}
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

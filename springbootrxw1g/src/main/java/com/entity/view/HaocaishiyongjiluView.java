package com.entity.view;

import com.entity.HaocaishiyongjiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
 

/**
 * 耗材使用记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
@TableName("haocaishiyongjilu")
public class HaocaishiyongjiluView  extends HaocaishiyongjiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public HaocaishiyongjiluView(){
	}
 
 	public HaocaishiyongjiluView(HaocaishiyongjiluEntity haocaishiyongjiluEntity){
 	try {
			BeanUtils.copyProperties(this, haocaishiyongjiluEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}

}

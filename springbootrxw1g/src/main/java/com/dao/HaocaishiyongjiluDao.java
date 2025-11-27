package com.dao;

import com.entity.HaocaishiyongjiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HaocaishiyongjiluVO;
import com.entity.view.HaocaishiyongjiluView;


/**
 * 耗材使用记录
 * 
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface HaocaishiyongjiluDao extends BaseMapper<HaocaishiyongjiluEntity> {
	
	List<HaocaishiyongjiluVO> selectListVO(@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);
	
	HaocaishiyongjiluVO selectVO(@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);
	
	List<HaocaishiyongjiluView> selectListView(@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);

	List<HaocaishiyongjiluView> selectListView(Pagination page,@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);
	
	HaocaishiyongjiluView selectView(@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);
	

}

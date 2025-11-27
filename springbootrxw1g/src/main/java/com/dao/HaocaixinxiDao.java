package com.dao;

import com.entity.HaocaixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.HaocaixinxiVO;
import com.entity.view.HaocaixinxiView;


/**
 * 耗材信息
 * 
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface HaocaixinxiDao extends BaseMapper<HaocaixinxiEntity> {
	
	List<HaocaixinxiVO> selectListVO(@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);
	
	HaocaixinxiVO selectVO(@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);
	
	List<HaocaixinxiView> selectListView(@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);

	List<HaocaixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);
	
	HaocaixinxiView selectView(@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);
	

}

package com.dao;

import com.entity.WeixiugongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.WeixiugongVO;
import com.entity.view.WeixiugongView;


/**
 * 维修工
 * 
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface WeixiugongDao extends BaseMapper<WeixiugongEntity> {
	
	List<WeixiugongVO> selectListVO(@Param("ew") Wrapper<WeixiugongEntity> wrapper);
	
	WeixiugongVO selectVO(@Param("ew") Wrapper<WeixiugongEntity> wrapper);
	
	List<WeixiugongView> selectListView(@Param("ew") Wrapper<WeixiugongEntity> wrapper);

	List<WeixiugongView> selectListView(Pagination page,@Param("ew") Wrapper<WeixiugongEntity> wrapper);
	
	WeixiugongView selectView(@Param("ew") Wrapper<WeixiugongEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WeixiugongEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WeixiugongEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<WeixiugongEntity> wrapper);



}

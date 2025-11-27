package com.dao;

import com.entity.YonghubaoxiuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YonghubaoxiuVO;
import com.entity.view.YonghubaoxiuView;


/**
 * 用户报修
 * 
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface YonghubaoxiuDao extends BaseMapper<YonghubaoxiuEntity> {
	
	List<YonghubaoxiuVO> selectListVO(@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);
	
	YonghubaoxiuVO selectVO(@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);
	
	List<YonghubaoxiuView> selectListView(@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);

	List<YonghubaoxiuView> selectListView(Pagination page,@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);
	
	YonghubaoxiuView selectView(@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);
	

}

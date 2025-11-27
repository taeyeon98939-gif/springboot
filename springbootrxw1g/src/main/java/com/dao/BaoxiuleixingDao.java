package com.dao;

import com.entity.BaoxiuleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BaoxiuleixingVO;
import com.entity.view.BaoxiuleixingView;


/**
 * 报修类型
 * 
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface BaoxiuleixingDao extends BaseMapper<BaoxiuleixingEntity> {
	
	List<BaoxiuleixingVO> selectListVO(@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);
	
	BaoxiuleixingVO selectVO(@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);
	
	List<BaoxiuleixingView> selectListView(@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);

	List<BaoxiuleixingView> selectListView(Pagination page,@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);
	
	BaoxiuleixingView selectView(@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);
	

}

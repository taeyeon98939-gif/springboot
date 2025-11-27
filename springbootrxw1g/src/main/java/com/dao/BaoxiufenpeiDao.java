package com.dao;

import com.entity.BaoxiufenpeiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BaoxiufenpeiVO;
import com.entity.view.BaoxiufenpeiView;


/**
 * 报修分配
 * 
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface BaoxiufenpeiDao extends BaseMapper<BaoxiufenpeiEntity> {
	
	List<BaoxiufenpeiVO> selectListVO(@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);
	
	BaoxiufenpeiVO selectVO(@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);
	
	List<BaoxiufenpeiView> selectListView(@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);

	List<BaoxiufenpeiView> selectListView(Pagination page,@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);
	
	BaoxiufenpeiView selectView(@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);
	

}

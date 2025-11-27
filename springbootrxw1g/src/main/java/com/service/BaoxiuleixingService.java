package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.BaoxiuleixingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.BaoxiuleixingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.BaoxiuleixingView;


/**
 * 报修类型
 *
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface BaoxiuleixingService extends IService<BaoxiuleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BaoxiuleixingVO> selectListVO(Wrapper<BaoxiuleixingEntity> wrapper);
   	
   	BaoxiuleixingVO selectVO(@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);
   	
   	List<BaoxiuleixingView> selectListView(Wrapper<BaoxiuleixingEntity> wrapper);
   	
   	BaoxiuleixingView selectView(@Param("ew") Wrapper<BaoxiuleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<BaoxiuleixingEntity> wrapper);
   	

}


package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.BaoxiufenpeiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.BaoxiufenpeiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.BaoxiufenpeiView;


/**
 * 报修分配
 *
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface BaoxiufenpeiService extends IService<BaoxiufenpeiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BaoxiufenpeiVO> selectListVO(Wrapper<BaoxiufenpeiEntity> wrapper);
   	
   	BaoxiufenpeiVO selectVO(@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);
   	
   	List<BaoxiufenpeiView> selectListView(Wrapper<BaoxiufenpeiEntity> wrapper);
   	
   	BaoxiufenpeiView selectView(@Param("ew") Wrapper<BaoxiufenpeiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<BaoxiufenpeiEntity> wrapper);
   	

}


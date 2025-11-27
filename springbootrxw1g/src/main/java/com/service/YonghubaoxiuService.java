package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YonghubaoxiuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YonghubaoxiuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YonghubaoxiuView;


/**
 * 用户报修
 *
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface YonghubaoxiuService extends IService<YonghubaoxiuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YonghubaoxiuVO> selectListVO(Wrapper<YonghubaoxiuEntity> wrapper);
   	
   	YonghubaoxiuVO selectVO(@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);
   	
   	List<YonghubaoxiuView> selectListView(Wrapper<YonghubaoxiuEntity> wrapper);
   	
   	YonghubaoxiuView selectView(@Param("ew") Wrapper<YonghubaoxiuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YonghubaoxiuEntity> wrapper);
   	

}


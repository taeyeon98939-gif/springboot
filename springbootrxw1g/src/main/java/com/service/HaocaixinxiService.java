package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HaocaixinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HaocaixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HaocaixinxiView;


/**
 * 耗材信息
 *
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface HaocaixinxiService extends IService<HaocaixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HaocaixinxiVO> selectListVO(Wrapper<HaocaixinxiEntity> wrapper);
   	
   	HaocaixinxiVO selectVO(@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);
   	
   	List<HaocaixinxiView> selectListView(Wrapper<HaocaixinxiEntity> wrapper);
   	
   	HaocaixinxiView selectView(@Param("ew") Wrapper<HaocaixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HaocaixinxiEntity> wrapper);
   	

}


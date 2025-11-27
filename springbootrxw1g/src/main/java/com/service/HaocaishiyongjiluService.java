package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.HaocaishiyongjiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.HaocaishiyongjiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.HaocaishiyongjiluView;


/**
 * 耗材使用记录
 *
 * @author 
 * @email 
 * @date 2023-10-08 11:22:09
 */
public interface HaocaishiyongjiluService extends IService<HaocaishiyongjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HaocaishiyongjiluVO> selectListVO(Wrapper<HaocaishiyongjiluEntity> wrapper);
   	
   	HaocaishiyongjiluVO selectVO(@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);
   	
   	List<HaocaishiyongjiluView> selectListView(Wrapper<HaocaishiyongjiluEntity> wrapper);
   	
   	HaocaishiyongjiluView selectView(@Param("ew") Wrapper<HaocaishiyongjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<HaocaishiyongjiluEntity> wrapper);
   	

}


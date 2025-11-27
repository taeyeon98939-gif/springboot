package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.HaocaishiyongjiluDao;
import com.entity.HaocaishiyongjiluEntity;
import com.service.HaocaishiyongjiluService;
import com.entity.vo.HaocaishiyongjiluVO;
import com.entity.view.HaocaishiyongjiluView;

@Service("haocaishiyongjiluService")
public class HaocaishiyongjiluServiceImpl extends ServiceImpl<HaocaishiyongjiluDao, HaocaishiyongjiluEntity> implements HaocaishiyongjiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HaocaishiyongjiluEntity> page = this.selectPage(
                new Query<HaocaishiyongjiluEntity>(params).getPage(),
                new EntityWrapper<HaocaishiyongjiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HaocaishiyongjiluEntity> wrapper) {
		  Page<HaocaishiyongjiluView> page =new Query<HaocaishiyongjiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<HaocaishiyongjiluVO> selectListVO(Wrapper<HaocaishiyongjiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HaocaishiyongjiluVO selectVO(Wrapper<HaocaishiyongjiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HaocaishiyongjiluView> selectListView(Wrapper<HaocaishiyongjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HaocaishiyongjiluView selectView(Wrapper<HaocaishiyongjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

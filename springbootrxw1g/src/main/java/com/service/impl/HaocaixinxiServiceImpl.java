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


import com.dao.HaocaixinxiDao;
import com.entity.HaocaixinxiEntity;
import com.service.HaocaixinxiService;
import com.entity.vo.HaocaixinxiVO;
import com.entity.view.HaocaixinxiView;

@Service("haocaixinxiService")
public class HaocaixinxiServiceImpl extends ServiceImpl<HaocaixinxiDao, HaocaixinxiEntity> implements HaocaixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HaocaixinxiEntity> page = this.selectPage(
                new Query<HaocaixinxiEntity>(params).getPage(),
                new EntityWrapper<HaocaixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<HaocaixinxiEntity> wrapper) {
		  Page<HaocaixinxiView> page =new Query<HaocaixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<HaocaixinxiVO> selectListVO(Wrapper<HaocaixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HaocaixinxiVO selectVO(Wrapper<HaocaixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HaocaixinxiView> selectListView(Wrapper<HaocaixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HaocaixinxiView selectView(Wrapper<HaocaixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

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


import com.dao.BaoxiuleixingDao;
import com.entity.BaoxiuleixingEntity;
import com.service.BaoxiuleixingService;
import com.entity.vo.BaoxiuleixingVO;
import com.entity.view.BaoxiuleixingView;

@Service("baoxiuleixingService")
public class BaoxiuleixingServiceImpl extends ServiceImpl<BaoxiuleixingDao, BaoxiuleixingEntity> implements BaoxiuleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BaoxiuleixingEntity> page = this.selectPage(
                new Query<BaoxiuleixingEntity>(params).getPage(),
                new EntityWrapper<BaoxiuleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<BaoxiuleixingEntity> wrapper) {
		  Page<BaoxiuleixingView> page =new Query<BaoxiuleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<BaoxiuleixingVO> selectListVO(Wrapper<BaoxiuleixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public BaoxiuleixingVO selectVO(Wrapper<BaoxiuleixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<BaoxiuleixingView> selectListView(Wrapper<BaoxiuleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BaoxiuleixingView selectView(Wrapper<BaoxiuleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

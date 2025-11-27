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


import com.dao.BaoxiufenpeiDao;
import com.entity.BaoxiufenpeiEntity;
import com.service.BaoxiufenpeiService;
import com.entity.vo.BaoxiufenpeiVO;
import com.entity.view.BaoxiufenpeiView;

@Service("baoxiufenpeiService")
public class BaoxiufenpeiServiceImpl extends ServiceImpl<BaoxiufenpeiDao, BaoxiufenpeiEntity> implements BaoxiufenpeiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BaoxiufenpeiEntity> page = this.selectPage(
                new Query<BaoxiufenpeiEntity>(params).getPage(),
                new EntityWrapper<BaoxiufenpeiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<BaoxiufenpeiEntity> wrapper) {
		  Page<BaoxiufenpeiView> page =new Query<BaoxiufenpeiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<BaoxiufenpeiVO> selectListVO(Wrapper<BaoxiufenpeiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public BaoxiufenpeiVO selectVO(Wrapper<BaoxiufenpeiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<BaoxiufenpeiView> selectListView(Wrapper<BaoxiufenpeiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BaoxiufenpeiView selectView(Wrapper<BaoxiufenpeiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

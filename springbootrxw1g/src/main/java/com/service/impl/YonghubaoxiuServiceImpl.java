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


import com.dao.YonghubaoxiuDao;
import com.entity.YonghubaoxiuEntity;
import com.service.YonghubaoxiuService;
import com.entity.vo.YonghubaoxiuVO;
import com.entity.view.YonghubaoxiuView;

@Service("yonghubaoxiuService")
public class YonghubaoxiuServiceImpl extends ServiceImpl<YonghubaoxiuDao, YonghubaoxiuEntity> implements YonghubaoxiuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YonghubaoxiuEntity> page = this.selectPage(
                new Query<YonghubaoxiuEntity>(params).getPage(),
                new EntityWrapper<YonghubaoxiuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YonghubaoxiuEntity> wrapper) {
		  Page<YonghubaoxiuView> page =new Query<YonghubaoxiuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<YonghubaoxiuVO> selectListVO(Wrapper<YonghubaoxiuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YonghubaoxiuVO selectVO(Wrapper<YonghubaoxiuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YonghubaoxiuView> selectListView(Wrapper<YonghubaoxiuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YonghubaoxiuView selectView(Wrapper<YonghubaoxiuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

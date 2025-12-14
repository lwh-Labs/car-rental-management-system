package com.lwh.springboot.service.impl;
import com.lwh.springboot.mapper.InsureTypeMapper;
import com.lwh.springboot.pojo.entity.InsureType;
import com.lwh.springboot.pojo.vo.InsureTypeCountVO;
import com.lwh.springboot.util.PageInfo;
import com.lwh.springboot.service.IInsureTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsureTypeServiceImpl implements IInsureTypeService {

    @Autowired
    private InsureTypeMapper insureTypeMapper;

    //业务
    @Override
    public List<InsureType> selectAll() {
        List<InsureType> list = insureTypeMapper.selectAll();
        return list;
    }

    @Override
    public void deleteById(Integer id) {
        insureTypeMapper.deleteById(id);
    }

    @Override
    public void add(InsureType insureTypeType) {
        insureTypeMapper.add(insureTypeType);
    }

    @Override
    public InsureType selectById(Integer id) {
        return insureTypeMapper.selectById(id);
    }

    @Override
    public void update(InsureType insureTypeType) {
        insureTypeMapper.update(insureTypeType);
    }

    // totalCount:101
    // pageSize:10
    @Override
    public PageInfo selectByPage(Integer pageNo, Integer pageSize) {
        // limit
        int offset = (pageNo - 1) * pageSize;
        //查找当前也数据
        List<InsureType> list = insureTypeMapper.selectByPage(offset, pageSize);
        //查找总的数量，目的是为了算总的页数totalPage
        int totalCount = insureTypeMapper.selectTotalCount();
        int totalPage = (int)Math.ceil((double) totalCount / pageSize);

        return new PageInfo<InsureType>(list, totalPage, pageNo, pageSize);
    }

    @Override
    public void deleteAll(Integer[] ids) {
        insureTypeMapper.deleteAll(ids);
    }

    @Override
    public List<InsureTypeCountVO> selectInsureTypeCount() {
        return insureTypeMapper.selectInsureTypeCount();
    }
}

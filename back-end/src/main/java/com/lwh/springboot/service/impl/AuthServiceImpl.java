package com.lwh.springboot.service.impl;
import com.lwh.springboot.mapper.AuthMapper;
import com.lwh.springboot.pojo.entity.Auth;
import com.lwh.springboot.service.IAuthService;
import com.lwh.springboot.util.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AuthServiceImpl implements IAuthService {
    @Autowired
    private AuthMapper authMapper;
    //业务
    @Override
    public List<Auth> selectAll() {
        List<Auth> list = authMapper.selectAll();
        return list;
    }
    @Override
    public void deleteById(Integer id) {
        authMapper.deleteById(id);
    }
    @Override
    public void add(Auth authType) {
        authMapper.add(authType);
    }
    @Override
    public Auth selectById(Integer id) {
        return authMapper.selectById(id);
    }
    @Override
    public void update(Auth authType) {
        authMapper.update(authType);
    }
    @Override
    public PageInfo selectByPage(Integer pageNo, Integer pageSize) {
        int offset = (pageNo - 1) * pageSize;
        List<Auth> list = authMapper.selectByPage(offset, pageSize);
        int totalCount = authMapper.selectTotalCount();
        int totalPage = (int)Math.ceil((double) totalCount / pageSize);

        return new PageInfo<Auth>(list, totalPage, pageNo, pageSize);
    }
    @Override
    public void deleteAll(Integer[] ids) {
        authMapper.deleteAll(ids);
    }
    @Override
    public List<Auth> selectByRoleId(Integer id) {
        return authMapper.selectByRoleId(id);
    }

}

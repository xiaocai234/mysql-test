package com.learning.mysqltest.service;

import com.learning.mysqltest.domain.entity.DouyinContent;
import com.learning.mysqltest.domain.entity.DouyinUser;
import com.learning.mysqltest.mapper.DouyinContentMapper;
import com.learning.mysqltest.mapper.DouyinUserMapper;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class DouyinService {

    @Resource
    private DouyinUserMapper douyinUserMapper;
    @Resource
    private DouyinContentMapper douyinContentMapper;


    @Transactional
    public Long addUser(DouyinUser user) {
        douyinUserMapper.insert(user);
        return user.getId();
    }


    @Transactional
    public Long addContent(DouyinContent content) {
        douyinContentMapper.insert(content);
        return content.getId();
    }


    public List<DouyinContent> getTopLikeContentByUser() {
        return douyinContentMapper.selectTopLikeContentByUser();
    }
}
package com.learning.mysqltest;

import com.learning.mysqltest.domain.entity.DouyinContent;
import com.learning.mysqltest.domain.entity.DouyinUser;
import com.learning.mysqltest.service.DouyinService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class DouyinServiceTest {

    @Resource
    private DouyinService douyinService;

    @BeforeEach
    public void initData() {

        DouyinUser user1 = new DouyinUser();
        user1.setName("用户A");
        Long userId1 = douyinService.addUser(user1);

        DouyinUser user2 = new DouyinUser();
        user2.setName("用户B");
        Long userId2 = douyinService.addUser(user2);

        DouyinContent content1 = new DouyinContent();
        content1.setUserId(userId1);
        content1.setContentTitle("A的内容1");
        content1.setLikeCount(100);
        douyinService.addContent(content1);

        DouyinContent content2 = new DouyinContent();
        content2.setUserId(userId1);
        content2.setContentTitle("A的内容2");
        content2.setLikeCount(50);
        douyinService.addContent(content2);

        DouyinContent content3 = new DouyinContent();
        content3.setUserId(userId2);
        content3.setContentTitle("B的内容1");
        content3.setLikeCount(200);
        douyinService.addContent(content3);

        DouyinContent content4 = new DouyinContent();
        content4.setUserId(userId2);
        content4.setContentTitle("B的内容2");
        content4.setLikeCount(150);
        douyinService.addContent(content4);
    }


    @Test
    public void testGetTopLikeContentByUser() {

        List<DouyinContent> result = douyinService.getTopLikeContentByUser();

        assertEquals(2, result.size());
        for (DouyinContent content : result) {
            if (content.getUserId() == 1) {
                assertEquals(100, content.getLikeCount());
                assertEquals("A的内容1", content.getContentTitle());
            } else if (content.getUserId() == 2) {
                assertEquals(200, content.getLikeCount());
                assertEquals("B的内容1", content.getContentTitle());
            }
        }
    }
}
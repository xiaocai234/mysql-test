package com.learning.mysqltest.controller;


import com.learning.mysqltest.domain.entity.DouyinContent;
import com.learning.mysqltest.domain.entity.DouyinUser;
import com.learning.mysqltest.service.DouyinService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/douyin")
public class DouyinController {

    @Resource
    private DouyinService douyinService;


    @PostMapping("/user")
    public ResponseEntity<Long> addUser(@RequestBody DouyinUser user) {
        return ResponseEntity.ok(douyinService.addUser(user));
    }

    @PostMapping("/content")
    public ResponseEntity<Long> addContent(@RequestBody DouyinContent content) {
        return ResponseEntity.ok(douyinService.addContent(content));
    }

    @GetMapping("/content/top-like")
    public ResponseEntity<List<DouyinContent>> getTopLikeContent() {
        return ResponseEntity.ok(douyinService.getTopLikeContentByUser());
    }
}
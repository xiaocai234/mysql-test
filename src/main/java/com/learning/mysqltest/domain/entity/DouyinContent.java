package com.learning.mysqltest.domain.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Table("douyin_content")
public class DouyinContent {

    @Id(keyType = KeyType.Auto)
    private Long id;
    @Column("user_id")
    private Long userId;
    @Column("content_title")
    private String contentTitle;
    @Column("content_desc")
    private String contentDesc;
    @Column("like_count")
    private Integer likeCount = 0;
    @Column("is_deleted")
    private Integer isDeleted = 0;
    @Column("create_time")
    private LocalDateTime createTime;
    @Column("update_time")
    private LocalDateTime updateTime;
}
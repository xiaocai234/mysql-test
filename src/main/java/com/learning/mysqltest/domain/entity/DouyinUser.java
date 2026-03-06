package com.learning.mysqltest.domain.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Table("douyin_user")
public class DouyinUser {

    @Id(keyType = KeyType.Auto)
    private Long id;
    private String name;
    @Column("is_deleted")
    private Integer isDeleted = 0;
    @Column("register_time")
    private LocalDateTime registerTime;
    @Column("create_time")
    private LocalDateTime createTime;
    @Column("update_time")
    private LocalDateTime updateTime;  // 更新时间
}
package com.learning.mysqltest.domain.entity;


import lombok.Data;
import java.time.LocalDateTime;

@Data
@Table("douyin_user")
public class DouyinUser {
    @Id(generatedValue = true)
    private Long id; // 用户ID
    private String name; // 用户名
    @Column("is_deleted")
    private Integer isDeleted; // 逻辑删除 0-未删 1-已删
    @Column("register_time")
    private LocalDateTime registerTime; // 注册时间
    @Column("create_time")
    private LocalDateTime createTime; // 创建时间
    @Column("update_time")
    private LocalDateTime updateTime; // 更新时间
}
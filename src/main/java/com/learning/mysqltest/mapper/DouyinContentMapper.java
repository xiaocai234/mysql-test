package com.learning.mysqltest.mapper;

import com.learning.mysqltest.domain.entity.DouyinContent;
import com.mybatisflex.core.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DouyinContentMapper extends BaseMapper<DouyinContent> {

    @Select("""
    SELECT 
        t.id, 
        t.user_id AS userId,  
        t.content_title AS contentTitle,
        t.content_desc AS contentDesc,
        t.like_count AS likeCount,
        t.create_time AS createTime
    FROM (
        SELECT c.*,
            ROW_NUMBER() OVER (PARTITION BY c.user_id ORDER BY c.like_count DESC, c.create_time DESC) AS rn
        FROM douyin_content c
        WHERE c.is_deleted = 0
    ) t  
    WHERE t.rn = 1
""")
    List<DouyinContent> selectTopLikeContentByUser();

}
package com.learning.mysqltest.domain.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class DouyinContentTableDef extends TableDef {

    public static final DouyinContentTableDef DOUYIN_CONTENT = new DouyinContentTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn USER_ID = new QueryColumn(this, "user_id");

    public final QueryColumn IS_DELETED = new QueryColumn(this, "is_deleted");

    public final QueryColumn LIKE_COUNT = new QueryColumn(this, "like_count");

    public final QueryColumn CREATE_TIME = new QueryColumn(this, "create_time");

    public final QueryColumn UPDATE_TIME = new QueryColumn(this, "update_time");

    public final QueryColumn CONTENT_DESC = new QueryColumn(this, "content_desc");

    public final QueryColumn CONTENT_TITLE = new QueryColumn(this, "content_title");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, USER_ID, IS_DELETED, LIKE_COUNT, CREATE_TIME, UPDATE_TIME, CONTENT_DESC, CONTENT_TITLE};

    public DouyinContentTableDef() {
        super("", "douyin_content");
    }

    private DouyinContentTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public DouyinContentTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new DouyinContentTableDef("", "douyin_content", alias));
    }

}

package com.learning.mysqltest.domain.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class DouyinUserTableDef extends TableDef {

    public static final DouyinUserTableDef DOUYIN_USER = new DouyinUserTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn IS_DELETED = new QueryColumn(this, "is_deleted");

    public final QueryColumn CREATE_TIME = new QueryColumn(this, "create_time");

    public final QueryColumn UPDATE_TIME = new QueryColumn(this, "update_time");

    public final QueryColumn REGISTER_TIME = new QueryColumn(this, "register_time");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, NAME, IS_DELETED, CREATE_TIME, UPDATE_TIME, REGISTER_TIME};

    public DouyinUserTableDef() {
        super("", "douyin_user");
    }

    private DouyinUserTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public DouyinUserTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new DouyinUserTableDef("", "douyin_user", alias));
    }

}

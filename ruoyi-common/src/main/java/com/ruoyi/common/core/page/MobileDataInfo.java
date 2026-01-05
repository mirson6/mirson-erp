package com.ruoyi.common.core.page;

import com.github.pagehelper.Page;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 表格分页数据对象
 * 
 * @author ruoyi
 */
@Data
public class MobileDataInfo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 总记录数 */
    private long total;

    /** 列表数据 */
    private List<?> list;

    /** 行数 */
    private int rows;

    /** 页数 */
    private int page;

    /** 总页数 */
    private int pages;

    public MobileDataInfo() {

    }
    public MobileDataInfo(Page page) {
        this.list = page.getResult();
        this.total = page.getTotal();
        this.rows = page.getPageSize();
        this.page = page.getPageNum();
        this.pages = page.getPages();
    }

}

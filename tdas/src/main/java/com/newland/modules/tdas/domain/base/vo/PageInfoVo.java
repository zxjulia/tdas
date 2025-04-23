package com.newland.modules.tdas.domain.base.vo;

import java.util.List;

public class PageInfoVo<T> {
    /**
     * Page size
     */
    private Integer pageSize;
    /**
     * Page number
     */
    private Integer pageNo;
    /**
     * Total number
     */
    private Long rows;
    /**
     * Data
     */
    private List<T> data;
    /**
     * Is last page
     */
    private Boolean lastPage;

    public PageInfoVo() {
    }

    public PageInfoVo(int pageNo, int pageSize, long rows, List<T> data) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
        this.rows = rows;
        this.data = data;
        this.lastPage = rows == 0L || rows / (long)pageSize <= (long)pageNo;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNo() {
        return this.pageNo;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public Long getRows() {
        return this.rows;
    }

    public void setRows(Long rows) {
        this.rows = rows;
    }

    public List<T> getData() {
        return this.data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }


    public Boolean getLastPage() {
        return this.lastPage;
    }

    public void setLastPage(Boolean lastPage) {
        this.lastPage = lastPage;
    }
}

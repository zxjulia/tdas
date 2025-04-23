package com.newland.modules.tdas.domain.base.dto;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * @Author: Zengyw
 * @Date: 2021/9/29
 * @Description:
 */
@Data
@Accessors(chain = true)
public class PageDto {

    /**
     * page number
     */
    private Integer pageNo = 1;

    /**
     * Number of rows per page
     */
    private Integer pageSize = 10;
}

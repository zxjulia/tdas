package com.newland.modules.tdasapi.entity;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/12/1 16:04
 * @description：chart data
 * @modified By：
 * @version: $
 */
@Data
public class ChartDataVo {

		private List<String> xAxisData;



		private List<Long> yAxisData;

}

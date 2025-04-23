package com.newland.modules.tdas.api;

import com.newland.modules.tdas.domain.chart.service.ChartModeService;
import com.newland.modules.tdas.domain.chart.service.ChartUserService;
import com.newland.modules.tdas.domain.chart.service.DatasourceModeService;
import com.newland.modules.tdas.domain.chart.vo.DatasourceDataVo;
import com.newland.modules.tdas.domain.chart.vo.DatasourceVo;
import com.newland.modules.tdasapi.dto.ChartModeDto;
import com.newland.modules.tdasapi.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * device analysis
 *
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:06
 * @description：
 * @modified By：
 * @version: $
 * @ignore
 */
@RestController
@RequestMapping("/api/chart")
public class ChartApiController {

    @Autowired
    private DatasourceModeService datasourceModeService;

    @Autowired
    private ChartModeService chartModeService;

    @Autowired
    private ChartUserService chartUserService;


    /**
     * 查询所有数据模型
     *
     * @return
     */
    @GetMapping(value = "/oid/{oid}/chart/datasource")
    public List<DatasourceVo> findDatasource(
            @PathVariable(name = "oid") String oid) {
        List<DatasourceVo> list = datasourceModeService.findDatasourceList();
        return list;
    }


    /**
     * 查询所有模型对应的x轴数据
     *
     * @return
     */
    @GetMapping(value = "/oid/{oid}/query/datasource/mode")
    public List<DatasourceDataVo> findDatasourceMode(
            @PathVariable(name = "oid") String oid,
            @RequestParam(value = "datasource", required = false) String datasource,
            @RequestParam(value = "dataType", required = false) Integer dataType) {
        List<DatasourceDataVo> list = datasourceModeService.findDatasourceModeList(datasource, dataType);
        return list;
    }
//		/**
//		 * 查询图形数据
//		 * 根据运营商汇总支付数据
//		 * @param oid OID of an operator
//		 * @return
//		 */
//		@GetMapping(value = "/oid/{oid}/chart/data")
//		public Object findChartData(
//						@PathVariable(name = "oid") String oid,
//						@RequestParam(value = "operatorId",required = true) Long operatorId,
//						@RequestParam(value = "orgId",required = true) Long orgId,
//						@RequestParam(value = "tableName",required = false) String tableName,
//						@RequestParam(value = "x",required = false) String x,
//					 	@RequestParam(value = "y",required = true)List<String> y){
//				return datasourceModeService.findByTableName(operatorId,oid,orgId,tableName,x, , y, null);
//		}

    /**
     * 获取饼图数据
     *
     * @param oid
     * @param operatorId
     * @param orgId
     * @param chartModeDto
     * @return
     */
    @GetMapping(value = "/oid/{oid}/chart/dynamic/pie/data")
    public List<PieDataVo> findChartPieDynamicData(@PathVariable(name = "oid") String oid,
                                                   @RequestParam("operatorId") Long operatorId,
                                                   @RequestParam("orgId") Long orgId,
                                                   @RequestBody ChartModeDto chartModeDto) {
        return chartModeService.generatePieChartData(operatorId, oid, orgId, chartModeDto);
    }

    /**
     * 获取柱状图和线图数据
     *
     * @param oid
     * @param operatorId
     * @param orgId
     * @param chartModeDto
     * @return
     */
    @GetMapping(value = "/oid/{oid}/chart/dynamic/data")
    public TypicalDataVo findChartDynamicData(@PathVariable(name = "oid") String oid,
                                              @RequestParam("operatorId") Long operatorId,
                                              @RequestParam("orgId") Long orgId,
                                              @RequestBody ChartModeDto chartModeDto) {
        return chartModeService.generateChartData(operatorId, oid, orgId, chartModeDto);
    }

    /**
     * 获取表格数据
     *
     * @param oid
     * @param operatorId
     * @param orgId
     * @param chartModeDto
     * @return
     */
    @GetMapping(value = "/oid/{oid}/table/dynamic/data")
    public TableVo findTableDynamicData(@PathVariable(name = "oid") String oid,
                                        @RequestParam("operatorId") Long operatorId,
                                        @RequestParam("orgId") Long orgId,
                                        @RequestBody ChartModeDto chartModeDto) {
        return chartModeService.generateTableData(operatorId, oid, orgId, chartModeDto);
    }

    /**
     * 新增图形模型
     *
     * @param oid
     * @param chartModeDto
     */
    @PostMapping(value = "oid/{oid}/chart/mode")
    public void addChartMode(@PathVariable(name = "oid") String oid,
                             @RequestBody ChartModeDto chartModeDto) {
        chartModeService.saveChartMode(chartModeDto);
    }

    /**
     * 根据菜单查询图形模型
     *
     * @param oid
     * @param menuCode
     * @return
     */
    @GetMapping(value = "/oid/{oid}/chart/mode")
    public List<ChartModeVo> findChartModeByMenuCode(@PathVariable(name = "oid") String oid,
                                                     @RequestParam("operatorId") Long operatorId,
                                                     @RequestParam(name = "menuCode",required = false) String menuCode) {
        return chartModeService.findChartModeByMenu(operatorId, menuCode);
    }


    /**
     * 查询用户看板图形模型列表
     *
     * @param oid
     * @param operatorId 运营商id
     * @param userId     用户id
     * @return
     */
    @GetMapping(value = "/oid/{oid}/chart/dashboard")
    public List<ChartModeVo> findDashBoardChart(@PathVariable(name = "oid") String oid,
                                                @RequestParam("operatorId") Long operatorId,
                                                @RequestParam("userId") Long userId) {
        return chartModeService.findDashBoardChart(operatorId, userId);
    }


    /**
     * 保存用户看板图形模型列表
     *
     * @param oid
     * @param operatorId 运营商id
     * @param userId     用户id
     * @return
     */
    @PostMapping(value = "/oid/{oid}/update/dashboard/chart")
    public void updateDashBoardChart(@PathVariable(name = "oid") String oid,
                                     @RequestParam("operatorId") Long operatorId,
                                     @RequestParam("userId") Long userId,
                                     @RequestBody List<ChartUserDto> chartUserList) {
        chartUserService.saveChartUser(operatorId, userId, chartUserList);
    }

    /**
     * 保存图形模型列表
     *
     * @param oid
     * @param operatorId    运营商id
     * @param chartModeList 图形列表
     * @return
     */
    @PostMapping(value = "/oid/{oid}/update/chart")
    public void updateChart(@PathVariable(name = "oid") String oid,
                            @RequestParam("operatorId") Long operatorId,
                            @RequestBody List<ChartModeDto> chartModeList) {
        chartModeService.saveChartMode(operatorId, oid, chartModeList);
    }

    /**
     * 删除图形模型
     *
     * @param oid
     * @param chartModeIdList 图形模型id
     * @return
     */
    @PostMapping(value = "/oid/{oid}/delete/chart")
    public void deleteChartMode(@PathVariable(name = "oid") String oid,
                                @RequestParam("chartModeIdList") List<Long> chartModeIdList) {
        chartModeService.deleteChartMode(chartModeIdList);
    }


}

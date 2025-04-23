package com.newland.modules.tdasapi.api;


import com.newland.modules.tdasapi.dto.ChartModeDto;
import com.newland.modules.tdasapi.entity.*;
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
 */

public interface ChartApi {

    String prefix = "/api/chart";


    /**
     * 查询所有数据模型
     *
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/chart/datasource")
    public List<DatasourceVo> findDatasource(
            @PathVariable(name = "oid") String oid);


    /**
     * 查询所有模型对应的x轴数据
     *
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/query/datasource/mode")
    public List<DatasourceDataVo> findDatasourceMode(
            @PathVariable(name = "oid") String oid,
            @RequestParam(name = "datasource", required = false) String datasource,
            @RequestParam(name = "dataType", required = false) Integer dataType);

    /**
     * 查询图形数据
     * 根据运营商汇总支付数据
     *
     * @param oid OID of an operator
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/chart/data")
    public ChartVo findChartData(
            @PathVariable(name = "oid") String oid,
            @RequestParam(name = "tableName", required = false) String tableName,
            @RequestParam(name = "x", required = false) String x,
            @RequestParam(name = "y", required = true) String y);

    /**
     * 查询动态图形数据
     *
     * @param oid
     * @param chartModeDto
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/chart/dynamic/data")
    public TypicalDataVo findChartDynamicData(@PathVariable(name = "oid") String oid,
                                              @RequestParam("operatorId") Long operatorId,
                                              @RequestParam("orgId") Long orgId,
                                              @RequestBody ChartModeDto chartModeDto);

    /**
     * 查询动态饼图图形数据
     *
     * @param oid
     * @param chartModeDto
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/chart/dynamic/pie/data")
    public List<PieDataVo> findChartPieDynamicData(@PathVariable(name = "oid") String oid,
                                                   @RequestParam("operatorId") Long operatorId,
                                                   @RequestParam("orgId") Long orgId,
                                                   @RequestBody ChartModeDto chartModeDto);

    /**
     * 查询动态表格数据
     * @param oid
     * @param operatorId
     * @param orgId
     * @param chartModeDto
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/table/dynamic/data")
    public TableVo findTableDynamicData(@PathVariable(name = "oid") String oid,
                                        @RequestParam("operatorId") Long operatorId,
                                        @RequestParam("orgId") Long orgId,
                                        @RequestBody ChartModeDto chartModeDto);
    /**
     * 新增图形模型
     *
     * @param oid
     * @param chartModeDto
     */
    @PostMapping(value =prefix + "/oid/{oid}/chart/mode")
    public void addChartMode(@PathVariable(name = "oid") String oid,
                             @RequestBody ChartModeDto chartModeDto);

    /**
     * 根据菜单查询图形模型
     *
     * @param oid
     * @param operatorId 运营商id
     * @param menuCode
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/chart/mode")
    public List<ChartModeVo> findChartModeByMenuCode(@PathVariable(name = "oid") String oid,
                                                     @RequestParam("operatorId") Long operatorId,
                                                     @RequestParam(name = "menuCode",required = false) String menuCode);

    /**
     * 查询用户看板图形模型列表
     *
     * @param oid
     * @param operatorId 运营商id
     * @param userId     用户id
     * @return
     */
    @GetMapping(value =prefix + "/oid/{oid}/chart/dashboard")
    public List<ChartModeVo> findDashBoardChart(@PathVariable(name = "oid") String oid,
                                                @RequestParam("operatorId") Long operatorId,
                                                @RequestParam("userId") Long userId);


    /**
     * 保存用户看板图形模型列表
     *
     * @param oid
     * @param operatorId 运营商id
     * @param userId     用户id
     * @return
     */
    @PostMapping(value =prefix + "/oid/{oid}/update/dashboard/chart")
    public void updateDashBoardChart(@PathVariable(name = "oid") String oid,
                                     @RequestParam("operatorId") Long operatorId,
                                     @RequestParam("userId") Long userId,
                                     @RequestBody List<ChartUserDto> chartUserList);

    /**
     * 删除图形模型
     *
     * @param oid
     * @param chartModeIdList 图形模型id
     * @return
     */
    @PostMapping(value =prefix + "/oid/{oid}/delete/chart")
    public void deleteChartMode(@PathVariable(name = "oid") String oid,
                                @RequestParam("chartModeIdList") List<Long> chartModeIdList);

    /**
     * 保存图形模型列表
     *
     * @param oid
     * @param operatorId    运营商id
     * @param chartModeList 图形列表
     * @return
     */
    @PostMapping(value =prefix + "/oid/{oid}/update/chart")
    public void updateChart(@PathVariable(name = "oid") String oid,
                            @RequestParam("operatorId") Long operatorId,
                            @RequestBody List<ChartModeDto> chartModeList);

}

package com.newland.modules.tdasapi.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/06/30
 * @description
 */
@Data
public class FlushGeoLocationDto {

  private String oid;
  private String devSn;
  private String latLng;
  /**
   * 最后一次有效GPS时间
   */
  private Long lastValidGpsTime;
  /**
   * GPS状态 1:正常 0：异常
   */
  private Integer gpsStatus;
}

package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/04/28
 * @description
 */
@Data
public class WifiConnectedDto {

  private String ip;

  private String mac;

  private String ssid;
}

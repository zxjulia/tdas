package com.newland.modules.tdas.domain.datacollection.model;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Entity
@Table(name = "t_storage_info_history")
public class StorageInfoHistory implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "strorage_info_history_id")
  private Long storageInfoHistoryId;

  @Column(name = "oid")
  private String oid;

  @Column(name = "dev_sn")
  private String devSn;

  @Column(name = "device_model")
  private String deviceModel;

  @Column(name = "cre_year")
  private Long creYear;

  @Column(name = "manu_name", length = 16)
  private String manuName;

  @Column(name = "manu_id", length = 16)
  private String manuId;

  @Column(name = "fw_version", length = 64)
  private String fwVersion;

  @Column(name = "life_time", length = 32)
  private String lifeTime;

  @Column(name = "cre_time")
  private Long creTime;
}

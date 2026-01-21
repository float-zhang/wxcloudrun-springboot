package com.tencent.wxcloudrun.service;

import com.tencent.wxcloudrun.model.PetLocationDTO;
import com.tencent.wxcloudrun.model.PetTrack;

import java.util.List;

public interface PetTrackService {

  /**
   * 保存宠物位置信息
   * @param dto 位置信息DTO
   * @param openid 微信用户openid（从请求头获取）
   * @return 保存的实体
   */
  PetTrack savePetLocation(PetLocationDTO dto, String openid);

  /**
   * 查询附近的宠物位置
   * @param latitude 当前纬度
   * @param longitude 当前经度
   * @param radius 搜索半径（米）
   * @return 附近的宠物位置列表
   */
  List<PetTrack> findNearbyPets(Double latitude, Double longitude, Integer radius);
}

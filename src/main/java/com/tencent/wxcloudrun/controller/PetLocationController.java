package com.tencent.wxcloudrun.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.tencent.wxcloudrun.config.ApiResponse;
import com.tencent.wxcloudrun.model.PetLocationDTO;
import com.tencent.wxcloudrun.model.PetTrack;
import com.tencent.wxcloudrun.service.PetTrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 宠物位置信息API控制器
 */
@RestController
public class PetLocationController {

  final PetTrackService petTrackService;
  final Logger logger;

  public PetLocationController(@Autowired PetTrackService petTrackService) {
    this.petTrackService = petTrackService;
    this.logger = LoggerFactory.getLogger(PetLocationController.class);
  }

  /**
   * 保存宠物位置信息
   * 
   * 注意：云托管会自动在请求头中注入微信用户信息
   * 可以通过 X-WX-OPENID 获取用户openid
   * @param dto {@link PetLocationDTO}
   * @param request HttpServletRequest
   * @return API response json
   */
  @PostMapping(value = "/api/pet-location")
  ApiResponse savePetLocation(@RequestBody PetLocationDTO dto, HttpServletRequest request) {
    logger.info("/api/pet-location post request");

    try {
      // 从请求头获取微信用户openid（云托管自动注入）
      String openid = request.getHeader("X-WX-OPENID");

      if (openid == null || openid.isEmpty()) {
        logger.warn("未获取到用户openid");
        return ApiResponse.error("未获取到用户信息");
      }

      // 参数验证
      if (dto.getLatitude() == null || dto.getLongitude() == null) {
        return ApiResponse.error("经纬度不能为空");
      }

      // 保存位置信息
      PetTrack saved = petTrackService.savePetLocation(dto, openid);

      // 返回结果
      Map<String, Object> result = new HashMap<>();
      result.put("id", saved.getId());
      result.put("openid", saved.getOpenid());
      result.put("mainBreed", saved.getMainBreed());
      result.put("timestamp", saved.getTimestamp());

      logger.info("宠物位置信息保存成功: id={}, openid={}", saved.getId(), openid);

      return ApiResponse.ok(result);

    } catch (Exception e) {
      logger.error("保存宠物位置信息失败", e);
      return ApiResponse.error("保存失败: " + e.getMessage());
    }
  }

  /**
   * 查询附近的宠物位置
   * @param latitude 纬度
   * @param longitude 经度
   * @param radius 搜索半径（米），默认5000
   * @return API response json
   */
  @GetMapping(value = "/api/nearby-pets")
  ApiResponse getNearbyPets(
      @RequestParam Double latitude,
      @RequestParam Double longitude,
      @RequestParam(defaultValue = "5000") Integer radius) {
    logger.info("/api/nearby-pets get request, latitude: {}, longitude: {}, radius: {}", 
                latitude, longitude, radius);

    try {
      List<PetTrack> pets = petTrackService.findNearbyPets(latitude, longitude, radius);
      return ApiResponse.ok(pets);
    } catch (Exception e) {
      logger.error("查询附近宠物失败", e);
      return ApiResponse.error("查询失败: " + e.getMessage());
    }
  }
}
package com.tencent.wxcloudrun.service.impl;

import com.tencent.wxcloudrun.dao.PetTrackRepository;
import com.tencent.wxcloudrun.model.PetLocationDTO;
import com.tencent.wxcloudrun.model.PetTrack;
import com.tencent.wxcloudrun.service.PetTrackService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PetTrackServiceImpl implements PetTrackService {

  final PetTrackRepository petTrackRepository;
  final Logger logger;

  public PetTrackServiceImpl(@Autowired PetTrackRepository petTrackRepository) {
    this.petTrackRepository = petTrackRepository;
    this.logger = LoggerFactory.getLogger(PetTrackServiceImpl.class);
  }

  @Override
  public PetTrack savePetLocation(PetLocationDTO dto, String openid) {
    PetTrack petTrack = new PetTrack();
    petTrack.setOpenid(openid);
    petTrack.setMainBreed(dto.getMainBreed());
    petTrack.setPetImage(dto.getPetImage());
    petTrack.setLatitude(dto.getLatitude());
    petTrack.setLongitude(dto.getLongitude());
    petTrack.setAddress(dto.getAddress());
    petTrack.setTimestamp(dto.getTimestamp() != null ? dto.getTimestamp() : System.currentTimeMillis());
    petTrack.setCreateTime(LocalDateTime.now());

    petTrackRepository.insertPetTrack(petTrack);
    logger.info("保存宠物位置信息成功: id={}, openid={}, breed={}", 
                petTrack.getId(), openid, dto.getMainBreed());

    return petTrack;
  }

  @Override
  public List<PetTrack> findNearbyPets(Double latitude, Double longitude, Integer radius) {
    // 计算经纬度范围（简单矩形范围）
    // 1度约等于111公里，所以radius米对应的度数约为 radius/111000
    double degreeRange = radius / 111000.0;

    double minLat = latitude - degreeRange;
    double maxLat = latitude + degreeRange;
    double minLng = longitude - degreeRange;
    double maxLng = longitude + degreeRange;

    return petTrackRepository.findNearbyPets(minLat, maxLat, minLng, maxLng);
  }
}

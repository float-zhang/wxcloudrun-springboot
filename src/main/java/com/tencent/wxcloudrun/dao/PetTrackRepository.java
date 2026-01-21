package com.tencent.wxcloudrun.dao;

import com.tencent.wxcloudrun.model.PetTrack;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PetTrackRepository {

    /**
     * 保存宠物位置信息
     * @param petTrack 宠物位置信息
     */
    void insertPetTrack(PetTrack petTrack);

    /**
     * 查询附近的宠物位置
     * @param minLat 最小纬度
     * @param maxLat 最大纬度
     * @param minLng 最小经度
     * @param maxLng 最大经度
     * @return 附近的宠物位置列表
     */
    List<PetTrack> findNearbyPets(
            @Param("minLat") Double minLat,
            @Param("maxLat") Double maxLat,
            @Param("minLng") Double minLng,
            @Param("maxLng") Double maxLng
    );
}
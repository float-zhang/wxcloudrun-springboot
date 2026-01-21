package com.tencent.wxcloudrun.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PetTrack {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 微信用户openid（云托管会自动注入）
     */
    private String openid;

    /**
     * 主要品种
     */
    private String mainBreed;

    /**
     * 宠物图片
     */
    private String petImage;

    /**
     * 纬度
     */
    private Double latitude;

    /**
     * 经度
     */
    private Double longitude;

    /**
     * 地址信息
     */
    private String address;

    /**
     * 时间戳
     */
    private Long timestamp;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}

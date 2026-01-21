package com.tencent.wxcloudrun.model;

import lombok.Data;

@Data
public class PetLocationDTO {
    /**
     * 主要品种
     */
    private String mainBreed;

    /**
     * 宠物图片（base64或URL）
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
}

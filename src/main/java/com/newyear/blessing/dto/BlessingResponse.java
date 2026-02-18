package com.newyear.blessing.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BlessingResponse {

    private String name;

    private String nicename;

    private String blessingText;

    private Integer visitCount;

    private Boolean userExists;

    private BigDecimal redPacketAmount;

    public BlessingResponse() {
    }

    public BlessingResponse(String name, String nicename, String blessingText, Integer visitCount, Boolean userExists, BigDecimal redPacketAmount) {
        this.name = name;
        this.nicename = nicename;
        this.blessingText = blessingText;
        this.visitCount = visitCount;
        this.userExists = userExists;
        this.redPacketAmount = redPacketAmount;
    }
}

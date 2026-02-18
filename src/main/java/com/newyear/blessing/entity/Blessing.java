package com.newyear.blessing.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("blessing")
public class Blessing {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String nicename;

    private Integer visitCount;

    private BigDecimal redPacketAmount;
}

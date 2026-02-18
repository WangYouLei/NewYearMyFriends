package com.newyear.blessing.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BlessingRequest {

    @NotBlank(message = "姓名不能为空")
    private String name;
}

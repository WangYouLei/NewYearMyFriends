package com.newyear.blessing.controller;

import com.newyear.blessing.common.Result;
import com.newyear.blessing.dto.BlessingRequest;
import com.newyear.blessing.dto.BlessingResponse;
import com.newyear.blessing.service.BlessingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blessing")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BlessingController {

    private final BlessingService blessingService;

    @PostMapping("/generate")
    public Result<BlessingResponse> generateBlessing(@Valid @RequestBody BlessingRequest request) {
        BlessingResponse response = blessingService.generateBlessing(request);
        return Result.success(response);
    }

    @GetMapping("/redpacket/{name}")
    public Result<BlessingResponse> getRedPacket(@PathVariable String name) {
        BlessingResponse response = blessingService.getRedPacket(name);
        return Result.success(response);
    }
}

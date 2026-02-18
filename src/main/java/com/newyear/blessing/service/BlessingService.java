package com.newyear.blessing.service;

import com.newyear.blessing.dto.BlessingRequest;
import com.newyear.blessing.dto.BlessingResponse;

public interface BlessingService {

    BlessingResponse generateBlessing(BlessingRequest request);

    BlessingResponse getRedPacket(String name);
}

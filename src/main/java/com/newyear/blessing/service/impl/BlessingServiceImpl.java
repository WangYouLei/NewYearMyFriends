package com.newyear.blessing.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.newyear.blessing.dto.BlessingRequest;
import com.newyear.blessing.dto.BlessingResponse;
import com.newyear.blessing.entity.Blessing;
import com.newyear.blessing.mapper.BlessingMapper;
import com.newyear.blessing.service.AiService;
import com.newyear.blessing.service.BlessingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class BlessingServiceImpl implements BlessingService {

    private final AiService aiService;
    private final BlessingMapper blessingMapper;
    private final Random random = new Random();

    @Override
    public BlessingResponse generateBlessing(BlessingRequest request) {
        String name = request.getName();
        
        LambdaQueryWrapper<Blessing> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Blessing::getName, name);
        Blessing existingUser = blessingMapper.selectOne(queryWrapper);
        
        if (existingUser == null) {
            String blessingText = aiService.generateShortBlessing(name);
            return new BlessingResponse(
                name,
                null,
                blessingText,
                0,
                false,
                null
            );
        }
        
        int newVisitCount = existingUser.getVisitCount() + 1;
        LambdaUpdateWrapper<Blessing> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Blessing::getId, existingUser.getId())
            .set(Blessing::getVisitCount, newVisitCount);
        blessingMapper.update(null, updateWrapper);
        
        String blessingText = aiService.generateBlessingForExistingUser(existingUser.getNicename());
        
        return new BlessingResponse(
            name,
            existingUser.getNicename(),
            blessingText,
            newVisitCount,
            true,
            null
        );
    }

    @Override
    public BlessingResponse getRedPacket(String name) {
        LambdaQueryWrapper<Blessing> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Blessing::getName, name);
        Blessing existingUser = blessingMapper.selectOne(queryWrapper);
        
        if (existingUser == null) {
            return new BlessingResponse(
                name,
                null,
                null,
                0,
                false,
                BigDecimal.ZERO
            );
        }
        
        BigDecimal redPacketAmount;
        if (existingUser.getRedPacketAmount() != null 
            && existingUser.getRedPacketAmount().compareTo(BigDecimal.ZERO) > 0) {
            redPacketAmount = existingUser.getRedPacketAmount();
        } else {
            double randomAmount = random.nextDouble();
            redPacketAmount = BigDecimal.valueOf(randomAmount)
                .setScale(2, RoundingMode.HALF_UP);
            
            LambdaUpdateWrapper<Blessing> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(Blessing::getId, existingUser.getId())
                .set(Blessing::getRedPacketAmount, redPacketAmount);
            blessingMapper.update(null, updateWrapper);
        }
        
        return new BlessingResponse(
            name,
            existingUser.getNicename(),
            null,
            existingUser.getVisitCount(),
            true,
            redPacketAmount
        );
    }
}

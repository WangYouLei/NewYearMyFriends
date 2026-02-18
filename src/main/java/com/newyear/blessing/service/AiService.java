package com.newyear.blessing.service;

public interface AiService {

    String generateShortBlessing(String name);

    String generateBlessingForExistingUser(String nickname);
}

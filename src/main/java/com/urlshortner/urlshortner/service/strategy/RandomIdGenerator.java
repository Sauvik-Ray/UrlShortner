package com.urlshortner.urlshortner.service.strategy;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class RandomIdGenerator implements IdGeneratorStrategy{

    private static final String ALPHANUM = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int ID_LENGTH = 8;


    @Override
    public String generateId() {
        StringBuilder sb = new StringBuilder(ID_LENGTH);
        for(int i=0;i< ID_LENGTH; i++){
            int index = RANDOM.nextInt(ALPHANUM.length());
            sb.append(ALPHANUM.charAt(index));
        }
        return sb.toString();
    }
}

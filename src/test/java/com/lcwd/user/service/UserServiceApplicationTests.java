package com.lcwd.user.service;

import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.external.services.RatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private RatingService ratingService;

    @Test
    void createRating() {
        Rating rating = Rating.builder().rating(10).userId("95f14545-9722-4ba9-9a96-0c680dd1af8f").hotelId("00d0ca11-3f43-4ff4-9b0c-27494814d9e0").feedback("this is created using feign client").build();
        Rating savedRating =  ratingService.createRating(rating);

        System.out.println("new rating created");
    }

}

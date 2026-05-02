package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;

@Service
public class RestaurantService 
{
    @Autowired
    private RestaurantRepository repository;

    // Add Restaurant
    public Restaurant addRestaurant(Restaurant restaurant)
    {
        return repository.save(restaurant);
    }

    // Get All Restaurants
    public List<Restaurant> getAllRestaurants()
    {
        return repository.findAll();
    }
}
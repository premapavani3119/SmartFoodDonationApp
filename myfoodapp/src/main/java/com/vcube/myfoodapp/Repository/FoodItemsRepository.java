package com.vcube.myfoodapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.myfoodapp.model.FoodItems;

@Repository
public interface FoodItemsRepository extends JpaRepository<FoodItems,Long> {

}

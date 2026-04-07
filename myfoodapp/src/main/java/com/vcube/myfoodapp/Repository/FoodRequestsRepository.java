package com.vcube.myfoodapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.myfoodapp.model.FoodRequests;

@Repository
public interface FoodRequestsRepository extends JpaRepository<FoodRequests,Long> {

}

package com.vcube.myfoodapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.myfoodapp.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{

}

package com.vcube.myfoodapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name= "foodrequests")
@Data
public class FoodRequests {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@ManyToOne
	@JoinColumn(name = "foodid")
	private FoodItems food;

	@ManyToOne
	@JoinColumn(name = "collectorid")
	private User collector; ;    //(FK → User.id)

	private String status;  //(PENDING / APPROVED / PICKED / DELIVERED)

}

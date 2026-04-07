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
@Data
@Table(name = "fooditems")
public class FoodItems {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		
		 private long id;
		 private  String title;
		 private String description;
		 private String  foodtype;  // (RICE / CURRY / ROTI / BIRYANI)
		 private int quantity;
		 private String unit;   // GRAM / PIECE

		 private Integer estimatedpeople ;  // estimate how many people serves the food

		 private String  location;
		 private String expirytime;
		 private String status;     // (AVAILABLE / CLAIMED / DELIVERED)

		 @ManyToOne
		 @JoinColumn(name = "donor_id")
		 private User donor;  // FK → User.id
	
	
	

}

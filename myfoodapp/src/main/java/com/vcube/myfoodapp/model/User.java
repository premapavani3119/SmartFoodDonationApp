package com.vcube.myfoodapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name= "users1")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class User {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private long id;
		//@NotNull(message ="name is required")
		private String  name;
		private String email;
		private  String password;
		private long phone;
		private String role; //either Doner, collector

}

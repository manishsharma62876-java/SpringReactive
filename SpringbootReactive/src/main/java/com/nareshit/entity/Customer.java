package com.nareshit.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "customer")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

	private String id;
	private String firstname;
	private String lastname;
	private String email;
	private String password;
	private long contactId;

}

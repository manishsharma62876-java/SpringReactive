package com.nareshit.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.nareshit.entity.Customer;

public interface CustomerRepo extends ReactiveMongoRepository<Customer, String> {

}

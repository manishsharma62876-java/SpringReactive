package com.nareshit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.Customer;
import com.nareshit.repository.CustomerRepo;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/mongo")
public class CustmerReactiveController {

	@Autowired
	private CustomerRepo CustomerRepo;

	@PostMapping("/customerSave")
	public Mono<Customer> postMethodName(@RequestBody Customer customer) {
		Mono<Customer> save = CustomerRepo.save(customer);
		return save;
	}
	@GetMapping("/getAllCustomer")
	public Flux<Customer> getAllCust()
	{
	return	CustomerRepo.findAll();
	}

	@PutMapping("/customerUpdate/{id}")
	public Mono<Customer> UpdateCustomer(@RequestBody Customer customer,@PathVariable String id){
		customer.setId(id);
		return CustomerRepo.save(customer);
	}
	
	
	@PostMapping("/deltebyId/{id}")
	public Mono<Void> deletecustomer(@PathVariable String id){
		return CustomerRepo.deleteById(id);
	}
	
	
	@GetMapping("/getcustomerById/{id}")
	public Mono<Customer> getById(@PathVariable String id){
		return CustomerRepo.findById(id);
	}
}

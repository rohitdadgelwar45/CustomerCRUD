package com.example.demo.reposatory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Customer;

@Repository
public interface CustomerReposatory extends JpaRepository<Customer, Integer> {
	
	Customer findByMob(String mob);
	//ggggggghghg
	//jjuuhjjhjhjj
}

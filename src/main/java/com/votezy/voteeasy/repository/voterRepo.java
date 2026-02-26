package com.votezy.voteeasy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.votezy.voteeasy.entity.Voter;

public interface voterRepo extends JpaRepository<Voter, Long>{
	boolean existsByEmail(String Email);
	

}

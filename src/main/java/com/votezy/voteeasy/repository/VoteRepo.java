package com.votezy.voteeasy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.votezy.voteeasy.entity.Vote;

public interface VoteRepo extends JpaRepository<Vote, Long> {
	

}

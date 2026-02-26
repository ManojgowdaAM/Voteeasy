package com.votezy.voteeasy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.votezy.voteeasy.entity.Candidate;

public interface CandidateRepo extends JpaRepository<Candidate, Long> {
	List<Candidate> findAllByOrderByVoteCountDesc();
	

}

package com.votezy.voteeasy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.votezy.voteeasy.entity.Candidate;
import com.votezy.voteeasy.entity.Vote;
import com.votezy.voteeasy.entity.Voter;
import com.votezy.voteeasy.exception.ResourceNotFoundException;
import com.votezy.voteeasy.exception.VoteNotAllowedException;
import com.votezy.voteeasy.repository.CandidateRepo;
import com.votezy.voteeasy.repository.VoteRepo;
import com.votezy.voteeasy.repository.voterRepo;

import jakarta.transaction.Transactional;
@Service

public class VotingService {
	private VoteRepo voterepo;
	private CandidateRepo candidateRepo;
	private voterRepo voterepository;
	public VotingService(VoteRepo voterepo, CandidateRepo candidateRepo, voterRepo voterepository) {
		this.voterepo = voterepo;
		this.candidateRepo = candidateRepo;
		this.voterepository = voterepository;
	}
	@Transactional
	public Vote castVote(Long voterId, Long candidateId) {

	    Voter voter = voterepository.findById(voterId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Voter not found with id " + voterId));

	    Candidate candidate = candidateRepo.findById(candidateId)
	            .orElseThrow(() ->
	                    new ResourceNotFoundException("Candidate not found with id " + candidateId));

	    if (voter.isHasvoted()) {
	        throw new VoteNotAllowedException("Voter has already casted the vote");
	    }

	    Vote vote = new Vote();
	    vote.setVoter(voter);
	    vote.setCandidate(candidate);

	    voterepo.save(vote);

	    candidate.setVoteCount(candidate.getVoteCount() + 1);
	    voter.setHasvoted(true);

	    return vote;
	}
	public List<Vote> getAllVotes(){
		return voterepo.findAll();
	}

}

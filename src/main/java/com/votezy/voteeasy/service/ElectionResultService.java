package com.votezy.voteeasy.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.votezy.voteeasy.dto.ElectionResultResponseDto;
import com.votezy.voteeasy.entity.Candidate;
import com.votezy.voteeasy.entity.ElectionResult;
import com.votezy.voteeasy.exception.ResourceNotFoundException;
import com.votezy.voteeasy.repository.CandidateRepo;
import com.votezy.voteeasy.repository.VoteRepo;
import com.votezy.voteeasy.repository.electionResultRepo;

@Service
public class ElectionResultService {
	private electionResultRepo electionResultRepo;
	private CandidateRepo candidateRepo;
	private VoteRepo voteRepo;
	@Autowired
	public ElectionResultService(com.votezy.voteeasy.repository.electionResultRepo electionResultRepo,
			CandidateRepo candidateRepo, VoteRepo voteRepo) {
		this.electionResultRepo = electionResultRepo;
		this.candidateRepo = candidateRepo;
		this.voteRepo = voteRepo;
	}
	public ElectionResult declareElectionResult(String electionName) {

	    Optional<ElectionResult> existingResult =
	            this.electionResultRepo.findByElectionName(electionName);

	    if (voteRepo.count() == 0) {
	        throw new IllegalStateException("cannot declare the results as no votes have casted");
	    }

	    List<Candidate> allcandidates = candidateRepo.findAllByOrderByVoteCountDesc();

	    if (allcandidates.isEmpty()) {
	        throw new ResourceNotFoundException("no candidates available");
	    }

	    Candidate winner = allcandidates.get(0);

	    int totalVotes = 0;
	    for (Candidate candidate : allcandidates) {
	        totalVotes += candidate.getVoteCount();
	    }

	    ElectionResult electionResult;

	    if (existingResult.isPresent()) {
	        electionResult = existingResult.get();
	    } else {
	        electionResult = new ElectionResult();
	    }

	    electionResult.setElectionName(electionName);
	    electionResult.setWinner(winner);
	    electionResult.setTotalVotes(totalVotes);

	    return electionResultRepo.save(electionResult);
	}
  public List<ElectionResult> getAllResults(){	
	  List<ElectionResult> result=electionResultRepo.findAll();
	  return result;
  }
	
	

}

package com.jobplatform1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobplatform1.DTO.RecruiterDTO;
import com.jobplatform1.Entity.Recruiter;
import com.jobplatform1.Service.RecruiterService;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

	
	@Autowired
	private RecruiterService recruiterService;
	
	@PostMapping("/save")
	public ResponseEntity<Recruiter>saveRecruiter(@RequestBody RecruiterDTO dto){
		return ResponseEntity.ok(recruiterService.createOrUpdateRecruiter(dto));
	}
	
	@GetMapping("/{recruiterEmail}")
	public ResponseEntity<Recruiter>getRecruiter(@PathVariable String recruiterEmail){
		return ResponseEntity.ok(recruiterService.getRecruiterByEmail(recruiterEmail));
	}

}


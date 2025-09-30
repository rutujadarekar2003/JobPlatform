package com.jobplatform1.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobplatform1.DTO.ApplicationTrackDTO;
import com.jobplatform1.DTO.DashBoardDTO;
import com.jobplatform1.Service.AnalyticService;

@RestController
@RequestMapping("/api/Dashboard")
public class AnalyticController {

	@Autowired
	private AnalyticService analyticService;
	
	
	@GetMapping("/summary")
	
	public ResponseEntity<DashBoardDTO>getSummary(){
		return ResponseEntity.ok(analyticService.getSummary());
	}
	
	@GetMapping("/applications/weekly")
	public ResponseEntity<List<ApplicationTrackDTO>> getWeeklyTrackers(){
		return ResponseEntity.ok(analyticService.getWeeklyApplicationTracker());
	}
}

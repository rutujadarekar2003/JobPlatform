package com.jobplatform1.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobplatform1.DTO.AuditLogDTO;
import com.jobplatform1.Service.AuditLogService;

@RestController
@RequestMapping("/api/auditLogs")
public class AuditLogController {

	@Autowired
	private AuditLogService auditLogService;
	
	@PostMapping("/create")
	public ResponseEntity<String>getLogAction(@RequestBody AuditLogDTO dto){
		dto.setTimeStamp(LocalDateTime.now());
		auditLogService.logAction(dto);
		return ResponseEntity.ok("Log is Saved!!");
		
	}
	
	@GetMapping("/log/module/{module}")
	public ResponseEntity<List<AuditLogDTO>>getLogsByModule(@PathVariable String module){
		return ResponseEntity.ok(auditLogService.getLogByModule(module));
	}
	
	@GetMapping("/log/actor/{actor}")
	public ResponseEntity<List<AuditLogDTO>>getLogsByActor(@PathVariable String actor){
		return ResponseEntity.ok(auditLogService.getLogsByActor(actor));
	}

}

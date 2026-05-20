package com.cricket.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cricket.Dao.CricketEntity;
import com.cricket.Service.CricketServiceImpl;

@RestController
@RequestMapping("/cricket")
public class CricketController {

	private CricketServiceImpl cricketServiceImpl;

	
	
	private CricketController(CricketServiceImpl cricketServiceImpl) {
		this.cricketServiceImpl = cricketServiceImpl;
	}
	@PostMapping
	public ResponseEntity<CricketEntity> createCricketData(@RequestBody CricketEntity cricket){
		CricketEntity cricketData = cricketServiceImpl.createCricketData(cricket);
		return new ResponseEntity<CricketEntity>(cricketData,HttpStatus.OK);	
	}
	@GetMapping("/{cricketId}")
	public ResponseEntity<CricketEntity> getCricketDataById(@PathVariable("cricketId") Integer cricketId){
		CricketEntity cricketDataById = cricketServiceImpl.getCricketDataById(cricketId);
		return new ResponseEntity<CricketEntity>(cricketDataById,HttpStatus.OK);
	}
	@PutMapping("/{robo}")
	public ResponseEntity<CricketEntity> updateCricketData(@RequestBody CricketEntity cricket, @PathVariable("robo") Integer cricketId){
		CricketEntity updateCricketData = cricketServiceImpl.updateCricketData(cricket, cricketId);
		return new ResponseEntity<CricketEntity>(updateCricketData,HttpStatus.OK);	
	}
	@DeleteMapping
	public ResponseEntity<CricketEntity> DeleteCricketData(Integer cricketId){
		cricketServiceImpl.DeleteCricketData(cricketId);
		return DeleteCricketData(null);
		
	}
}

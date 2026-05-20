package com.cricket.Dao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="CRICKETER_DATA")
public class CricketEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cricketId;
	private String cricketerName;
	private String cricketerAddress;
	private String cricketerEmail;
	private String cricketerTeam;
	private Integer cricketerRunsScore;
	
	public Integer getCricketId() {
		return cricketId;
	}
	public void setCricketId(Integer cricketId) {
		this.cricketId = cricketId;
	}
	public String getCricketerName() {
		return cricketerName;
	}
	public void setCricketerName(String cricketerName) {
		this.cricketerName = cricketerName;
	}
	public String getCricketerAddress() {
		return cricketerAddress;
	}
	public void setCricketerAddress(String cricketerAddress) {
		this.cricketerAddress = cricketerAddress;
	}
	public String getCricketerEmail() {
		return cricketerEmail;
	}
	public void setCricketerEmail(String cricketerEmail) {
		this.cricketerEmail = cricketerEmail;
	}
	public String getCricketerTeam() {
		return cricketerTeam;
	}
	public void setCricketerTeam(String cricketerTeam) {
		this.cricketerTeam = cricketerTeam;
	}
	public Integer getCricketerRunsScore() {
		return cricketerRunsScore;
	}
	public void setCricketerRunsScore(Integer cricketerRunsScore) {
		this.cricketerRunsScore = cricketerRunsScore;
	}
	
	
	
	
}

package com.cricket.Service;

import com.cricket.Dao.CricketEntity;

public interface CricketService {

	public CricketEntity createCricketData(CricketEntity cricket);
	
	public CricketEntity getCricketDataById(Integer cricketId );
	
	public CricketEntity updateCricketData(CricketEntity cricket, Integer cricketId);
	
	public void DeleteCricketData(Integer cricketId);
}

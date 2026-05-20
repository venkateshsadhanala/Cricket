package com.cricket.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cricket.Dao.CricketEntity;
import com.cricket.Repo.CricketRepo;

@Service
public class CricketServiceImpl implements CricketService{
	
	private CricketRepo cricketrepo;

	private CricketServiceImpl(CricketRepo cricketrepo) {
		this.cricketrepo = cricketrepo;
	}

	@Override
	public CricketEntity createCricketData(CricketEntity cricket) {
		return cricketrepo.save(cricket);
	}

	@Override
	public CricketEntity getCricketDataById(Integer cricketId) {
		Optional<CricketEntity> byId = cricketrepo.findById(cricketId);
		boolean present = byId.isPresent();
		if(present) {
			return byId.get();
		}else {
			throw new RuntimeException("CricketData not available for "+byId);
		}
	}

//	@Override
//	public CricketEntity updateCricketData(CricketEntity cricket, Integer cricketId) {
//		Optional<CricketEntity> byId = cricketrepo.findById(cricketId);
//		if(byId.isPresent()) {
//			CricketEntity cricketEntity = byId.get();
//			if(cricketEntity.getCricketerName()!=null && !(cricketEntity.getCricketerName().isEmpty())) {
//				cricketEntity.setCricketerName(cricketEntity.getCricketerName());
//			}
//			if(cricketEntity.getCricketerAddress()!=null && !(cricketEntity.getCricketerAddress().isEmpty())) {
//				cricketEntity.setCricketerAddress(cricketEntity.getCricketerAddress());
//			}
//			if(cricketEntity.getCricketerEmail()!=null && !(cricketEntity.getCricketerEmail().isEmpty())) {
//				cricketEntity.setCricketerEmail(cricketEntity.getCricketerEmail());
//			}
//			if(cricketEntity.getCricketerTeam()!=null && !(cricketEntity.getCricketerTeam().isEmpty())) {
//				cricketEntity.setCricketerTeam(cricketEntity.getCricketerTeam());
//			}
//			if(cricketEntity.getCricketerRunsScore()!=null && cricketEntity.getCricketerRunsScore() != 0) {
//				cricketEntity.setCricketerRunsScore(cricketEntity.getCricketerRunsScore());
//			}
//			return cricketrepo.save(cricketEntity);
//		}
//		else {
//			throw new RuntimeException("data is not available :"+byId);
//		}
//	}
	@Override
	public CricketEntity updateCricketData(CricketEntity cricket, Integer cricketId) {

	    Optional<CricketEntity> byId = cricketrepo.findById(cricketId);

	    if (byId.isPresent()) {

	        CricketEntity cricketEntity = byId.get();

	        // ✅ Use NEW data (cricket)
	        if (cricket.getCricketerName() != null && !cricket.getCricketerName().isEmpty()) {
	            cricketEntity.setCricketerName(cricket.getCricketerName());
	        }

	        if (cricket.getCricketerAddress() != null && !cricket.getCricketerAddress().isEmpty()) {
	            cricketEntity.setCricketerAddress(cricket.getCricketerAddress());
	        }

	        if (cricket.getCricketerEmail() != null && !cricket.getCricketerEmail().isEmpty()) {
	            cricketEntity.setCricketerEmail(cricket.getCricketerEmail());
	        }

	        if (cricket.getCricketerTeam() != null && !cricket.getCricketerTeam().isEmpty()) {
	            cricketEntity.setCricketerTeam(cricket.getCricketerTeam());
	        }

	        if (cricket.getCricketerRunsScore() != null && cricket.getCricketerRunsScore() != 0) {
	            cricketEntity.setCricketerRunsScore(cricket.getCricketerRunsScore());
	        }

	        return cricketrepo.save(cricketEntity);
	    }

	    else {
			throw new RuntimeException("data is not available :"+byId);
		}
	}

	@Override
	public void DeleteCricketData(Integer cricketId) {
		cricketrepo.deleteById(cricketId);
	}

}

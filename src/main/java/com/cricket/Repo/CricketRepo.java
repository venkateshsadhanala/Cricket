package com.cricket.Repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.cricket.Dao.CricketEntity;

@Repository
public interface CricketRepo extends CrudRepository<CricketEntity, Integer>{

}

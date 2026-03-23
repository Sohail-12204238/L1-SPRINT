package com.founderlink.startupservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.founderlink.startupservice.entity.Startup;

@Repository
public interface StartupRepository extends JpaRepository<Startup, Long>{

}

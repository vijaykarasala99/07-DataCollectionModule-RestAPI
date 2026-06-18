package com.vijay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vijay.entity.CitizenEntity;

@Repository
public interface CitizenRepository extends JpaRepository<CitizenEntity, Long> {

}

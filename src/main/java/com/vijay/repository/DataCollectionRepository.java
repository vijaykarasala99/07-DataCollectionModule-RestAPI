package com.vijay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vijay.entity.DataCollectionEntity;
@Repository
public interface DataCollectionRepository extends JpaRepository<DataCollectionEntity, Long> {

}

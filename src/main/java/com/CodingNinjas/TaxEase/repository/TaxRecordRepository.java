package com.codingNinjas.taxEase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codingNinjas.taxEase.model.TaxRecord;

@Repository
public interface TaxRecordRepository extends JpaRepository<TaxRecord, Long> {
}

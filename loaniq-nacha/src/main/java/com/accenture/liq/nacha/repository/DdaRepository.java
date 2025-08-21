package com.accenture.liq.nacha.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.accenture.loans.liq.db.beans.entities.oracle.VlsDdaOut;

@Transactional(transactionManager = "transactionManager")
public interface DdaRepository extends JpaRepository<VlsDdaOut, String> {

}

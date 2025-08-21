package com.accenture.liq.nacha.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.accenture.loans.liq.db.beans.entities.oracle.VlsAchOut;

@Transactional(transactionManager = "transactionManager")
public interface AchRepository extends JpaRepository<VlsAchOut, String> {
    @Query("SELECT achRidAch FROM VlsAchOut")
    List<String> getIds();
}

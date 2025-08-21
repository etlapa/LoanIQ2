package com.accenture.loans.liq.db.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.accenture.loans.liq.db.beans.entities.oracle.VlsEnvironmentEntity;
import com.accenture.loans.liq.db.beans.entities.oracle.VlsEnvironmentPk;

@Transactional(transactionManager = "transactionManager")
public interface EnvironmentRepository extends JpaRepository<VlsEnvironmentEntity, VlsEnvironmentPk> {
    /**
     * USA Business Date - Format is MM-DD-YYYY
     * 
     * LoanIQ tables are updated before interfaces, which means that
     * VLS_ENVIRONMENT is affected too. Then 'Current Business Date' becomes
     * 'Previous Business Date'
     * 
     * @return
     */
    @Query("SELECT env.pk.envTxtVarValue FROM VlsEnvironmentEntity env "
            + "WHERE env.pk.envNmeVarName='Previous Business Date' AND env.pk.envNmeVarClass='ZUSCS'")
    String getCurrentBusinessDate();
}

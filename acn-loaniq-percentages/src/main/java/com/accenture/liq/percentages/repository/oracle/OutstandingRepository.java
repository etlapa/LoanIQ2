package com.accenture.liq.percentages.repository.oracle;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.accenture.liq.integration.beans.entities.oracle.VlsFacSublimit;
import com.accenture.liq.percentages.beans.VlsInterestEntityBean;

public interface OutstandingRepository extends JpaRepository<VlsFacSublimit, String> {
    @Transactional(readOnly = true)
    @Query("SELECT new com.bbvacompass.loans.liq.percentages.beans.VlsInterestEntityBean(ost.ostRidOutstanding) "
            + "FROM VlsOutstandingEntity ost JOIN ost.facility fac WHERE ost.ostCdeObjState NOT IN ('CNCLD','PEND') AND fac.facPidFacility=:facilityId")
    List<VlsInterestEntityBean> getOutstandingByFacility(@Param("facilityId") String facilityId);
}

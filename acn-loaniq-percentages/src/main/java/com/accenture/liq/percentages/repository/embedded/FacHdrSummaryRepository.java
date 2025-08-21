package com.accenture.liq.percentages.repository.embedded;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.accenture.liq.percentages.beans.FacVlsSummaryEntityBean;
import com.accenture.liq.percentages.beans.VlsInterestEntityBean;

//TODO: review if this class is needed
public interface FacHdrSummaryRepository extends JpaRepository<FacVlsSummaryEntityBean, Long> {
	@Transactional(readOnly = true)
	@Query("SELECT new com.bbvacompass.loans.liq.percentages.beans.VlsInterestEntityBean(facility, lender, hostBank, percentage) FROM FacVlsSummaryEntityBean WHERE sublimitId IS NULL")
	List<VlsInterestEntityBean> getFacilitiesAndPercentages();

	@Modifying
	@Transactional
	@Query("DELETE FROM FacVlsSummaryEntityBean WHERE percentage=0")
	void removeZeroPercentages();
}

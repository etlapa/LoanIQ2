package com.accenture.liq.percentages.repository.oracle;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.accenture.liq.percentages.beans.entities.FlatFileBaseData;

/**
 * ORDER_TYPE: used to sort data base on: Borrower (facility (1), sublimit(3),
 * outstanding(5)) Lenders (facility (2), sublimit(4), outstanding(6))
 * 
 * @author BBVA
 */
public interface ReportRepository extends JpaRepository<FlatFileBaseData, Long> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT FST_PID_DEAL, FST_PID_FACILITY, FST_CID_LENDER, FST_IND_HOST_BANK, FST_AMT_GROSS, 'N', "
            // Used with dual in the select statement,
            // otherwise the following error is shown up
            // "ORA-00979: not a GROUP BY expression"
            + "(SELECT :interfaceId FROM dual) " + "FROM VLS_FAC_SG_SHR JOIN VLS_DEAL ON FST_PID_DEAL=DEA_PID_DEAL "
            + "WHERE DEA_CDE_DEAL_STAT IN ('AGENT','CLOSE') " + "", nativeQuery = true)
    // + "AND DEA_PID_DEAL='#:CPYBDE'", nativeQuery =
    // true)SPT_SHORT_NAME='HEADER'
    void addCommitmentShare(@Param("interfaceId") String interfaceId);

    /**
     * Special IDs reserved for BBVA (used to identify host bank): (ACF374U,
     * TQ38JVUR, (ACF3758
     */
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT DEA_PID_DEAL, FAC_PID_FACILITY, IDE_CID_BUYER, "
            + "CASE WHEN IDE_CID_BUYER IN ('(ACF374U', 'TQ38JVUR', '(ACF3758') THEN 'Y' ELSE 'N' END, "
            + "IDE_AMT_INV_CLOSE, 'N', :interfaceId "
            + "FROM VLS_INV_DEAL JOIN VLS_DEAL ON IDE_PID_DEAL = DEA_PID_DEAL "
            + "JOIN VLS_FACILITY ON DEA_PID_DEAL = FAC_PID_DEAL "
            + "WHERE IDE_CDE_OBJ_STATE='CLSD' AND IDE_CDE_INV_TYPE = 'PRI' AND DEA_CDE_DEAL_STAT IN ('AGENT','CLOSE','TERM') "
            // just in case
            + "AND FAC_DTE_TERM_FAC IS NOT NULL " + "AND (getTodayDate()-FAC_DTE_TERM_FAC)<=45", nativeQuery = true)
    void addCommitmentShareTerminated(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT FPS_PID_DEAL, FPS_PID_FACILITY, FPS_CID_BUYER, 'N', FPS_AMT_BOOKING, 'Y', INTERFACE_ID "
            + "FROM VLS_FAC_PRT_SHR JOIN ACN_PERCEN_BASE_DATA ON FPS_PID_FACILITY=FACILITY_ID AND FPS_CID_SELLER=BWOE_OBR_OBLIGO "
            + "WHERE PARTICIPANT='N' AND HOST_BANK_IND='Y' AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void addSellerParticipants(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT DEA_PID_DEAL, FAC_PID_FACILITY, IDE_CID_BUYER, "
            + "CASE WHEN IDE_CID_BUYER IN ('(ACF374U', 'TQ38JVUR', '(ACF3758') THEN 'Y' ELSE 'N' END, "
            + "-IDE_AMT_INV_CLOSE, 'N', :interfaceId "
            + "FROM VLS_INV_DEAL JOIN VLS_DEAL ON IDE_PID_DEAL = DEA_PID_DEAL "
            + "JOIN VLS_FACILITY ON DEA_PID_DEAL = FAC_PID_DEAL "
            + "WHERE IDE_CDE_OBJ_STATE='CLSD' AND IDE_CDE_INV_TYPE = 'SELL' AND DEA_CDE_DEAL_STAT IN ('AGENT','CLOSE','TERM') "
            // just in case
            + "AND FAC_DTE_TERM_FAC IS NOT NULL " + "AND (getTodayDate()-FAC_DTE_TERM_FAC)<=45", nativeQuery = true)
    void addSellerParticipantsTerminated(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT FPS_PID_DEAL, FPS_PID_FACILITY, FPS_CID_SELLER, HOST_BANK_IND, -FPS_AMT_BOOKING, 'Y', INTERFACE_ID "
            + "FROM VLS_FAC_PRT_SHR JOIN ACN_PERCEN_BASE_DATA ON FPS_PID_FACILITY=FACILITY_ID AND FPS_CID_SELLER=BWOE_OBR_OBLIGO "
            + "WHERE PARTICIPANT='N' AND HOST_BANK_IND='Y' AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void subtractSellers(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT DEA_PID_DEAL, FAC_PID_FACILITY, IDE_CID_SELLER, "
            + "CASE WHEN IDE_CID_SELLER IN ('(ACF374U', 'TQ38JVUR', '(ACF3758') THEN 'Y' ELSE 'N' END, "
            + "-IDE_AMT_INV_CLOSE, 'N', :interfaceId "
            + "FROM VLS_INV_DEAL JOIN VLS_DEAL ON IDE_PID_DEAL = DEA_PID_DEAL "
            + "JOIN VLS_FACILITY ON DEA_PID_DEAL = FAC_PID_DEAL "
            + "WHERE IDE_CDE_OBJ_STATE='CLSD' AND IDE_CDE_INV_TYPE = 'SELL' "
            + "AND DEA_CDE_DEAL_STAT IN ('AGENT','CLOSE','TERM') "
            // just in case
            + "AND FAC_DTE_TERM_FAC IS NOT NULL " + "AND (getTodayDate()-FAC_DTE_TERM_FAC)<=45", nativeQuery = true)
    void subtractSellersTerminated(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT FPS_PID_DEAL, FPS_PID_FACILITY, FPS_CID_BUYER, HOST_BANK_IND, -FPS_AMT_BOOKING, 'Y', INTERFACE_ID "
            + "FROM VLS_FAC_PRT_SHR JOIN ACN_PERCEN_BASE_DATA ON FPS_PID_FACILITY=FACILITY_ID AND FPS_CID_BUYER=BWOE_OBR_OBLIGO "
            + "WHERE PARTICIPANT='N' AND HOST_BANK_IND='Y' AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void addBuyerParticipants(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT DEA_PID_DEAL, FAC_PID_FACILITY, IDE_CID_BUYER, "
            + "CASE WHEN IDE_CID_BUYER IN ('(ACF374U', 'TQ38JVUR', '(ACF3758') THEN 'Y' ELSE 'N' END, "
            + "IDE_AMT_INV_CLOSE, 'Y', :interfaceId "
            + "FROM VLS_INV_DEAL JOIN VLS_DEAL ON IDE_PID_DEAL = DEA_PID_DEAL "
            + "JOIN VLS_FACILITY ON DEA_PID_DEAL = FAC_PID_DEAL "
            + "WHERE IDE_CDE_OBJ_STATE='CLSD' AND IDE_CDE_TRANS_TYPE = 'BUY' AND DEA_CDE_DEAL_STAT IN ('AGENT','CLOSE','TERM') "
            // just in case
            + "AND FAC_DTE_TERM_FAC IS NOT NULL " + "AND (getTodayDate()-FAC_DTE_TERM_FAC)<=45", nativeQuery = true)
    void addBuyerParticipantsTerminated(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT FPS_PID_DEAL, FPS_PID_FACILITY, FPS_CID_SELLER, 'N', FPS_AMT_BOOKING, 'Y', INTERFACE_ID "
            + "FROM VLS_FAC_PRT_SHR JOIN ACN_PERCEN_BASE_DATA ON FPS_PID_FACILITY=FACILITY_ID AND FPS_CID_BUYER=BWOE_OBR_OBLIGO "
            + "WHERE PARTICIPANT='N' AND HOST_BANK_IND='Y' AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void subtractBuyers(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, FACILITY_ID, "
            + "BWOE_OBR_OBLIGO, HOST_BANK_IND, AMOUNT, PARTICIPANT, INTERFACE_ID) "
            + "SELECT DEA_PID_DEAL, FAC_PID_FACILITY, IDE_CID_SELLER, "
            + "CASE WHEN IDE_CID_SELLER IN ('(ACF374U', 'TQ38JVUR', '(ACF3758') THEN 'Y' ELSE 'N' END, "
            + "-IDE_AMT_INV_CLOSE, 'Y', :interfaceId "
            + "FROM VLS_INV_DEAL JOIN VLS_DEAL ON IDE_PID_DEAL = DEA_PID_DEAL "
            + "JOIN VLS_FACILITY ON DEA_PID_DEAL = FAC_PID_DEAL "
            + "WHERE IDE_CDE_OBJ_STATE='CLSD' AND IDE_CDE_TRANS_TYPE = 'BUY' AND DEA_CDE_DEAL_STAT IN ('AGENT','CLOSE','TERM') "
            // just in case
            + "AND FAC_DTE_TERM_FAC IS NOT NULL " + "AND (getTodayDate()-FAC_DTE_TERM_FAC)<=45", nativeQuery = true)
    void subtractBuyersTerminated(@Param("interfaceId") String interfaceId);

    /**
     * removes all data, only holds the specified deal id
     * 
     * @param dealId
     */
    @Modifying
    @Transactional
    @Query("DELETE FROM FlatFileBaseData ff WHERE ff.dealId!=:dealId AND ff.interfaceId=:interfaceId")
    void keepDealOnlyTest(@Param("dealId") String dealId, @Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM ACN_PERCEN_BASE_DATA WHERE INTERFACE_ID=:interfaceId", nativeQuery = true)
    void truncateBaseData(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE FLAT_FILE_FAC_BO_DATA", nativeQuery = true)
    void truncateFacBOData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE FLAT_FILE_OST_BO_DATA", nativeQuery = true)
    void truncateOstBOData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_COMMON_DATA", nativeQuery = true)
    void truncateCommonData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_FACILITY_DATA", nativeQuery = true)
    void truncateFacilityData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_SUBLIMIT_DATA", nativeQuery = true)
    void truncateSublimitData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_OUTSTANDING_DATA", nativeQuery = true)
    void truncateOutstandingData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_GENERAL_DATA", nativeQuery = true)
    void truncateGeneralData();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_MOST_RECENT_DATES", nativeQuery = true)
    void truncateMostRecentsDates();

    @Modifying
    @Transactional
    @Query(value = "TRUNCATE TABLE ACN_PERCEN_GL_ENTRY", nativeQuery = true)
    void truncateGLEntry();

    /**
     * Inserts new data with calculated amounts
     */
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, "
            + "SUBLIMIT_ID, OUTSTANDING_ID, HOST_BANK_IND, AMOUNT, ORDER_TYPE, INTERFACE_ID) "
            + "SELECT DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, SUBLIMIT_ID, "
            + "OUTSTANDING_ID, HOST_BANK_IND, SUM(AMOUNT), 2, INTERFACE_ID " + "FROM ACN_PERCEN_BASE_DATA "
            + "WHERE INTERFACE_ID=:interfaceId " + "GROUP BY INTERFACE_ID, DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, "
            + "SUBLIMIT_ID, OUTSTANDING_ID, HOST_BANK_IND ", nativeQuery = true)
    void calculateAmounts(@Param("interfaceId") String interfaceId);

    /**
     * Removing original data before percentages & amount zero
     */
    @Modifying
    @Transactional
    @Query("DELETE FROM FlatFileBaseData ff WHERE ff.interfaceId=:interfaceId AND ff.participant IS NOT NULL OR ff.amount=0")
    void removeUnnecesaryData(@Param("interfaceId") String interfaceId);

    @Transactional(readOnly = true)
    @Query("SELECT new com.bbvacompass.loans.liq.percentages.beans.entities.FlatFileBaseData("

            + "ff.dealId, ff.facilityId, SUM(ff.amount)" +

            ") FROM FlatFileBaseData ff WHERE ff.interfaceId=:interfaceId GROUP BY ff.facilityId, ff.dealId")
    Iterable<FlatFileBaseData> getSumPerFacilities(@Param("interfaceId") String interfaceId);

    @Transactional(readOnly = true)
    @Query("SELECT new com.bbvacompass.loans.liq.percentages.beans.entities.FlatFileBaseData("

            + "ff.bwoeObrObligo, ff.amount" +

            ") FROM FlatFileBaseData ff " + "WHERE ff.interfaceId=:interfaceId " + "AND ff.facilityId=:facilityId")
    List<FlatFileBaseData> getFacilitiesToCalculate(@Param("facilityId") String facilityId,
            @Param("interfaceId") String interfaceId);

    /**
     * 
     * @param facilityId
     * @param percentage
     */
    @Modifying
    @Transactional
    @Query("UPDATE FlatFileBaseData ff SET ff.percentage=:percentage " + "WHERE ff.interfaceId=:interfaceId "
            + "AND ff.facilityId=:facilityId AND ff.bwoeObrObligo=:lender")
    void calculatePercentage(@Param("facilityId") String facilityId, @Param("lender") String lender,
            @Param("percentage") BigDecimal percentage, @Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "UPDATE ACN_PERCEN_BASE_DATA tbl1 SET "
            + "PERCENTAGE=(AMOUNT*100)/(SELECT SUM(AMOUNT) FROM ACN_PERCEN_BASE_DATA tbl2 "
            + "WHERE tbl2.INTERFACE_ID=tbl1.INTERFACE_ID AND tbl2.FACILITY_ID=tbl1.FACILITY_ID) "
            + "WHERE INTERFACE_ID=:interfaceId", nativeQuery = true)
    void calculatePercentages(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional(readOnly = true)
    @Query("SELECT new com.bbvacompass.loans.liq.percentages.beans.entities.FlatFileBaseData("

            + "ff.facilityId, ff.bwoeObrObligo" +

            ") FROM FlatFileBaseData ff " + "WHERE ff.interfaceId=:interfaceId "
            + "GROUP BY ff.facilityId, ff.bwoeObrObligo HAVING SUM(ff.amount)<0")
    Iterable<FlatFileBaseData> getFacilitiesToRemove(@Param("interfaceId") String interfaceId);

    /**
     * The deal ?JCKJSAD in TST is returning a negative lender. All those cases
     * are removed
     * 
     * @param facilityId
     * @param lender
     */
    @Modifying
    @Transactional
    @Query("DELETE FROM FlatFileBaseData ff " + "WHERE ff.interfaceId=:interfaceId " + "AND ff.facilityId=:facilityId "
            + "AND ff.bwoeObrObligo=:lender")
    void removeFacilities(@Param("facilityId") String facilityId, @Param("lender") String lender,
            @Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query("DELETE FROM FlatFileBaseData ff WHERE ff.percentage=0 AND ff.interfaceId=:interfaceId")
    void removeZeroPercentages(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, "
            + "SUBLIMIT_ID, HOST_BANK_IND, AMOUNT, PERCENTAGE, ORDER_TYPE, INTERFACE_ID) "
            + "SELECT DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, FSB_PID_SUBLIMIT, "
            + "HOST_BANK_IND, AMOUNT, PERCENTAGE, 4, INTERFACE_ID "
            + "FROM ACN_PERCEN_BASE_DATA JOIN VLS_FAC_SUBLIMIT ON FACILITY_ID=FSB_PID_FACILITY "
            + "AND HOST_BANK_IND IS NOT NULL AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void addSublimits(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, BWOE_OBR_OBLIGO, "
            + "FACILITY_ID, PERCENTAGE, ORDER_TYPE, INTERFACE_ID) "
            + "SELECT :dealId, DBR_CID_CUST_ID, :facilityId, 100, 1, :interfaceId " + "FROM VLS_DEAL_BORROWER "
            + "WHERE DBR_PID_DEAL=:dealId AND DBR_IND_PRIM_BORR='Y'", nativeQuery = true)
    void addBorrowerFacility(@Param("dealId") String dealId, @Param("facilityId") String facilityId,
            @Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, BWOE_OBR_OBLIGO, "
            + "FACILITY_ID, SUBLIMIT_ID, PERCENTAGE, ORDER_TYPE, INTERFACE_ID) "
            + "SELECT DISTINCT DEAL_ID, DBR_CID_CUST_ID, FACILITY_ID, " + "FSB_PID_SUBLIMIT, 100, 3, INTERFACE_ID "
            + "FROM ACN_PERCEN_BASE_DATA "
            + "JOIN VLS_FAC_SUBLIMIT ON FACILITY_ID=FSB_PID_FACILITY AND HOST_BANK_IND IS NOT NULL "
            + "JOIN VLS_DEAL_BORROWER ON DBR_PID_DEAL=DEAL_ID AND DBR_IND_PRIM_BORR='Y' "
            + "WHERE INTERFACE_ID=:interfaceId", nativeQuery = true)
    void addBorrowerSublimits(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, "
            + "OUTSTANDING_ID, PERCENTAGE, ORDER_TYPE, INTERFACE_ID) "
            + "SELECT DISTINCT DEAL_ID, OST_CID_BORROWER, FACILITY_ID, " + "OST_RID_OUTSTANDNG, 100, 5, INTERFACE_ID "
            + "FROM ACN_PERCEN_BASE_DATA " + "JOIN VLS_OUTSTANDING ON OUTSTANDING_ID=OST_RID_OUTSTANDNG "
            + "WHERE INTERFACE_ID=:interfaceId", nativeQuery = true)
    void addBorrowerOutstanding(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ACN_PERCEN_BASE_DATA (DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, "
            + "OUTSTANDING_ID, HOST_BANK_IND, AMOUNT, PERCENTAGE, ORDER_TYPE, INTERFACE_ID) "
            + "SELECT DEAL_ID, BWOE_OBR_OBLIGO, FACILITY_ID, OST_RID_OUTSTANDNG, "
            + "HOST_BANK_IND, AMOUNT, PERCENTAGE, 6, INTERFACE_ID "
            + "FROM ACN_PERCEN_BASE_DATA JOIN VLS_OUTSTANDING ON FACILITY_ID=OST_PID_FACILITY AND SUBLIMIT_ID IS NULL "
            + "WHERE OST_CDE_OBJ_STATE NOT IN ('CNCLD','PEND') " + "AND OST_CDE_OUTSTD_TYP NOT IN ('ESCRD','NONLN') "
            + "AND HOST_BANK_IND IS NOT NULL " + "AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void addOutstandings(@Param("interfaceId") String interfaceId);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM ACN_PERCEN_BASE_DATA WHERE OUTSTANDING_ID IS NULL AND INTERFACE_ID=:interfaceId", nativeQuery = true)
    void removeFacilitiesForHeader(@Param("interfaceId") String interfaceId);

}

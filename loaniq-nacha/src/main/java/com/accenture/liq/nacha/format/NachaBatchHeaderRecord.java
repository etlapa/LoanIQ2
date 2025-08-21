package com.accenture.liq.nacha.format;

import com.accenture.liq.nacha.old_classes.FixedWidth;
import com.accenture.liq.nacha.old_classes.TrimType;

import lombok.Getter;

/**
 * Batch header record a.k.a. the five record.
 */
@Getter
@FixedWidth(offset = 0, width = 94, trimType = TrimType.NONE, numeric = false, date = false)
public class NachaBatchHeaderRecord implements Comparable<NachaBatchHeaderRecord> {

    private static final int COMPANY_NAME_MAX_LEN = 16;
    private static final String DEFAULT_COMPANY_ID = "L062001186";
    @FixedWidth(offset = 0, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String RECORD_TYPE_CODE = "5";
    @FixedWidth(offset = 1, width = 3, trimType = TrimType.NONE, numeric = false, date = false)
    final String SERVICE_CLASS_CODE = "200";
    @FixedWidth(offset = 4, width = COMPANY_NAME_MAX_LEN, trimType = TrimType.END, numeric = false, date = false)
    String companyName;
    @FixedWidth(offset = 20, width = 20, trimType = TrimType.NONE, numeric = false, date = false)
    final String COMPANY_DISCRETIONARY_DATA = "                    ";
    @FixedWidth(offset = 40, width = 10, trimType = TrimType.NONE, numeric = false, date = false)
    String companyId = DEFAULT_COMPANY_ID;
    @FixedWidth(offset = 50, width = 3, trimType = TrimType.END, numeric = false, date = false)
    final String STANDARD_ENTRY_CLASS_CODE = "CCD";
    @FixedWidth(offset = 53, width = 10, trimType = TrimType.NONE, numeric = false, date = false)
    final String COMPANY_ENTRY_DESCRIPTION = "LOAN TRANS";
    @FixedWidth(offset = 63, width = 6, trimType = TrimType.NONE, numeric = false, date = false)
    final String COMPANY_DESCRIPTIVE_DATE = "000000";
    @FixedWidth(offset = 69, width = 6, trimType = TrimType.NONE, numeric = false, date = false)
    String effectiveEntryDate;
    @FixedWidth(offset = 75, width = 3, trimType = TrimType.NONE, numeric = false, date = false)
    final String JULIAN_SETTLEMENT_DATE = "   ";
    @FixedWidth(offset = 78, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    String ORIGINATOR_STATUS_CODE = "1";
    @FixedWidth(offset = 79, width = 8, trimType = TrimType.NONE, numeric = false, date = false)
    final String ORIGINATING_DFI_ID = PEPConstants.DEFAULT_DFI_ID;
    @FixedWidth(offset = 87, width = 7, trimType = TrimType.NONE, numeric = true, date = false)
    String batchNumber;

    public NachaBatchHeaderRecord(String aCompanyName, String aCompanyId, String anEffEntryDate, String aBatchNumber) {
        this.companyName = aCompanyName;
        if (this.companyName.length() > COMPANY_NAME_MAX_LEN) {
            this.companyName = aCompanyName.substring(0, COMPANY_NAME_MAX_LEN);
        }
        this.companyId = (aCompanyId == null ? DEFAULT_COMPANY_ID : aCompanyId);
        this.effectiveEntryDate = anEffEntryDate;
        this.batchNumber = aBatchNumber;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((RECORD_TYPE_CODE == null) ? 0 : RECORD_TYPE_CODE.hashCode());
        result = prime * result + ((companyName == null) ? 0 : companyName.hashCode());
        result = prime * result + ((companyId == null) ? 0 : companyId.hashCode());
        result = prime * result + ((effectiveEntryDate == null) ? 0 : effectiveEntryDate.hashCode());
        result = prime * result + ((batchNumber == null) ? 0 : batchNumber.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof NachaBatchHeaderRecord)) {
            return false;
        }
        NachaBatchHeaderRecord other = (NachaBatchHeaderRecord) obj;
        if (RECORD_TYPE_CODE == null) {
            if (other.RECORD_TYPE_CODE != null) {
                return false;
            }
        }
        else if (!RECORD_TYPE_CODE.equals(other.RECORD_TYPE_CODE)) {
            return false;
        }
        if (companyName == null) {
            if (other.companyName != null) {
                return false;
            }
        }
        else if (!companyName.equals(other.companyName)) {
            return false;
        }
        if (companyId == null) {
            if (other.companyId != null) {
                return false;
            }
        }
        else if (!companyId.equals(other.companyId)) {
            return false;
        }
        if (effectiveEntryDate == null) {
            if (other.effectiveEntryDate != null) {
                return false;
            }
        }
        else if (!effectiveEntryDate.equals(other.effectiveEntryDate)) {
            return false;
        }
        if (batchNumber == null) {
            if (other.batchNumber != null) {
                return false;
            }
        }
        else if (!batchNumber.equals(other.batchNumber)) {
            return false;
        }
        return true;
    }

    @Override
    public int compareTo(NachaBatchHeaderRecord aBatchHeaderRec) {
        return this.batchNumber.compareTo(aBatchHeaderRec.getBatchNumber());
    }

    @Override
    public String toString() {
        StringBuilder theString = new StringBuilder(94);
        theString.append(RECORD_TYPE_CODE).append(SERVICE_CLASS_CODE);
        theString.append(companyName);
        theString.append(COMPANY_DISCRETIONARY_DATA);
        theString.append(companyId);
        theString.append(STANDARD_ENTRY_CLASS_CODE);
        theString.append(COMPANY_ENTRY_DESCRIPTION).append(COMPANY_DESCRIPTIVE_DATE);
        theString.append(effectiveEntryDate);
        theString.append(JULIAN_SETTLEMENT_DATE);
        theString.append(ORIGINATOR_STATUS_CODE).append(ORIGINATING_DFI_ID);
        theString.append(batchNumber);
        return theString.toString();
    }

}

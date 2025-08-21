package com.accenture.liq.nacha.format;

import com.accenture.liq.nacha.old_classes.FixedWidth;
import com.accenture.liq.nacha.old_classes.TrimType;

import lombok.Getter;

/**
 * Batch control record a.k.a. the eight record.
 */
@Getter
@FixedWidth(offset = 0, width = 94, trimType = TrimType.NONE, numeric = false, date = false)
public class NachaBatchControlRecord {

    private static final String DEFAULT_COMPANY_ID = "L062001186";
    @FixedWidth(offset = 0, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String RECORD_TYPE_CODE = "8";
    @FixedWidth(offset = 1, width = 3, trimType = TrimType.NONE, numeric = false, date = false)
    final String SERVICE_CLASS_CODE = "200";
    @FixedWidth(offset = 4, width = 6, trimType = TrimType.NONE, numeric = true, date = false)
    String entryAddendaCount;
    @FixedWidth(offset = 10, width = 10, trimType = TrimType.NONE, numeric = false, date = false)
    String entryHash;
    @FixedWidth(offset = 20, width = 12, trimType = TrimType.NONE, numeric = false, date = false)
    String totalDebitEntryDollarAmount;
    @FixedWidth(offset = 32, width = 12, trimType = TrimType.END, numeric = true, date = false)
    String totalCreditEntryDollarAmount;
    @FixedWidth(offset = 44, width = 10, trimType = TrimType.NONE, numeric = false, date = false)
    String companyId = DEFAULT_COMPANY_ID;
    @FixedWidth(offset = 54, width = 25, trimType = TrimType.NONE, numeric = false, date = false)
    final String RESERVED = "                         ";
    @FixedWidth(offset = 79, width = 8, trimType = TrimType.NONE, numeric = false, date = false)
    final String ORIGINATING_DFI_ID = "06200118";
    @FixedWidth(offset = 87, width = 7, trimType = TrimType.NONE, numeric = false, date = false)
    String batchNumber;

    public NachaBatchControlRecord(String anEntryAddendaCount, String anEntryHash, String aTotalDebitEntryDollarAmount,
            String aTotalCreditEntryDollarAmount, String aCompanyId, String aBatchNumber) {
        this.entryAddendaCount = anEntryAddendaCount;
        this.entryHash = anEntryHash;
        this.totalDebitEntryDollarAmount = aTotalDebitEntryDollarAmount;
        this.totalCreditEntryDollarAmount = aTotalCreditEntryDollarAmount;
        this.companyId = (aCompanyId == null ? DEFAULT_COMPANY_ID : aCompanyId);
        this.batchNumber = aBatchNumber;
    }

    @Override
    public String toString() {
        StringBuilder theString = new StringBuilder(94);
        theString.append(RECORD_TYPE_CODE).append(SERVICE_CLASS_CODE);
        theString.append(entryAddendaCount).append(entryHash);
        theString.append(totalDebitEntryDollarAmount).append(totalCreditEntryDollarAmount);
        theString.append(companyId);
        theString.append(RESERVED).append(ORIGINATING_DFI_ID);
        theString.append(batchNumber);
        return theString.toString();
    }

}

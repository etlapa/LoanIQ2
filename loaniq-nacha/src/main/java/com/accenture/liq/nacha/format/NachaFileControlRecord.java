package com.accenture.liq.nacha.format;

import com.accenture.liq.nacha.old_classes.FixedWidth;
import com.accenture.liq.nacha.old_classes.TrimType;

import lombok.Getter;

/**
 * File control record a.k.a. the nine record.
 */
@Getter
@FixedWidth(offset = 0, width = 94, trimType = TrimType.NONE, numeric = false, date = false)
public class NachaFileControlRecord {

    @FixedWidth(offset = 0, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String RECORD_TYPE_CODE = "9";
    @FixedWidth(offset = 1, width = 6, trimType = TrimType.END, numeric = true, date = false)
    String batchCount;
    @FixedWidth(offset = 7, width = 6, trimType = TrimType.END, numeric = true, date = false)
    String blockCount;
    @FixedWidth(offset = 13, width = 8, trimType = TrimType.NONE, numeric = true, date = false)
    String entryAddendaCount;
    @FixedWidth(offset = 21, width = 10, trimType = TrimType.NONE, numeric = true, date = false)
    String entryHash;
    @FixedWidth(offset = 31, width = 12, trimType = TrimType.END, numeric = true, date = false)
    String totalDebitEntryDollarAmt;
    @FixedWidth(offset = 43, width = 12, trimType = TrimType.END, numeric = true, date = false)
    String totalCreditEntryDollarAmt;
    @FixedWidth(offset = 55, width = 39, trimType = TrimType.NONE, numeric = false, date = false)
    final String RESERVED = "                                       ";
    private static final String FILLER_ROW = "9999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999999";
    private int fillerRows = 0;

    public void setBatchCount(String aBatchCount) {
        this.batchCount = aBatchCount;
    }

    public void setBlockCount(String aBlockCount) {
        this.blockCount = aBlockCount;
    }

    public void setEntryAddendaCount(String anEntryAddendaCount) {
        this.entryAddendaCount = anEntryAddendaCount;
    }

    public void setEntryHash(String anEntryHash) {
        this.entryHash = anEntryHash;
    }

    public void setTotalDebitEntryDollarAmt(String aTotalDebitEntryDollarAmt) {
        this.totalDebitEntryDollarAmt = aTotalDebitEntryDollarAmt;
    }

    public void setTotalCreditEntryDollarAmt(String aTotalCreditEntryDollarAmt) {
        this.totalCreditEntryDollarAmt = aTotalCreditEntryDollarAmt;
    }

    public void setFillerRows(int fillerRows) {
        this.fillerRows = fillerRows;
    }

    @Override
    public String toString() {
        StringBuilder theString = new StringBuilder(94);
        theString.append(RECORD_TYPE_CODE);
        theString.append(batchCount).append(blockCount);
        theString.append(entryAddendaCount).append(entryHash);
        theString.append(totalDebitEntryDollarAmt).append(totalCreditEntryDollarAmt);
        theString.append(RESERVED);
        if (fillerRows > 0) {
            for (int i = 0; i < fillerRows; i++) {
                theString.append("\n").append(FILLER_ROW);
            }
        }
        return theString.toString();
    }

}

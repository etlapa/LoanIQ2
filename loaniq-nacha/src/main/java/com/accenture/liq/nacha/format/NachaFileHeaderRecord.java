package com.accenture.liq.nacha.format;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.accenture.liq.nacha.old_classes.FixedWidth;
import com.accenture.liq.nacha.old_classes.TrimType;

import lombok.Getter;

/**
 * File header record a.k.a. the one record.
 */
@Getter
@FixedWidth(offset = 0, width = 94, trimType = TrimType.NONE, numeric = false, date = false)
public class NachaFileHeaderRecord {

    @FixedWidth(offset = 0, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String RECORD_TYPE_CODE = "1";
    @FixedWidth(offset = 1, width = 2, trimType = TrimType.NONE, numeric = false, date = false)
    final String PRIORITY_CODE = "01";
    @FixedWidth(offset = 3, width = 10, trimType = TrimType.NONE, numeric = false, date = false)
    final String IMMEDIATE_DESTINATION = " 062001186";
    @FixedWidth(offset = 13, width = 10, trimType = TrimType.NONE, numeric = false, date = false)
    final String IMMEDIATE_ORIGIN = "L062001186";
    @FixedWidth(offset = 23, width = 6, trimType = TrimType.END, numeric = true, date = false)
    String fileCreationDate = "      ";
    @FixedWidth(offset = 29, width = 4, trimType = TrimType.END, numeric = true, date = false)
    String fileCreationTime = "    ";
    @FixedWidth(offset = 33, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String FILE_ID_MODIFIER = "A";
    @FixedWidth(offset = 34, width = 3, trimType = TrimType.NONE, numeric = false, date = false)
    final String RECORD_SIZE = "094";
    @FixedWidth(offset = 37, width = 2, trimType = TrimType.NONE, numeric = false, date = false)
    final String BLOCKING_FACTOR = "10";
    @FixedWidth(offset = 39, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String FORMAT_CODE = "1";
    @FixedWidth(offset = 40, width = 23, trimType = TrimType.NONE, numeric = false, date = false)
    final String IMMEDIATE_DESTINATION_NAME = "COMPASS BANK - ALABAMA ";
    @FixedWidth(offset = 63, width = 23, trimType = TrimType.NONE, numeric = false, date = false)
    final String IMMEDIATE_ORIGIN_NAME = "COMPASS BANK - ALABAMA ";
    @FixedWidth(offset = 86, width = 8, trimType = TrimType.NONE, numeric = false, date = false)
    final String REFERENCE_CODE = "        ";

    public NachaFileHeaderRecord(String creationDate) {
        this.fileCreationDate = LocalDate.parse(creationDate, DateTimeFormatter.ofPattern("yyyyMMdd"))
                .format(DateTimeFormatter.ofPattern("yyMMdd")).toString();
        this.fileCreationTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HHmm")).toString();
    }

    @Override
    public String toString() {
        StringBuilder theString = new StringBuilder(94);
        theString.append(RECORD_TYPE_CODE).append(PRIORITY_CODE);
        theString.append(IMMEDIATE_DESTINATION).append(IMMEDIATE_ORIGIN);
        theString.append(fileCreationDate).append(fileCreationTime);
        theString.append(FILE_ID_MODIFIER).append(RECORD_SIZE);
        theString.append(BLOCKING_FACTOR).append(FORMAT_CODE);
        theString.append(IMMEDIATE_DESTINATION_NAME).append(IMMEDIATE_ORIGIN_NAME);
        theString.append(REFERENCE_CODE);
        return theString.toString();
    }

}

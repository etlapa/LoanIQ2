package com.accenture.liq.nacha.format;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.accenture.liq.nacha.utils.LeftStringPadding;

public class NachaFileRecord {

    NachaFileHeaderRecord theOneRecord;
    Map<String, List<NachaBatchRecord>> theBatchRecordsPerOwningBranch = new HashMap<>();
    NachaFileControlRecord theNineRecord = new NachaFileControlRecord();
    int tracenumber = 0;

    /**
     * Creates the NachaFileHeaderRecord using the date. 
     * @param aCurBusDate
     */
    public void setCurBusinessDate(String aCurBusDate) {
        theOneRecord = new NachaFileHeaderRecord(aCurBusDate);
    }

    public void setFileControlRecord(NachaFileControlRecord theRecord){
        this.theNineRecord = theRecord;
    }

    public void addBatchRecords(String owningBranch, List<NachaBatchRecord> theBatch){
        if(theBatch!=null){
            this.theBatchRecordsPerOwningBranch.put(owningBranch, theBatch);
        }
    }

    public List<NachaBatchRecord> getBatchForBranch(String owningBranch){
        return this.theBatchRecordsPerOwningBranch.get(owningBranch);
    }

    public List<String> getDataToWrite() {
        List<String> theData = new ArrayList<>();
        theData.add(theOneRecord.toString());
        for(Map.Entry<String,List<NachaBatchRecord>> curEntry: theBatchRecordsPerOwningBranch.entrySet()){
            List<NachaBatchRecord> rows = new ArrayList<>();
            rows.addAll(curEntry.getValue());
            Collections.sort(rows, Comparator.comparingInt(NachaBatchRecord::getBatchNumber));
            for(NachaBatchRecord curRow: rows){
                theData.add(curRow.getBatchHeaderRecord().toString());
                List<NachaEntryDetailRecord> aList = curRow.getEntryDetailRecords();
                Collections.sort(aList, Comparator.comparingInt(NachaEntryDetailRecord::getTraceNumber));
                for(NachaEntryDetailRecord curDetail: aList){
                    tracenumber++;
                    String aTraceNumber = new LeftStringPadding().padZeros(String.valueOf(tracenumber), 7);
                    curDetail.setTraceNumber(aTraceNumber);
                    theData.add(curDetail.toString());
                }
                theData.add(curRow.getBatchControlRecord().toString());
            }
        }
        theData.add(theNineRecord.toString());
        return theData;
    }

}

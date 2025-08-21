package com.accenture.liq.nacha.format;

import java.util.ArrayList;
import java.util.List;

public class NachaBatchRecord{

    private NachaBatchHeaderRecord theFiveRecord;
    private List<NachaEntryDetailRecord> theSixRecordSet = new ArrayList<>();
    private NachaBatchControlRecord theEightRecord;
    public int batchNumber = -1;
    public NachaBatchHeaderRecord getBatchHeaderRecord() {
        return theFiveRecord;
    }

    public void setBatchHeaderRecord(NachaBatchHeaderRecord theBatchHeaderRecord) {
        this.theFiveRecord = theBatchHeaderRecord;
    }

    public List<NachaEntryDetailRecord> getEntryDetailRecords() {
        return theSixRecordSet;
    }

    public void setEntryDetailRecords(List<NachaEntryDetailRecord> theNachaEntryDetailRecords) {
        this.theSixRecordSet = theNachaEntryDetailRecords;
    }

    public NachaBatchControlRecord getBatchControlRecord() {
        return theEightRecord;
    }

    public void setBatchControlRecord(NachaBatchControlRecord theBatchControlRecord) {
        this.theEightRecord = theBatchControlRecord;
    }

    public int getBatchNumber(){
        if(batchNumber<0){
            batchNumber = Integer.parseInt(theFiveRecord.getBatchNumber());
        }
        return batchNumber;
    }

    public void addNachaEntryDetailRecord(NachaEntryDetailRecord aRecord){
        this.theSixRecordSet.add(aRecord);
    }

    public void addEntryDetailRecords(List<NachaEntryDetailRecord> detailRecordsForBranch) {
        if(detailRecordsForBranch!=null){
            theSixRecordSet.addAll(detailRecordsForBranch);
        }
    }

}

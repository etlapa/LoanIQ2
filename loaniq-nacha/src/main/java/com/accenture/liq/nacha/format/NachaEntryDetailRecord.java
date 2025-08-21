package com.accenture.liq.nacha.format;

import com.accenture.liq.nacha.enums.AccountType;
import com.accenture.liq.nacha.old_classes.FixedWidth;
import com.accenture.liq.nacha.old_classes.TrimType;

import lombok.Getter;

/**
 * Entry detail record a.k.a. the six record.
 * TODO Finish optional addendum (seven) record
 */
@Getter
@FixedWidth(offset = 0, width = 94, trimType = TrimType.NONE, numeric = false, date = false)
public class NachaEntryDetailRecord {

    private static final int NAME_MAX_LEN = 22;
    @FixedWidth(offset = 0, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
    final String RECORD_TYPE_CODE = "6";
    @FixedWidth(offset = 1, width = 2, trimType = TrimType.NONE, numeric = false, date = false)
    final String TRANSACTION_CODE = "27";
    @FixedWidth(offset = 3, width = 8, trimType = TrimType.NONE, numeric = true, date = false)
    String receivingDfiId;
    @FixedWidth(offset = 11, width = 1, trimType = TrimType.NONE, numeric = true, date = false)
    String checkDigit;
    @FixedWidth(offset = 12, width = 17, trimType = TrimType.NONE, numeric = false, date = false)
    String dfiAccountNumber;
    @FixedWidth(offset = 29, width = 10, trimType = TrimType.NONE, numeric = true, date = false)
    String amount;
    @FixedWidth(offset = 39, width = 15, trimType = TrimType.NONE, numeric = false, date = false)
    String idNumber;
    @FixedWidth(offset = 54, width = NAME_MAX_LEN, trimType = TrimType.NONE, numeric = false, date = false)
    String receivingName;
    @FixedWidth(offset = 76, width = 2, trimType = TrimType.NONE, numeric = false, date = false)
    final String DISCRETIONARY_DATA = "  ";
    @FixedWidth(offset = 78, width = 1, trimType = TrimType.NONE, numeric = true, date = false)
    int addendumRecordIndicator = 0;// 0 or 1. Set to 1 if addendum included.
    @FixedWidth(offset = 79, width = 8, trimType = TrimType.NONE, numeric = false, date = false)
    String TRACE_NUMBER_PREFIX = "06200118";
    @FixedWidth(offset = 87, width = 7, trimType = TrimType.NONE, numeric = false, date = false)
    String traceNumber = "0000000";
    public int theTraceNumber = -1;

    private String id;
    private AccountType type;

    public void setId(String id) {
        this.id = id;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    private NachaAddendumRecord addendumRecord;// TODO Implement later

    public void setReceivingDfiId(String aReceivingDfiId) {
        this.receivingDfiId = aReceivingDfiId;
    }

    public void setCheckDigit(String aCheckDigit) {
        this.checkDigit = aCheckDigit;
    }

    public void setDfiAccountNumber(String aDfiAccountNumber) {
        this.dfiAccountNumber = aDfiAccountNumber;
    }

    public void setAmount(String anAmount) {
        this.amount = anAmount;
    }

    public void setIdNumber(String anIdNumber) {
        this.idNumber = anIdNumber;
    }

    public int getTraceNumber() {
        if (theTraceNumber < 0) {
            theTraceNumber = Integer.parseInt(traceNumber);
        }
        return theTraceNumber;
    }

    public void setReceivingName(String aReceivingName) {
        this.receivingName = aReceivingName;
        if (this.receivingName.length() > NAME_MAX_LEN) {
            this.receivingName = aReceivingName.substring(0, NAME_MAX_LEN);
        }
    }

    public void setTraceNumber(String aTraceNumber) {
        this.traceNumber = aTraceNumber;
    }

    /**
     * @param anAddendumRecordIndicator
     */
    public void setAddendumRecordIndicator(int anAddendumRecordIndicator) {
        this.addendumRecordIndicator = anAddendumRecordIndicator;
    }

    @Override
    public String toString() {
        StringBuilder theString = new StringBuilder(94);
        theString.append(RECORD_TYPE_CODE).append(TRANSACTION_CODE);
        theString.append(receivingDfiId).append(checkDigit);
        theString.append(dfiAccountNumber).append(amount);
        theString.append(idNumber).append(receivingName);
        theString.append(DISCRETIONARY_DATA);
        theString.append(addendumRecordIndicator);
        theString.append(TRACE_NUMBER_PREFIX);
        theString.append(traceNumber);
        return theString.toString();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((DISCRETIONARY_DATA == null) ? 0 : DISCRETIONARY_DATA.hashCode());
        result = prime * result + ((RECORD_TYPE_CODE == null) ? 0 : RECORD_TYPE_CODE.hashCode());
        result = prime * result + ((TRANSACTION_CODE == null) ? 0 : TRANSACTION_CODE.hashCode());
        result = prime * result + ((addendumRecord == null) ? 0 : addendumRecord.hashCode());
        result = prime * result + addendumRecordIndicator;
        result = prime * result + ((amount == null) ? 0 : amount.hashCode());
        result = prime * result + ((checkDigit == null) ? 0 : checkDigit.hashCode());
        result = prime * result + ((dfiAccountNumber == null) ? 0 : dfiAccountNumber.hashCode());
        result = prime * result + ((idNumber == null) ? 0 : idNumber.hashCode());
        result = prime * result + ((receivingName == null) ? 0 : receivingName.hashCode());
        result = prime * result + ((receivingDfiId == null) ? 0 : receivingDfiId.hashCode());
        result = prime * result + ((TRACE_NUMBER_PREFIX == null) ? 0 : TRACE_NUMBER_PREFIX.hashCode());
        result = prime * result + ((traceNumber == null) ? 0 : traceNumber.hashCode());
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
        if (!(obj instanceof NachaEntryDetailRecord)) {
            return false;
        }
        NachaEntryDetailRecord other = (NachaEntryDetailRecord) obj;
        if (DISCRETIONARY_DATA == null) {
            if (other.DISCRETIONARY_DATA != null) {
                return false;
            }
        }
        else if (!DISCRETIONARY_DATA.equals(other.DISCRETIONARY_DATA)) {
            return false;
        }
        if (RECORD_TYPE_CODE == null) {
            if (other.RECORD_TYPE_CODE != null) {
                return false;
            }
        }
        else if (!RECORD_TYPE_CODE.equals(other.RECORD_TYPE_CODE)) {
            return false;
        }
        if (TRANSACTION_CODE == null) {
            if (other.TRANSACTION_CODE != null) {
                return false;
            }
        }
        else if (!TRANSACTION_CODE.equals(other.TRANSACTION_CODE)) {
            return false;
        }
        if (addendumRecord == null) {
            if (other.addendumRecord != null) {
                return false;
            }
        }
        else if (!addendumRecord.equals(other.addendumRecord)) {
            return false;
        }
        if (addendumRecordIndicator != other.addendumRecordIndicator) {
            return false;
        }
        if (amount == null) {
            if (other.amount != null) {
                return false;
            }
        }
        else if (!amount.equals(other.amount)) {
            return false;
        }
        if (checkDigit == null) {
            if (other.checkDigit != null) {
                return false;
            }
        }
        else if (!checkDigit.equals(other.checkDigit)) {
            return false;
        }
        if (dfiAccountNumber == null) {
            if (other.dfiAccountNumber != null) {
                return false;
            }
        }
        else if (!dfiAccountNumber.equals(other.dfiAccountNumber)) {
            return false;
        }
        if (idNumber == null) {
            if (other.idNumber != null) {
                return false;
            }
        }
        else if (!idNumber.equals(other.idNumber)) {
            return false;
        }
        if (receivingName == null) {
            if (other.receivingName != null) {
                return false;
            }
        }
        else if (!receivingName.equals(other.receivingName)) {
            return false;
        }
        if (receivingDfiId == null) {
            if (other.receivingDfiId != null) {
                return false;
            }
        }
        else if (!receivingDfiId.equals(other.receivingDfiId)) {
            return false;
        }
        if (traceNumber == null) {
            if (other.traceNumber != null) {
                return false;
            }
        }
        else if (!traceNumber.equals(other.traceNumber)) {
            return false;
        }
        return true;
    }

    /**
     * TODO Not yet implemented
     * Addendum record a.k.a. the seven record. Optional per
     * NachaEntryDetailRecord
     */
    @FixedWidth(offset = 0, width = 94, trimType = TrimType.NONE, numeric = false, date = false)
    class NachaAddendumRecord {

        @FixedWidth(offset = 0, width = 1, trimType = TrimType.NONE, numeric = false, date = false)
        final String RECORD_TYPE_CODE = "7";
        @FixedWidth(offset = 1, width = 2, trimType = TrimType.NONE, numeric = false, date = false)
        final String ADDENDUM_TYPE_CODE = "05";
        @FixedWidth(offset = 3, width = 80, trimType = TrimType.NONE, numeric = false, date = false)
        String paymentRelatedInformation;
        @FixedWidth(offset = 83, width = 4, trimType = TrimType.NONE, numeric = false, date = false)
        String addendumSequenceNumber;
        @FixedWidth(offset = 87, width = 7, trimType = TrimType.NONE, numeric = false, date = false)
        String entryDetailSequenceNumber;// Last seven of the traceNumber from
                                         // six record

        public void setPaymentRelatedInformation(String aPaymentRelatedInformation) {
            this.paymentRelatedInformation = aPaymentRelatedInformation;
        }

        public void setAddendumSequenceNumber(String anAddendumSequenceNumber) {
            this.addendumSequenceNumber = anAddendumSequenceNumber;
        }

        public void setEentryDetailSequenceNumber(String anEntryDetailSequenceNumber) {
            this.entryDetailSequenceNumber = anEntryDetailSequenceNumber;
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + getOuterType().hashCode();
            result = prime * result + ((ADDENDUM_TYPE_CODE == null) ? 0 : ADDENDUM_TYPE_CODE.hashCode());
            result = prime * result + ((RECORD_TYPE_CODE == null) ? 0 : RECORD_TYPE_CODE.hashCode());
            result = prime * result + ((addendumSequenceNumber == null) ? 0 : addendumSequenceNumber.hashCode());
            result = prime * result + ((entryDetailSequenceNumber == null) ? 0 : entryDetailSequenceNumber.hashCode());
            result = prime * result + ((paymentRelatedInformation == null) ? 0 : paymentRelatedInformation.hashCode());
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
            if (!(obj instanceof NachaAddendumRecord)) {
                return false;
            }
            NachaAddendumRecord other = (NachaAddendumRecord) obj;
            if (!getOuterType().equals(other.getOuterType())) {
                return false;
            }
            if (ADDENDUM_TYPE_CODE == null) {
                if (other.ADDENDUM_TYPE_CODE != null) {
                    return false;
                }
            }
            else if (!ADDENDUM_TYPE_CODE.equals(other.ADDENDUM_TYPE_CODE)) {
                return false;
            }
            if (RECORD_TYPE_CODE == null) {
                if (other.RECORD_TYPE_CODE != null) {
                    return false;
                }
            }
            else if (!RECORD_TYPE_CODE.equals(other.RECORD_TYPE_CODE)) {
                return false;
            }
            if (addendumSequenceNumber == null) {
                if (other.addendumSequenceNumber != null) {
                    return false;
                }
            }
            else if (!addendumSequenceNumber.equals(other.addendumSequenceNumber)) {
                return false;
            }
            if (entryDetailSequenceNumber == null) {
                if (other.entryDetailSequenceNumber != null) {
                    return false;
                }
            }
            else if (!entryDetailSequenceNumber.equals(other.entryDetailSequenceNumber)) {
                return false;
            }
            if (paymentRelatedInformation == null) {
                if (other.paymentRelatedInformation != null) {
                    return false;
                }
            }
            else if (!paymentRelatedInformation.equals(other.paymentRelatedInformation)) {
                return false;
            }
            return true;
        }

        private NachaEntryDetailRecord getOuterType() {
            return NachaEntryDetailRecord.this;
        }

    }

}

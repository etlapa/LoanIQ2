package com.accenture.liq.ws.enums;

public enum CustomerEnum {
	ID("customerId"),
	XID("customerXid"),
	FULL_NAME("fullName"),
	SHORT_NAME("shortName"),
	STATUS("status");
	
	private String columnName;
	
	private CustomerEnum(String columnName){
		this.columnName = columnName;
	}
	public String getColumnName(){
		return columnName;
	}
}

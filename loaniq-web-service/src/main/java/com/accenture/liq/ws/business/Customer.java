package com.accenture.liq.ws.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accenture.liq.customers.CustomerDetails;
import com.accenture.liq.utils.LoanIQScriptLoader;
import com.accenture.liq.utils.LoanIQService;
import com.accenture.liq.utils.XMLWrapper;
import com.accenture.liq.ws.enums.CustomerEnum;

@Component
public class Customer {
	private static final String GET_CUSTOMER = "getCustomer";
	
	@Autowired
	private LoanIQScriptLoader scriptLoader;
	
	@Autowired
	private LoanIQService service;
	
	public CustomerDetails findCustomer(String xid){

		String xQuery = scriptLoader.getScriptByName(GET_CUSTOMER, xid);
		XMLWrapper response = service.getXmlResponse(xQuery);
		CustomerDetails customerDetails = new CustomerDetails();
		
		if(response!=null&&response.isSuccessResponse()){
			String id = response.getSingleValue(CustomerEnum.ID.getColumnName());
			String fullName = response.getSingleValue(CustomerEnum.FULL_NAME.getColumnName());
			String shortName = response.getSingleValue(CustomerEnum.SHORT_NAME.getColumnName());
			String status = response.getSingleValue(CustomerEnum.STATUS.getColumnName());
			
			customerDetails.setXid(xid);
			customerDetails.setId(id);
			customerDetails.setFullName(fullName);
			customerDetails.setShortName(shortName);
			customerDetails.setStatus(status);
		}
		
		return customerDetails;
	}
}

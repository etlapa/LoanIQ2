package com.accenture.liq.ws.endpoints;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.accenture.liq.customers.CustomerDetails;
import com.accenture.liq.customers.GetCustomerDetailsRequest;
import com.accenture.liq.customers.GetCustomerDetailsResponse;
import com.accenture.liq.ws.business.Customer;

@Endpoint
public class CustomerDetailsEndpoint {

	@Autowired
	private Customer customer;
	
	@PayloadRoot(namespace = "http://liq.accenture.com/customers", localPart = "GetCustomerDetailsRequest")
	@ResponsePayload
	public GetCustomerDetailsResponse processCustomerDetailsRequest(@RequestPayload GetCustomerDetailsRequest request) {
		GetCustomerDetailsResponse response = new GetCustomerDetailsResponse();

		String xid = request.getXid();
		
		CustomerDetails customerDetails = customer.findCustomer(xid);

		response.setCustomerDetails(customerDetails);

		return response;
	}
}

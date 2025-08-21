declare function getCustomer(){
    <liqInfo>

	{for $cus in /Customer[LIQ.XQS.EQUAL(@externalId,"%s")] return
		<customerId>{$cus/cus/id}</customerId>
		<customerXid>{$cus/cus/externalId}</customerXid>
		<fullName>{$cus/cus/fullname}</fullName>
		<shortName>{$cus/cus/name}</shortName>
		<status>{$cus/cus/customerStatus}</status>
	}

    </liqInfo>
};

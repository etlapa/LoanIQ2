declare function GET_INVOICE(){
<liqInfo>

	{LIQ.XQ.UTIL.SET("aliasId", "%s")}

	{for $o in /Outstanding[LIQ.XQS.EQUAL(@alias, $aliasId)]/BillObjectAssociation/PersistentBill return 
	<row>
		<id>{$o/ost/id}</id>
		<billTextHeaderId>{$o/boa/billTextHeaderId}</billTextHeaderId>	
		<dateDue>{$o/bth/dateDue}</dateDue>
		<invoiceId>{$o/bth/invoiceId}</invoiceId>
		{LIQ.XQ.UTIL.LET("interestAmount")}
		{LIQ.XQ.UTIL.SET("interestAmount", $o/bth/interestDueAmount)}
		<interestDueAmount>{$interestAmount}</interestDueAmount>
		{LIQ.XQ.UTIL.LET("feesAmount")}
		{LIQ.XQ.UTIL.SET("feesAmount", $o/bth/feesDueAmount)}
		<feesDueAmount>{$feesAmount}</feesDueAmount>
		{LIQ.XQ.UTIL.LET("pincipalAmount")}
		{LIQ.XQ.UTIL.SET("principalAmount", $o/bth/principalDueAmount)}
		<principalDueAmount>{$principalAmount}</principalDueAmount>
		{LIQ.XQ.UTIL.LET("criId")}
		{LIQ.XQ.UTIL.SET("criId", LIQ.XQ.IFTRUE(LIQ.XQS.GREATERTHAN($interestAmount, 0), $o/bth/interestRemInstrId, LIQ.XQ.IFTRUE(LIQ.XQS.GREATERTHAN($feesAmount, 0), $o/bth/feesRemInstrId, $o/bth/principalRemInstrId)))}
		<criId>{$criId}</criId>
		<interestRemInstrId>{$o/bth/interestRemInstrId}</interestRemInstrId>
		<feesRemInstrId>{$o/bth/feesRemInstrId}</feesRemInstrId>
		<principalRemInstrId>{$o/bth/principalRemInstrId}</principalRemInstrId>
		{LIQ.XQ.UTIL.LET("remInstr")}
		{LIQ.XQ.UTIL.SET("remInstr", LIQ.BO.GetBOByRID("RemittanceInstructions", $criId))}
		<remittanceInstructions>{$remInstr/description}</remittanceInstructions>
		<invoiceType>OST</invoiceType>
	</row>
	}

	{for $o in /Facility[LIQ.XQS.EQUAL(@controlNumber, $aliasId)] return 
	<row>
		<id>{$o/fac/id}</id>
		{LIQ.XQ.UTIL.SET("facilityId", $o/fac/id)}
		{for $o in /BillObjectAssociation[LIQ.XQS.EQUAL(@billObjectId, $facilityId)]/PersistentBill return 
			<billTextHeaderId>{$o/boa/billTextHeaderId}</billTextHeaderId>
			<dateDue>{$o/bth/dateDue}</dateDue>
			<invoiceId>{$o/bth/invoiceId}</invoiceId>
			{LIQ.XQ.UTIL.LET("interestAmount")}
			{LIQ.XQ.UTIL.SET("interestAmount", $o/bth/interestDueAmount)}
			<interestDueAmount>{$interestAmount}</interestDueAmount>
			{LIQ.XQ.UTIL.LET("feesAmount")}
			{LIQ.XQ.UTIL.SET("feesAmount", $o/bth/feesDueAmount)}
			<feesDueAmount>{$feesAmount}</feesDueAmount>
			{LIQ.XQ.UTIL.LET("pincipalAmount")}
			{LIQ.XQ.UTIL.SET("principalAmount", $o/bth/principalDueAmount)}
			<principalDueAmount>{$principalAmount}</principalDueAmount>
			{LIQ.XQ.UTIL.LET("criId")}
			{LIQ.XQ.UTIL.SET("criId", LIQ.XQ.IFTRUE(LIQ.XQS.GREATERTHAN($interestAmount, 0), $o/bth/interestRemInstrId, LIQ.XQ.IFTRUE(LIQ.XQS.GREATERTHAN($feesAmount, 0), $o/bth/feesRemInstrId, $o/bth/principalRemInstrId)))}
			<criId>{$criId}</criId>
			<interestRemInstrId>{$o/bth/interestRemInstrId}</interestRemInstrId>
			<feesRemInstrId>{$o/bth/feesRemInstrId}</feesRemInstrId>
			<principalRemInstrId>{$o/bth/principalRemInstrId}</principalRemInstrId>
			{LIQ.XQ.UTIL.LET("remInstr")}
			{LIQ.XQ.UTIL.SET("remInstr", LIQ.BO.GetBOByRID("RemittanceInstructions", $criId))}
			<remittanceInstructions>{$remInstr/description}</remittanceInstructions>
			<invoiceType>FAC</invoiceType>
		}
	</row>
	}

	{for $o in /Deal[LIQ.XQS.EQUAL(@trackingNumber, $aliasId)]/BillObjectAssociation/PersistentBill return 
	<row>
		<id>{$o/dea/id}</id>
		<billTextHeaderId>{$o/boa/billTextHeaderId}</billTextHeaderId>
		<dateDue>{$o/bth/dateDue}</dateDue>
		<invoiceId>{$o/bth/invoiceId}</invoiceId>

		{LIQ.XQ.UTIL.LET("interestAmount")}
		{LIQ.XQ.UTIL.SET("interestAmount", $o/bth/interestDueAmount)}
		<interestDueAmount>{$interestAmount}</interestDueAmount>
		{LIQ.XQ.UTIL.LET("feesAmount")}
		{LIQ.XQ.UTIL.SET("feesAmount", $o/bth/feesDueAmount)}
		<feesDueAmount>{$feesAmount}</feesDueAmount>
		{LIQ.XQ.UTIL.LET("pincipalAmount")}
		{LIQ.XQ.UTIL.SET("principalAmount", $o/bth/principalDueAmount)}
		<principalDueAmount>{$principalAmount}</principalDueAmount>
		{LIQ.XQ.UTIL.LET("criId")}
		{LIQ.XQ.UTIL.SET("criId", LIQ.XQ.IFTRUE(LIQ.XQS.GREATERTHAN($interestAmount, 0), $o/bth/interestRemInstrId, LIQ.XQ.IFTRUE(LIQ.XQS.GREATERTHAN($feesAmount, 0), $o/bth/feesRemInstrId, $o/bth/principalRemInstrId)))}
		<criId>{$criId}</criId>
		<interestRemInstrId>{$o/bth/interestRemInstrId}</interestRemInstrId>
		<feesRemInstrId>{$o/bth/feesRemInstrId}</feesRemInstrId>
		<principalRemInstrId>{$o/bth/principalRemInstrId}</principalRemInstrId>
		{LIQ.XQ.UTIL.LET("remInstr")}
		{LIQ.XQ.UTIL.SET("remInstr", LIQ.BO.GetBOByRID("RemittanceInstructions", $criId))}
		<remittanceInstructions>{$remInstr/description}</remittanceInstructions>
		<invoiceType>DEA</invoiceType>
	</row>
	}

</liqInfo>
};

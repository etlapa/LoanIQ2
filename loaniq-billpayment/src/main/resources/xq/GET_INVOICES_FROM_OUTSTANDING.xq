declare function LIQ.XQ.EM.EVO.GET_INVOICE_FROM_OUTSTANDING(){
<liqInfo>
{for $o in /Outstanding[LIQ.XQS.EQUAL(@alias, "%s")]/BillObjectAssociation/PersistentBill return 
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
			
}
</liqInfo>
};


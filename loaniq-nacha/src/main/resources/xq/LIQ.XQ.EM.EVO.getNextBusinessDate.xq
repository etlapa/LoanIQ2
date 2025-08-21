declare function getNextBusinessDate(){ 
	<liqInfo> 
		{for $o in /Environment[LIQ.XQS.EQUAL(@name, "Next Business Date")][LIQ.XQS.EQUAL(@environmentClass,"ZUSCS")]
		return
			<nextBusinessDate>{LIQ.XQ.FORMAT_DATE("%Y%m%d",LIQ.BO.STRING_TO_DATE($o/env/textValue))}</nextBusinessDate>
		}
	</liqInfo>
};

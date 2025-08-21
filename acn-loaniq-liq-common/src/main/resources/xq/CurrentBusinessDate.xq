declare function CurrentBusinessDate(){
<liqInfo>
	{for $env in /Environment[LIQ.XQS.EQUAL(@name,"Current Business Date")][LIQ.XQS.EQUAL(@environmentClass,"ZUSCS")] return
		<CurrentBusinessDate>{LIQ.XQ.FORMAT_DATE("%Y-%m-%d",LIQ.BO.STRING_TO_DATE($env/env/textValue))}</CurrentBusinessDate>
	}
</liqInfo> 
};

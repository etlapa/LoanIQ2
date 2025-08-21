declare function CROSS_CURRENCY(){
<liqInfo>
	{for $CrossCurr in /CrossCurrency[LIQ.XQS.EQUAL(@fundingDesk,"USA")][LIQ.XQS.EQUAL(@currency,"%s")] return
		<rate>{$CrossCurr/crc/rate}</rate>
	}
</liqInfo>
};

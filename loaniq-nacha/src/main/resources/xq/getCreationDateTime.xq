declare function getCreationDateTime(){ 
    <liqInfo> 
        {for $o in /Environment[LIQ.XQS.EQUAL(@name, "Current Business Date")][LIQ.XQS.EQUAL(@environmentClass,"ZUSCS")]
        return
            <currentBusinessDate>{LIQ.XQ.FORMAT_DATE("%Y%m%d",LIQ.BO.STRING_TO_DATE($o/env/textValue))}</currentBusinessDate>
        }
    </liqInfo>
};

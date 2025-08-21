declare function getCompanyName(){ 
    <liqInfo> 
        {for $brn in /BranchCode[LIQ.XQS.EQUAL(@code, "%s")]
        return
            <companyName>{$brn/description}</companyName>
        }
    </liqInfo>
};

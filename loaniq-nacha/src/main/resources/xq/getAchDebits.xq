declare function getAchDebits(){
    <liqInfo>
    {for $o in /LiqMNOutgoingAutomatedClearingHouse[LIQ.XQS.EQUAL(@accountingOperation, "DR")][LIQ.XQS.EQUAL(@queueStatus, "PEND")]
    return
        {for $ach in LIQ.BO.GetBOByRID("LiqMNOutgoingAutomatedClearingHouse", $o/ach/id) 
        return
            <achRecord>
                <id>{$ach/id}</id>
                <ddaAccountId>{$ach/ddaAccountId}</ddaAccountId>
                <recDfiId>{LIQ.XQ.STRING.SUBSTR($ach/abaNumber, 1, 8)}</recDfiId>
                <checkDigit>{LIQ.XQ.STRING.LAST($ach/abaNumber, 1)}</checkDigit>
                <amount>{$ach/amount}</amount>
                <transactionDescription>{$ach/transactionDescription}</transactionDescription>
                <owningBranch>{$ach/owningBranch}</owningBranch>
                <servicingGroupId>{$ach/servicingGroupId}</servicingGroupId>
                <currency>{$ach/currency}</currency>
				{for $fac in LIQ.BO.GetBOByRID("Facility", $ach/facilityId) return 
					{for $oea in $fac/objectExtensionBehavior/persistentExtensionAttributes[LIQ.XQS.EQUAL(@name, "DDA/ACH ACCOUNT TYPE")] return
						<accountType>{$oea/valueString}</accountType>
					}
				}
                {for $p in LIQ.BO.GetBOByRID("ServicingGroup",$ach/servicingGroupId)
                return
                    <customerId>{$p/customerId}</customerId>
                    {for $q in LIQ.BO.GetBOByRID("Customer",$p/customerId)
                    return
                        <customerBranch>{$q/branch}</customerBranch>
                        <customerId>{$q/id}</customerId>
                        <customerShortName>{$q/shortname}</customerShortName>
                        <customerFullName>{$q/fullname}</customerFullName>
                    }
                }
            </achRecord>
        }
    }
    </liqInfo>
};

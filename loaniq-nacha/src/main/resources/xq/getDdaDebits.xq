declare function getDdaDebits(){
    <liqInfo>
    {for $o in /OutgoingDemandDeposit[LIQ.XQS.EQUAL(@accountingOperation, "DR")][LIQ.XQS.EQUAL(@queueStatus, "PEND")]
    return
        {for $dda in LIQ.BO.GetBOByRID("OutgoingDemandDeposit", $o/dda/id) 
        return
            <ddaRecord>
                <recDfiId>06200118</recDfiId>
                <checkDigit>6</checkDigit>
                <id>{$dda/id}</id>
                <ddaAccountId>{$dda/ddaAccountId}</ddaAccountId>
                <amount>{$dda/amount}</amount>
                <transactionDescription>{$dda/transactionDescription}</transactionDescription>
                <owningBranch>{$dda/owningBranch}</owningBranch>
                <servicingGroupId>{$dda/servicingGroupId}</servicingGroupId>
                <currency>{$dda/currency}</currency>
				{for $fac in LIQ.BO.GetBOByRID("Facility", $dda/facilityId) return 
					{for $oea in $fac/objectExtensionBehavior/persistentExtensionAttributes[LIQ.XQS.EQUAL(@name, "DDA/ACH ACCOUNT TYPE")] return
						<accountType>{$oea/valueString}</accountType>
					}
				}
                {for $p in LIQ.BO.GetBOByRID("ServicingGroup",$dda/servicingGroupId)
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
            </ddaRecord>
        }
    }
    </liqInfo>
};

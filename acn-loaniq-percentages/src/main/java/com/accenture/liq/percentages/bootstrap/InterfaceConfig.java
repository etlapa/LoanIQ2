package com.accenture.liq.percentages.boostrap;

import org.springframework.beans.factory.annotation.Autowired;

import com.accenture.liq.percentages.beans.entities.SharedPercentagesEntity;
import com.accenture.liq.percentages.repository.oracle.SharedPercentagesRepository;

public abstract class InterfaceConfig {

    @Autowired
    private SharedPercentagesRepository sharedPercentages;

    private final String interfaceName;

    /**
     * Used to identify records at ACN_PERCEN_BASE_DATA for flat file or header
     * if both are running at the same time (shared table)
     */
    private String interfaceId;

    public InterfaceConfig(String interfaceName) {
        this.interfaceName = interfaceName;
    }

    public String getInterfaceId() {
        if (interfaceId == null) {
            SharedPercentagesEntity interfaceRow = sharedPercentages.findBySptShortName(interfaceName);
            if (interfaceRow != null) {
                interfaceId = interfaceRow.getSptId();
            }
        }
        return interfaceId;
    }
}

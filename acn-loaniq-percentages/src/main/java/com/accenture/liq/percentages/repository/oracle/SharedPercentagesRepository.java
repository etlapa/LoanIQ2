package com.accenture.liq.percentages.repository.oracle;

import org.springframework.data.repository.CrudRepository;

import com.accenture.liq.percentages.beans.entities.SharedPercentagesEntity;

public interface SharedPercentagesRepository extends CrudRepository<SharedPercentagesEntity, String> {
	SharedPercentagesEntity findBySptShortName(String shortName);
}

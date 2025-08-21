package com.accenture.liq;

import org.junit.Test;
import org.springframework.util.Assert;

import com.accenture.liq.utils.XMLWrapper;

public class XMLWrapperTest {
	private String validXml = "<liqInfo><currency>USD</currency></liqInfo>";
	private String invalidXml = "<liqInf><currency>USD</currency></liqInfo>";

	@Test
	public void validInstance() {
		XMLWrapper xmlWrapper = new XMLWrapper(validXml);
		Assert.notNull(xmlWrapper, "xmlWrapper is null!");
	}

	@Test
	public void readingSingleValue() {
		XMLWrapper xmlWrapper = new XMLWrapper(validXml);
		String currency = xmlWrapper.getSingleValue("currency");
		Assert.notNull(currency, "Error trying to read getSingleValue");
	}

	@Test
	public void readingInvalidXML() {
		XMLWrapper xmlWrapper = new XMLWrapper(invalidXml);
		String currency = xmlWrapper.getSingleValue("currency");
		Assert.isNull(currency, "Should be an empty value");
	}

	@Test
	public void readingInvalidValue() {
		XMLWrapper xmlWrapper = new XMLWrapper(validXml);
		String currency = xmlWrapper.getSingleValue("currencies");
		Assert.isNull(currency, "Should be an empty value");
	}
}

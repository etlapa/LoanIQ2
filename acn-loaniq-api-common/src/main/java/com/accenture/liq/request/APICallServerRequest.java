package com.accenture.liq.request;

import java.io.IOException;

/**
 * Connect to Loan IQ XML API and execute XQuery API Script.
 */
public class APICallServerRequest extends ServerRequest {

    private boolean success = false;

    /**
     * Creates a new APICallServerRequest object.
     *
     * @param host
     *            string / url to the XML Server API
     * @param port
     *            int that the host is listening on.
     */
    public APICallServerRequest(String host, int port) {
        super(host, port);
    }

    /**
     * Sends the API call to the API. Finally returns the unwrapped response
     * from the API.
     *
     * @param apiCall
     * @return the response string from the API
     * @throws IOException
     */
    public String executeAPICallRequestFromString(String apiCall) throws IOException {
        String result = sendXmlApiRequest(apiCall);
        if (isAPICallSuccessful(result)) {
            this.success = true;
        }
        else {
            this.success = false;
        }
        return result;
    }

    /**
     * @return boolean get 'success' variable.
     */
    public boolean isSuccess() {
        return success;
    }

}

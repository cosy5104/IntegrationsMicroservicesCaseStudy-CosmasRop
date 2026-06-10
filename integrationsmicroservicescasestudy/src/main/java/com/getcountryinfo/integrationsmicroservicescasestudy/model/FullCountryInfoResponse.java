package com.getcountryinfo.integrationsmicroservicescasestudy.model;

public FullCountryInfoResponse getFullInfo(String isoCode) {

    FullCountryInfo request = new FullCountryInfo();
    request.setSCountryISOCode(isoCode);

    return (FullCountryInfoResponse)
            webServiceTemplate.marshalSendAndReceive(request);
}

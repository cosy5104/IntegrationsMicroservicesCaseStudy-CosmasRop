package com.getcountryinfo.integrationsmicroservicescasestudy.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.xml.transform.StringSource;

import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;

@Service
@Component
public class SoapCountryClient {

        private WebServiceTemplate webServiceTemplate;

        public void CountrySoapClient(WebServiceTemplate webServiceTemplate) {
            this.webServiceTemplate = webServiceTemplate;
        }

        public String getIsoCode(String countryName) {

            String requestXml =
                    "<CountryISOCode xmlns=\"http://www.oorsprong.org/websamples.countryinfo\">" +
                            "<sCountryName>" + countryName + "</sCountryName>" +
                            "</CountryISOCode>";

            return sendSoapRequest(requestXml);
        }

        public String getFullCountryInfo(String isoCode) {

            String requestXml =
                    "<FullCountryInfo xmlns=\"http://www.oorsprong.org/websamples.countryinfo\">" +
                            "<sCountryISOCode>" + isoCode + "</sCountryISOCode>" +
                            "</FullCountryInfo>";

            return sendSoapRequest(requestXml);
        }

        private String sendSoapRequest(String requestXml) {

            StringWriter writer = new StringWriter();

            Source request =
                    new StringSource(requestXml);

            webServiceTemplate.sendSourceAndReceiveToResult(
                    request,
                    new StreamResult(writer)
            );

            return writer.toString();
        }
}

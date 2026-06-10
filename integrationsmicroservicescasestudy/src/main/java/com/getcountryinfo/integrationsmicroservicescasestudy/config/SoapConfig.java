package com.getcountryinfo.integrationsmicroservicescasestudy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;

@Configuration
public class SoapConfig {

        @Bean
        public WebServiceTemplate webServiceTemplate() {

            WebServiceTemplate template =
                    new WebServiceTemplate();

            template.setDefaultUri(
                    "http://webservices.oorsprong.org/websamples.countryinfo/CountryInfoService.wso"
            );

            return template;
        }
}

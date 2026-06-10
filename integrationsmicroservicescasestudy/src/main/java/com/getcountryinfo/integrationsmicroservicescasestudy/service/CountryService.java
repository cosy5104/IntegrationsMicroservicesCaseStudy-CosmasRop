package com.getcountryinfo.integrationsmicroservicescasestudy.service;

import com.getcountryinfo.integrationsmicroservicescasestudy.model.CountryInfo;
import com.getcountryinfo.integrationsmicroservicescasestudy.repository.CountryRepository;
import com.getcountryinfo.integrationsmicroservicescasestudy.util.TextUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CountryService {

    private final SoapCountryClient soapClient;
    private final CountryRepository repository;

    public CountryService(SoapCountryClient soapClient, CountryRepository repository) {
        this.soapClient = soapClient;
        this.repository = repository;
    }

    @Transactional
    public CountryInfo processCountry(String name) {

        String formattedName = TextUtil.toSentenceCase(name);

        // STEP 1: ISO Code
        String isoCode = soapClient.getIsoCode(formattedName);

        // STEP 2: Full Info
        FullCountryInfoResponse response = soapClient.getFullInfo(isoCode);

        // STEP 3: Map to entity
        CountryInfo info = mapToEntity(response);
        info.setName(formattedName);
        info.setIsoCode(isoCode);

        return repository.save(info);
    }

    private CountryInfo mapToEntity(FullCountryInfoResponse response) {

        CountryInfo info = new CountryInfo();
        info.setCapitalCity(response.getFullCountryInfoResult().getCapitalCity());
        info.setPhoneCode(response.getFullCountryInfoResult().getPhoneCode());

        List<Language> languages = response.getFullCountryInfoResult()
                .getLanguages()
                .getTLanguage()
                .stream()
                .map(lang -> new Language(lang.getSName(), lang.isSOfficial()))
                .toList();

        info.setLanguages(languages);

        return info;
    }

    public List<CountryInfo> getAll() {
        return repository.findAll();
    }

    public CountryInfo getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found"));
    }

    public CountryInfo update(Long id, CountryInfo updated) {
        CountryInfo existing = getById(id);
        existing.setCapitalCity(updated.getCapitalCity());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

package com.getcountryinfo.integrationsmicroservicescasestudy.model;

import com.getcountryinfo.integrationsmicroservicescasestudy.model.Language;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "country_info")
public class CountryInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String isoCode;
    private String capitalCity;
    private String phoneCode;
    private String currencyCode;
    private String currencyName;

    @OneToMany(mappedBy = "countryInfo",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Language> languages = new ArrayList<>();

    // getters and setters
}
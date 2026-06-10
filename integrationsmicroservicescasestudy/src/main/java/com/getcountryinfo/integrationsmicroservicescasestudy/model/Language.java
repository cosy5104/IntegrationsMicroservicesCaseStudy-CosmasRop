package com.getcountryinfo.integrationsmicroservicescasestudy.model;

import com.getcountryinfo.integrationsmicroservicescasestudy.model.CountryInfo;
import jakarta.persistence.*;

@Entity
@Table(name = "language")
public class Language {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String isoCode;
    private String name;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private CountryInfo countryInfo;

    // getters and setters
}
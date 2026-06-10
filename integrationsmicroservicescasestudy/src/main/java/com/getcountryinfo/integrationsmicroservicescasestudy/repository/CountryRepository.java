package com.getcountryinfo.integrationsmicroservicescasestudy.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<CountryInfo, Long> {
}

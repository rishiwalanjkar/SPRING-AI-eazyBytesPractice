package com.springai.structuredoutput.service;

import com.springai.structuredoutput.model.CountryCities;

import java.util.List;
import java.util.Map;

public interface StructuredOutputDemoService {
    CountryCities getCoutryCities(String question);

    List<String> getCities(String question);

    Map<String, Object> getCityDetails(String question);

    CountryCities getCountryCitiesBean(String question);

    List<CountryCities> getCountryCitiesListBean(String question);
}

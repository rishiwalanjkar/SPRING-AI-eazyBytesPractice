package com.springai.structuredoutput.model;

import lombok.Data;

import java.util.List;

@Data
public class CountryCities {
    private String country;
    private List<String> cities;
}

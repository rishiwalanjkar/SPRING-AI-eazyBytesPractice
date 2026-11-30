package com.springai.structuredoutput.controller;

import com.springai.structuredoutput.model.CountryCities;
import com.springai.structuredoutput.service.StructuredOutputDemoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/structured")
@Slf4j
@RequiredArgsConstructor
public class StructuredOutputDemoController {

    private final StructuredOutputDemoService structuredOutputDemoService;

    @GetMapping("/pojo")
    public ResponseEntity<CountryCities> getCountryCities(@RequestParam String question) {
        log.trace("StructuredOutputDemoController::getCountryCities() execution started...");
        CountryCities countryCities = structuredOutputDemoService.getCoutryCities(question);
        log.trace("StructuredOutputDemoController::getCountryCities() execution ended...");

        return ResponseEntity.ok(countryCities);
    }

    @GetMapping("/list")
    public ResponseEntity<List<String>> getCities(@RequestParam String question) {
        log.trace("StructuredOutputDemoController::getCountryCities() execution started...");
        List<String> cities = structuredOutputDemoService.getCities(question);
        log.trace("StructuredOutputDemoController::getCountryCities() execution ended...");

        return ResponseEntity.ok(cities);
    }

    @GetMapping("/map")
    public ResponseEntity<Map<String, Object>> getCityDetails(@RequestParam String question) {
        log.trace("StructuredOutputDemoController::getCountryCities() execution started...");
        Map<String, Object> cityDetails = structuredOutputDemoService.getCityDetails(question);
        log.trace("StructuredOutputDemoController::getCountryCities() execution ended...");

        return ResponseEntity.ok(cityDetails);
    }

    @GetMapping("/bean")
    public ResponseEntity<CountryCities> getCountryCitiesBean(@RequestParam String question) {
        log.trace("StructuredOutputDemoController::getCountryCities() execution started...");
        CountryCities countryCities = structuredOutputDemoService.getCountryCitiesBean(question);
        log.trace("StructuredOutputDemoController::getCountryCities() execution ended...");

        return ResponseEntity.ok(countryCities);
    }

    @GetMapping("/list-bean")
    public ResponseEntity<List<CountryCities>> getCountryCitiesListBean(@RequestParam String question) {
        log.trace("StructuredOutputDemoController::getCountryCities() execution started...");
        List<CountryCities> countryCities = structuredOutputDemoService.getCountryCitiesListBean(question);
        log.trace("StructuredOutputDemoController::getCountryCities() execution ended...");

        return ResponseEntity.ok(countryCities);
    }
}

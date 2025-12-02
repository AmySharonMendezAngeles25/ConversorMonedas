package com.conversor.models;

import java.util.Map;

public class LatestRates {
        private String base_code;
        private Map<String, Double> conversion_rates;

        public String getBaseCode() {return base_code;}
        public Map <String, Double> getConversionRates() {return conversion_rates;}
}

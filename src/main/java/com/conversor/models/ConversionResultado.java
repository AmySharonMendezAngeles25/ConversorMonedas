
package com.conversor.models;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConversionResultado {

    private String base_code;
    private String target_code;
    private double conversion_rate;
    private double conversion_result;

    public String getBaseCode() {
        return base_code;
    }

    public String getTargetCode() {
        return target_code;
    }

    public double getConversionRate() {
        return conversion_rate;

    }
    public double getConversionResult() {
    return conversion_result;}

}
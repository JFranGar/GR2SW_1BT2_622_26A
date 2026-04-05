package com.example.mobilestore.util;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ShippingCalculator {

    // Distancia en km desde Quito (ciudad base)
    private static final Map<String, Integer> CITY_DISTANCES = new HashMap<>();

    static {
        CITY_DISTANCES.put("Quito", 0);
        CITY_DISTANCES.put("Guayaquil", 420);
        CITY_DISTANCES.put("Cuenca", 470);
        CITY_DISTANCES.put("Ambato", 130);
        CITY_DISTANCES.put("Loja", 680);
        CITY_DISTANCES.put("Manta", 380);
        CITY_DISTANCES.put("Esmeraldas", 320);
        CITY_DISTANCES.put("Ibarra", 115);
        CITY_DISTANCES.put("Riobamba", 200);
        CITY_DISTANCES.put("Portoviejo", 400);
    }

    private static final BigDecimal BASE_COST = new BigDecimal("3.00");
    private static final BigDecimal COST_PER_KM = new BigDecimal("0.02");

    private ShippingCalculator() {}

    public static BigDecimal calculate(String city) {
        int distance = CITY_DISTANCES.getOrDefault(city, 500);
        return BASE_COST.add(COST_PER_KM.multiply(BigDecimal.valueOf(distance)));
    }

    public static Map<String, Integer> getCities() {
        return CITY_DISTANCES;
    }
}
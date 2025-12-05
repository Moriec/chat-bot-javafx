package com.vinogradov.util;

import org.json.JSONObject;

public class WeatherUtil {

    public String parseWeather(String jsonResponse) {
        if (jsonResponse == null || jsonResponse.isEmpty()) {
            return "Нет данных";
        }

        JSONObject data = new JSONObject(jsonResponse);
        String name = data.optString("name", "Неизвестный город");

        JSONObject main = data.optJSONObject("main");
        double tReal = main != null ? main.optDouble("temp") : 0.0;
        double tFeels = main != null ? main.optDouble("feels_like") : 0.0;

        String details = "";
        if (data.has("weather")) {
            details = data.getJSONArray("weather")
                    .getJSONObject(0)
                    .optString("description", "");
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Погода в ").append(name).append(":\n");
        sb.append("> ").append(capitalize(details)).append("\n");
        sb.append("> ").append(String.format("%.1f", tReal)).append("°C ");
        sb.append("(по ощущениям ").append(String.format("%.1f", tFeels)).append("°C)");

        return sb.toString();
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}

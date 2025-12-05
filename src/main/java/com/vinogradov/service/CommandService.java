package com.vinogradov.service;

import com.vinogradov.model.Command;
import com.vinogradov.model.CommandAction;
import com.vinogradov.model.CommandResult;
import com.vinogradov.util.WeatherUtil;
import org.json.JSONObject;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public class CommandService {

    private static final String HELP_MSG = "Неизвестная команда. Используйте /list для подсказки.";

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private final String apiKey = System.getenv("OPEN_WEATHER_API_KEY");

    private final WeatherUtil weatherUtil = new WeatherUtil();

    public CommandResult handle(String text) {
        if (text == null || !text.startsWith("/")) {
            return createMsgResult(text);
        }

        String[] parts = text.trim().split("\\s+", 2);
        String cmdWord = parts[0].toLowerCase();
        String args = parts.length > 1 ? parts[1] : "";

        Command targetCommand = null;
        for (Command c : Command.values()) {
            if (c.getWord().equals(cmdWord)) {
                targetCommand = c;
                break;
            }
        }

        if (targetCommand == null) {
            return createMsgResult(HELP_MSG);
        }

        return processCommand(targetCommand, args);
    }

    private CommandResult processCommand(Command command, String args) {
        switch (command) {
            case LIST:
                StringBuilder sb = new StringBuilder("Список команд:");
                for (Command c : Command.values()) {
                    sb.append("\n").append(c.getWord()).append(" - ").append(c.getDescription());
                }
                return createMsgResult(sb.toString());

            case QUIT:
                return new CommandResult(CommandAction.EXIT, "Выход...");

            case WEATHER:
                if (args.isEmpty()) return createMsgResult("Ошибка: Введите город");
                return createMsgResult(loadWeather(args));

            case EXCHANGE:
                if (args.isEmpty()) return createMsgResult("Ошибка: Введите валюту");
                return createMsgResult(loadExchangeRate(args));

            default:
                return createMsgResult(HELP_MSG);
        }
    }

    private String loadWeather(String city) {
        try {
            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
            String url = String.format(
                    "http://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric&lang=ru",
                    encodedCity, apiKey
            );

            String json = sendRequest(url);
            return weatherUtil.parseWeather(json);

        } catch (Exception e) {
            return "Не удалось узнать погоду";
        }
    }

    private String loadExchangeRate(String currency) {
        String code = currency.toUpperCase();
        String url = "https://open.er-api.com/v6/latest/" + code;

        try {
            String json = sendRequest(url);
            JSONObject root = new JSONObject(json);

            if (!"success".equals(root.optString("result"))) {
                return "Валюта не найдена";
            }

            double rate = root.getJSONObject("rates").optDouble("RUB", -1);

            if (rate == -1) return "Нет данных о курсе к рублю.";

            return String.format("1 %s = %.2f RUB", code, rate);

        } catch (Exception e) {
            return "Сервис валют временно недоступен.";
        }
    }

    private String sendRequest(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    private CommandResult createMsgResult(String msg) {
        return new CommandResult(CommandAction.SHOW_MESSAGE, msg);
    }
}

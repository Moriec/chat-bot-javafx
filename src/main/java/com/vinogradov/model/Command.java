package com.vinogradov.model;

public enum Command {
    LIST ("/list", "Список всех команд чата"),
    WEATHER ("/weather", "Узнать погоду. Использование: /weather <Город>"),
    EXCHANGE ("/exchange", "Курс валют. Использование: /exchange <Код_валюты>"),
    QUIT ("/quit", "Выйти в главное меню");

    private final String word;
    private final String description;


    Command(String word, String description) {
        this.word = word;
        this.description = description;
    }

    public String getWord() {
        return word;
    }

    public String getDescription() {
        return description;
    }
}

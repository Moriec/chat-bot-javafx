package com.vinogradov.model;

public record CommandResult (
        CommandAction action,
        String showedMessage
) {
}

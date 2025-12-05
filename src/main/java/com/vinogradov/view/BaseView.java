package com.vinogradov.view;

import com.vinogradov.app.ChatApplication;
import javafx.scene.Parent;

public abstract class BaseView {

    private static ChatApplication chatApplication;

    public static ChatApplication getChatApplication() {
        if (chatApplication == null) {
            throw new IllegalStateException("ChatApplication not initialize");
        }
        return chatApplication;
    }

    public static void setChatApplication(ChatApplication chatApplication) {
        BaseView.chatApplication = chatApplication;
    }

    public abstract Parent getView();
}
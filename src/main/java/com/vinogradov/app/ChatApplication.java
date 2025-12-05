package com.vinogradov.app;

import com.vinogradov.service.CommandService;
import com.vinogradov.view.BaseView;
import com.vinogradov.view.ChatView;
import com.vinogradov.view.StartPageView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class ChatApplication extends Application {
    public String currentUsername;
    private ChatView chatView;
    private StartPageView startPageView;
    private BorderPane mainLayout;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Chat Bot");
        stage.setOnCloseRequest(e -> {System.exit(0);});
        BaseView.setChatApplication(this);

        startPageView = new StartPageView();
        chatView = new ChatView(new CommandService());
        mainLayout = new BorderPane();

        Scene scene = new Scene(mainLayout, 500, 500);
        stage.setScene(scene);
        stage.show();

        setView(startPageView);
    }

    public void setCurrentUsername(String currentUsername) {
        this.currentUsername = currentUsername;
    }

    public ChatView getChatView() {
        return chatView;
    }

    public StartPageView getStartPageView() {
        return startPageView;
    }

    public void setView(BaseView view) {
        mainLayout.setCenter(view.getView());
    }

    public void appendMessage(String msg) {
        if (chatView != null) {
            chatView.append(msg);
        }
    }
    public String getCurrentUsername() {
        return currentUsername;
    }
}
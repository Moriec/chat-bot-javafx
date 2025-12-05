package com.vinogradov.view;

import com.vinogradov.model.CommandAction;
import com.vinogradov.model.CommandResult;
import com.vinogradov.service.CommandService;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ChatView extends BaseView {

    private VBox mainLayout;
    private TextArea chatArea;
    private TextArea msgField;

    private final CommandService service;

    public ChatView(CommandService service) {
        this.service = service;
    }

    @Override
    public Parent getView() {
        if (mainLayout == null) {
            createView();
        }
        return mainLayout;
    }

    public void append(String text) {
        if (text != null && !text.isBlank()) {
            chatArea.appendText(text + "\n");
        }
    }

    private void createView() {
        mainLayout = new VBox(10);
        mainLayout.setPadding(new Insets(10));

        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        VBox.setVgrow(chatArea, Priority.ALWAYS);

        msgField = new TextArea();
        msgField.setMaxHeight(50);
        msgField.setPromptText("Введите сообщение...");

        msgField.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ENTER) {
                e.consume();
                processSend();
            }
        });

        mainLayout.getChildren().addAll(chatArea, msgField);
    }

    private void processSend() {
        String content = msgField.getText().trim();
        if (content.isEmpty()) return;

        msgField.clear();

        String sender = getChatApplication().getCurrentUsername();
        append(sender + ": " + content);

        CommandResult result = service.handle(content);

        if (CommandAction.EXIT.equals(result.action())) {
            getChatApplication().setView(new StartPageView());
        } else {
            append("server: " + result.showedMessage());
        }
    }
}

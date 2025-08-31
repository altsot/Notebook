package com.notepad;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;

public class NotepadUI {
    private TextArea textArea = new TextArea();

    public BorderPane createUI() {
        BorderPane root = new BorderPane();
        root.setCenter(textArea);

        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("File");
        MenuItem openItem = new MenuItem("Open");
        MenuItem saveItem = new MenuItem("Save");

        openItem.setOnAction(e -> openFile());
        saveItem.setOnAction(e -> saveFile());

        fileMenu.getItems().addAll(openItem, saveItem);
        menuBar.getMenus().add(fileMenu);
        root.setTop(menuBar);

        return root;
    }

}

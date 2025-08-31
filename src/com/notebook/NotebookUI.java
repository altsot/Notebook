package com.notebook;

import java.io.File;

import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;

public class NotebookUI {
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
        private void openFile() {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt*"));
            File file = fileChooser.showOpenDialog(null);
            if (file != null) {
                String content = FileHandler.readFile(file.getAbsolutePath());
                textArea.setText(content);
            }
        }
        private void saveFile() {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text files", "*.txt"));
            File file = fileChooser.showSaveDialog(null);
            if (file != null) {
                if (!file.getName().contains(".")) {
                    file = new File(file.getAbsolutePath() + ".txt");
                }
                FileHandler.saveFile(file.getAbsolutePath(), textArea.getText());
            }
        }
}

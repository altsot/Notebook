package com.notebook;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    
    public void start (Stage primaryStage) {
        NotebookUI notebookUI = new NotebookUI();
        Scene scene = new Scene(notebookUI.createUI(), 600, 400);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Notebook");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

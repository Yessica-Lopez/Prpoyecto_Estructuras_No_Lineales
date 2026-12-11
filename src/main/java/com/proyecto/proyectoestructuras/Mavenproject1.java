package com.proyecto.proyectoestructuras;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Mavenproject1 extends Application {

    @Override
    public void start(Stage escenario) {

        Label mensaje = new Label("¡JavaFX funciona correctamente!");

        StackPane raiz = new StackPane(mensaje);

        Scene escena = new Scene(raiz, 600, 400);

        escenario.setTitle("Aplicacion_EyOD");
        escenario.setScene(escena);
        escenario.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
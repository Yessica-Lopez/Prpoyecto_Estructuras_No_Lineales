
package com.proyecto.proyectoestructuras;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Aplicacion {

    public Parent crearVista(
            Runnable alAbrirLineales,
            Runnable alAbrirArboles,
            Runnable alAbrirGrafos,
            Runnable alAbrirOrdenBusqueda
    ) {
        Label titulo = new Label("Graphly");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 28));
        titulo.setStyle("-fx-text-fill: #1e293b;");

        Label subtitulo = new Label("Estructuras de Datos y Algoritmos — Selecciona un módulo");
        subtitulo.setFont(Font.font("System", 14));
        subtitulo.setStyle("-fx-text-fill: #475569;");

        VBox encabezado = new VBox(6, titulo, subtitulo);
        encabezado.setAlignment(Pos.CENTER);

        Button btnLineales = crearBoton("Estructuras Lineales", "#2563eb");
        Button btnArboles = crearBoton("Árboles", "#059669");
        Button btnGrafos = crearBoton("Grafos", "#7c3aed");
        Button btnOrdenBusqueda = crearBoton("Ordenamiento y Búsqueda", "#d97706");

        btnLineales.setOnAction(e -> alAbrirLineales.run());
        btnArboles.setOnAction(e -> alAbrirArboles.run());
        btnGrafos.setOnAction(e -> alAbrirGrafos.run());
        btnOrdenBusqueda.setOnAction(e -> alAbrirOrdenBusqueda.run());

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(16);
        grid.setAlignment(Pos.CENTER);
        grid.add(btnLineales, 0, 0);
        grid.add(btnArboles, 1, 0);
        grid.add(btnGrafos, 0, 1);
        grid.add(btnOrdenBusqueda, 1, 1);

        VBox layout = new VBox(26, encabezado, grid);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #f8fafc;");
        return layout;
    }

    private Button crearBoton(String texto, String colorHex) {
        Button btn = new Button(texto);
        btn.setPrefSize(235, 88);
        btn.setFont(Font.font("System", FontWeight.BOLD, 15));
        btn.setStyle(
                "-fx-background-color: " + colorHex + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;"
        );
        return btn;
    }
}
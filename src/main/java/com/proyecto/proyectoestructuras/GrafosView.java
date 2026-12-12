package com.proyecto.proyectoestructuras;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class GrafosView {

    private final Grafo grafo = new Grafo();

    public Parent crearVista(Runnable alRegresar) {
        Label titulo = new Label("Grafos (Lista de Adyacencia, BFS y DFS)");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 22));

        TextField txtOrigen = new TextField();
        txtOrigen.setPromptText("Vértice A (ej. A)");
        txtOrigen.setPrefWidth(120);

        TextField txtDestino = new TextField();
        txtDestino.setPromptText("Vértice B (ej. B)");
        txtDestino.setPrefWidth(120);

        Button btnAgregarArista = new Button("Conectar Arista");
        btnAgregarArista.setStyle("-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-background-radius: 6;");

        Button btnBfs = new Button("Recorrido BFS");
        btnBfs.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6;");

        Button btnDfs = new Button("Recorrido DFS");
        btnDfs.setStyle("-fx-background-color: #059669; -fx-text-fill: white; -fx-background-radius: 6;");

        TextArea areaSalida = new TextArea();
        areaSalida.setEditable(false);
        areaSalida.setPrefHeight(165);

        btnAgregarArista.setOnAction(e -> {
            String a = txtOrigen.getText().trim().toUpperCase();
            String b = txtDestino.getText().trim().toUpperCase();
            if (a.isEmpty() || b.isEmpty()) {
                areaSalida.setText("Ingresa ambos vértices para conectar una arista.");
                return;
            }
            grafo.agregarArista(a, b);
            txtOrigen.clear();
            txtDestino.clear();
            areaSalida.setText("Arista agregada entre " + a + " y " + b + ".\n\n" + grafo.mostrarGrafo());
        });

        btnBfs.setOnAction(e -> {
            String inicio = txtOrigen.getText().trim().toUpperCase();
            if (inicio.isEmpty()) {
                areaSalida.setText("Escribe el vértice inicial en el campo 'Vértice A' para ejecutar BFS.");
                return;
            }
            areaSalida.setText("BFS desde " + inicio + ": " + grafo.bfs(inicio) + "\n\n" + grafo.mostrarGrafo());
        });

        btnDfs.setOnAction(e -> {
            String inicio = txtOrigen.getText().trim().toUpperCase();
            if (inicio.isEmpty()) {
                areaSalida.setText("Escribe el vértice inicial en el campo 'Vértice A' para ejecutar DFS.");
                return;
            }
            areaSalida.setText("DFS desde " + inicio + ": " + grafo.dfs(inicio) + "\n\n" + grafo.mostrarGrafo());
        });

        Button btnRegresar = new Button("← Regresar al inicio");
        btnRegresar.setStyle("-fx-background-color: #334155; -fx-text-fill: white; -fx-background-radius: 6;");
        btnRegresar.setOnAction(e -> alRegresar.run());

        HBox filaControles = new HBox(10, txtOrigen, txtDestino, btnAgregarArista, btnBfs, btnDfs);
        filaControles.setAlignment(Pos.CENTER);

        VBox layout = new VBox(16, titulo, filaControles, areaSalida, btnRegresar);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(24));
        layout.setStyle("-fx-background-color: #f8fafc;");

        areaSalida.setText(grafo.mostrarGrafo());
        return layout;
    }
}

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

public class ArbolesView {

    private final ArbolBinario arbol = new ArbolBinario();

    public Parent crearVista(Runnable alRegresar) {
        Label titulo = new Label("Árboles Binarios de Búsqueda");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 22));

        TextField txtValor = new TextField();
        txtValor.setPromptText("Número entero...");
        txtValor.setPrefWidth(150);

        Button btnInsertar = new Button("Insertar");
        btnInsertar.setStyle("-fx-background-color: #059669; -fx-text-fill: white; -fx-background-radius: 6;");

        Button btnBuscar = new Button("Buscar");
        btnBuscar.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6;");

        Button btnRecorridos = new Button("Mostrar Recorridos");
        btnRecorridos.setStyle("-fx-background-color: #0f766e; -fx-text-fill: white; -fx-background-radius: 6;");

        TextArea areaSalida = new TextArea();
        areaSalida.setEditable(false);
        areaSalida.setPrefHeight(160);

        Runnable mostrarTodosRecorridos = () -> areaSalida.setText(
                "Preorden:  " + arbol.preorden() + "\n" +
                "Inorden:   " + arbol.inorden() + "\n" +
                "Postorden: " + arbol.postorden()
        );

        btnInsertar.setOnAction(e -> {
            try {
                int val = Integer.parseInt(txtValor.getText().trim());
                arbol.insertar(val);
                txtValor.clear();
                areaSalida.setText("Insertado: " + val + "\n\n" +
                        "Preorden:  " + arbol.preorden() + "\n" +
                        "Inorden:   " + arbol.inorden() + "\n" +
                        "Postorden: " + arbol.postorden());
            } catch (NumberFormatException ex) {
                areaSalida.setText("Escribe un número entero válido.");
            }
        });

        btnBuscar.setOnAction(e -> {
            try {
                int val = Integer.parseInt(txtValor.getText().trim());
                boolean encontrado = arbol.buscar(val);
                areaSalida.setText(encontrado
                        ? "El valor " + val + " SÍ existe en el árbol."
                        : "El valor " + val + " NO se encontró en el árbol.");
            } catch (NumberFormatException ex) {
                areaSalida.setText("Escribe un número entero válido para buscar.");
            }
        });

        btnRecorridos.setOnAction(e -> mostrarTodosRecorridos.run());

        Button btnRegresar = new Button("← Regresar al inicio");
        btnRegresar.setStyle("-fx-background-color: #334155; -fx-text-fill: white; -fx-background-radius: 6;");
        btnRegresar.setOnAction(e -> alRegresar.run());

        HBox filaControles = new HBox(10, txtValor, btnInsertar, btnBuscar, btnRecorridos);
        filaControles.setAlignment(Pos.CENTER);

        VBox layout = new VBox(16, titulo, filaControles, areaSalida, btnRegresar);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(24));
        layout.setStyle("-fx-background-color: #f8fafc;");

        mostrarTodosRecorridos.run();
        return layout;
    }
}
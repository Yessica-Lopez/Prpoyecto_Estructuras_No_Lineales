package com.proyecto.proyectoestructuras;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LinealesView {

    private final Pila pila = new Pila();
    private final Cola cola = new Cola();

    public Parent crearVista(Runnable alRegresar) {
        Label titulo = new Label("Estructuras Lineales");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 22));

        ComboBox<String> selector = new ComboBox<>();
        selector.getItems().addAll("Pila (LIFO)", "Cola (FIFO)");
        selector.setValue("Pila (LIFO)");

        TextField txtDato = new TextField();
        txtDato.setPromptText("Escribe un valor...");
        txtDato.setPrefWidth(180);

        Button btnInsertar = new Button("Insertar");
        btnInsertar.setStyle("-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6;");

        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; -fx-background-radius: 6;");

        Button btnVerTopeFrente = new Button("Ver Tope / Frente");
        btnVerTopeFrente.setStyle("-fx-background-color: #059669; -fx-text-fill: white; -fx-background-radius: 6;");

        TextArea areaSalida = new TextArea();
        areaSalida.setEditable(false);
        areaSalida.setPrefHeight(160);

        Runnable actualizarSalida = () -> {
            if ("Pila (LIFO)".equals(selector.getValue())) {
                areaSalida.setText(pila.mostrar());
            } else {
                areaSalida.setText(cola.mostrar());
            }
        };

        btnInsertar.setOnAction(e -> {
            String valor = txtDato.getText().trim();
            if (valor.isEmpty()) {
                areaSalida.setText("Ingresa un valor antes de insertar.");
                return;
            }
            if ("Pila (LIFO)".equals(selector.getValue())) {
                pila.apilar(valor);
            } else {
                cola.encolar(valor);
            }
            txtDato.clear();
            actualizarSalida.run();
        });

        btnEliminar.setOnAction(e -> {
            if ("Pila (LIFO)".equals(selector.getValue())) {
                String eliminado = pila.desapilar();
                areaSalida.setText((eliminado == null
                        ? "No hay elementos para eliminar."
                        : "Desapilado: " + eliminado) + "\n" + pila.mostrar());
            } else {
                String eliminado = cola.desencolar();
                areaSalida.setText((eliminado == null
                        ? "No hay elementos para eliminar."
                        : "Desencolado: " + eliminado) + "\n" + cola.mostrar());
            }
        });

        btnVerTopeFrente.setOnAction(e -> {
            if ("Pila (LIFO)".equals(selector.getValue())) {
                String cima = pila.cima();
                areaSalida.setText(cima == null ? "La pila está vacía." : "Elemento en el tope: " + cima);
            } else {
                String frente = cola.frente();
                areaSalida.setText(frente == null ? "La cola está vacía." : "Elemento al frente: " + frente);
            }
        });

        selector.setOnAction(e -> actualizarSalida.run());

        Button btnRegresar = new Button("← Regresar al inicio");
        btnRegresar.setStyle("-fx-background-color: #334155; -fx-text-fill: white; -fx-background-radius: 6;");
        btnRegresar.setOnAction(e -> alRegresar.run());

        HBox filaControles = new HBox(10, selector, txtDato, btnInsertar, btnEliminar, btnVerTopeFrente);
        filaControles.setAlignment(Pos.CENTER);

        VBox layout = new VBox(16, titulo, filaControles, areaSalida, btnRegresar);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(24));
        layout.setStyle("-fx-background-color: #f8fafc;");

        actualizarSalida.run();
        return layout;
    }
}

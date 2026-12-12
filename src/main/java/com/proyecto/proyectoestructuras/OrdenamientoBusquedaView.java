package com.proyecto.proyectoestructuras;

import java.util.Arrays;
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

public class OrdenamientoBusquedaView {

    public Parent crearVista(Runnable alRegresar) {
        Label titulo = new Label("Ordenamiento y Búsqueda");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 22));

        TextField txtNumeros = new TextField("45, 12, 89, 7, 23");
        txtNumeros.setPromptText("Números separados por coma...");
        txtNumeros.setPrefWidth(210);

        ComboBox<String> comboMetodo = new ComboBox<>();
        comboMetodo.getItems().addAll(
                "Ordenar: Burbuja",
                "Ordenar: Selección",
                "Buscar: Lineal",
                "Buscar: Binaria (ordena primero)"
        );
        comboMetodo.setValue("Ordenar: Burbuja");

        TextField txtObjetivo = new TextField();
        txtObjetivo.setPromptText("Número a buscar");
        txtObjetivo.setPrefWidth(130);

        Button btnEjecutar = new Button("Ejecutar");
        btnEjecutar.setStyle("-fx-background-color: #d97706; -fx-text-fill: white; -fx-background-radius: 6;");

        TextArea areaResultado = new TextArea();
        areaResultado.setEditable(false);
        areaResultado.setPrefHeight(160);

        btnEjecutar.setOnAction(e -> {
            try {
                int[] datos = parsearNumeros(txtNumeros.getText());
                if (datos.length == 0) {
                    areaResultado.setText("Ingresa al menos un número.");
                    return;
                }

                switch (comboMetodo.getValue()) {
                    case "Ordenar: Burbuja" -> {
                        int[] ordenado = burbuja(datos);
                        areaResultado.setText("Original: " + Arrays.toString(datos)
                                + "\nOrdenado (Burbuja): " + Arrays.toString(ordenado));
                    }
                    case "Ordenar: Selección" -> {
                        int[] ordenado = seleccion(datos);
                        areaResultado.setText("Original: " + Arrays.toString(datos)
                                + "\nOrdenado (Selección): " + Arrays.toString(ordenado));
                    }
                    case "Buscar: Lineal" -> {
                        int objetivo = Integer.parseInt(txtObjetivo.getText().trim());
                        int pos = busquedaLineal(datos, objetivo);
                        areaResultado.setText(pos >= 0
                                ? "Encontrado " + objetivo + " en el índice " + pos + " de " + Arrays.toString(datos)
                                : "El número " + objetivo + " no se encuentra en el arreglo.");
                    }
                    case "Buscar: Binaria (ordena primero)" -> {
                        int objetivo = Integer.parseInt(txtObjetivo.getText().trim());
                        int[] ordenado = burbuja(datos);
                        int pos = busquedaBinaria(ordenado, objetivo);
                        areaResultado.setText("Arreglo ordenado: " + Arrays.toString(ordenado) + "\n"
                                + (pos >= 0
                                        ? "Encontrado " + objetivo + " en el índice " + pos
                                        : "El número " + objetivo + " no se encuentra en el arreglo."));
                    }
                }
            } catch (NumberFormatException ex) {
                areaResultado.setText("Revisa que los números ingresados sean enteros válidos.");
            }
        });

        Button btnRegresar = new Button("← Regresar al inicio");
        btnRegresar.setStyle("-fx-background-color: #334155; -fx-text-fill: white; -fx-background-radius: 6;");
        btnRegresar.setOnAction(e -> alRegresar.run());

        HBox filaControles = new HBox(10, txtNumeros, comboMetodo, txtObjetivo, btnEjecutar);
        filaControles.setAlignment(Pos.CENTER);

        VBox layout = new VBox(16, titulo, filaControles, areaResultado, btnRegresar);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(24));
        layout.setStyle("-fx-background-color: #f8fafc;");

        return layout;
    }

    private int[] parsearNumeros(String texto) throws NumberFormatException {
        String[] partes = texto.trim().split("[,\\s]+");
        int[] numeros = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i].trim());
        }
        return numeros;
    }

    private int[] burbuja(int[] original) {
        int[] arr = Arrays.copyOf(original, original.length);
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    private int[] seleccion(int[] original) {
        int[] arr = Arrays.copyOf(original, original.length);
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
        return arr;
    }

    private int busquedaLineal(int[] arr, int objetivo) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }

    private int busquedaBinaria(int[] arrOrdenado, int objetivo) {
        int inicio = 0;
        int fin = arrOrdenado.length - 1;
        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            if (arrOrdenado[medio] == objetivo) {
                return medio;
            }
            if (arrOrdenado[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
}

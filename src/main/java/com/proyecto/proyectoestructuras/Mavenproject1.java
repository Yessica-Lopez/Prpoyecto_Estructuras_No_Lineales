package com.proyecto.proyectoestructuras;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Mavenproject1 extends Application {

    private Stage stagePrincipal;

    @Override
    public void start(Stage stage) {
        this.stagePrincipal = stage;
        this.stagePrincipal.setTitle("Aplicacion_EyOD");
        mostrarHome();
        this.stagePrincipal.show();
    }

    public void mostrarHome() {
        Aplicacion homeView = new Aplicacion();
        Scene escena = new Scene(
                homeView.crearVista(
                        this::mostrarLineales,
                        this::mostrarArboles,
                        this::mostrarGrafos,
                        this::mostrarOrdenBusqueda
                ),
                800,
                500
        );
        stagePrincipal.setScene(escena);
    }

    private void mostrarLineales() {
    LinealesView linealesView = new LinealesView();
    stagePrincipal.setScene(new Scene(linealesView.crearVista(this::mostrarHome), 800, 500));
}

    private void mostrarArboles() {
        ArbolesView arbolesView = new ArbolesView();
        stagePrincipal.setScene(new Scene(arbolesView.crearVista(this::mostrarHome), 800, 500));
    }

    private void mostrarGrafos() {
        GrafosView grafosView = new GrafosView();
        stagePrincipal.setScene(new Scene(grafosView.crearVista(this::mostrarHome), 800, 500));
    }

    private void mostrarOrdenBusqueda() {
    OrdenamientoBusquedaView ordenBusquedaView = new OrdenamientoBusquedaView();
    stagePrincipal.setScene(new Scene(ordenBusquedaView.crearVista(this::mostrarHome), 800, 500));
}

    public static void main(String[] args) {
        launch(args);
    }
}
package com.proyecto.proyectoestructuras;

import java.util.ArrayList;
import java.util.List;

public class Pila {
    private final List<String> elementos = new ArrayList<>();

    public void apilar(String dato) {
        elementos.add(dato);
    }

    public String desapilar() {
        if (estaVacia()) {
            return null;
        }
        return elementos.remove(elementos.size() - 1);
    }

    public String cima() {
        if (estaVacia()) {
            return null;
        }
        return elementos.get(elementos.size() - 1);
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    public String mostrar() {
        if (estaVacia()) {
            return "Pila vacía";
        }
        StringBuilder sb = new StringBuilder("Tope -> ");
        for (int i = elementos.size() - 1; i >= 0; i--) {
            sb.append("[").append(elementos.get(i)).append("]");
            if (i > 0) sb.append(" -> ");
        }
        return sb.toString();
    }
}
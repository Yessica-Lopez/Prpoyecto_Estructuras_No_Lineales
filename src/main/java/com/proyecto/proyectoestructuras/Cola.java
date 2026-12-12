package com.proyecto.proyectoestructuras;

import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    private final Queue<String> elementos = new LinkedList<>();

    public void encolar(String dato) {
        elementos.offer(dato);
    }

    public String desencolar() {
        return elementos.poll();
    }

    public String frente() {
        return elementos.peek();
    }

    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    public String mostrar() {
        if (estaVacia()) {
            return "Cola vacía";
        }
        return "Frente -> " + String.join(" -> ", elementos) + " <- Final";
    }
}
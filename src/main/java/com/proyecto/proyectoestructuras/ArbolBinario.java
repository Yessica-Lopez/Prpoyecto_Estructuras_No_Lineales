package com.proyecto.proyectoestructuras;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinario {

    private static class Nodo {
        int valor;
        Nodo izquierdo;
        Nodo derecho;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    private Nodo raiz;

    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo actual, int valor) {
        if (actual == null) {
            return new Nodo(valor);
        }
        if (valor < actual.valor) {
            actual.izquierdo = insertarRec(actual.izquierdo, valor);
        } else if (valor > actual.valor) {
            actual.derecho = insertarRec(actual.derecho, valor);
        }
        return actual;
    }

    public boolean buscar(int valor) {
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(Nodo actual, int valor) {
        if (actual == null) {
            return false;
        }
        if (valor == actual.valor) {
            return true;
        }
        return valor < actual.valor
                ? buscarRec(actual.izquierdo, valor)
                : buscarRec(actual.derecho, valor);
    }

    public List<Integer> preorden() {
        List<Integer> lista = new ArrayList<>();
        preordenRec(raiz, lista);
        return lista;
    }

    private void preordenRec(Nodo nodo, List<Integer> lista) {
        if (nodo != null) {
            lista.add(nodo.valor);
            preordenRec(nodo.izquierdo, lista);
            preordenRec(nodo.derecho, lista);
        }
    }

    public List<Integer> inorden() {
        List<Integer> lista = new ArrayList<>();
        inordenRec(raiz, lista);
        return lista;
    }

    private void inordenRec(Nodo nodo, List<Integer> lista) {
        if (nodo != null) {
            inordenRec(nodo.izquierdo, lista);
            lista.add(nodo.valor);
            inordenRec(nodo.derecho, lista);
        }
    }

    public List<Integer> postorden() {
        List<Integer> lista = new ArrayList<>();
        postordenRec(raiz, lista);
        return lista;
    }

    private void postordenRec(Nodo nodo, List<Integer> lista) {
        if (nodo != null) {
            postordenRec(nodo.izquierdo, lista);
            postordenRec(nodo.derecho, lista);
            lista.add(nodo.valor);
        }
    }
}
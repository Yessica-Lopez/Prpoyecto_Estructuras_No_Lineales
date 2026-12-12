package com.proyecto.proyectoestructuras;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Grafo {

    private final Map<String, List<String>> adyacencia = new LinkedHashMap<>();

    public void agregarVertice(String vertice) {
        adyacencia.putIfAbsent(vertice, new ArrayList<>());
    }

    public void agregarArista(String origen, String destino) {
        agregarVertice(origen);
        agregarVertice(destino);
        if (!adyacencia.get(origen).contains(destino)) {
            adyacencia.get(origen).add(destino);
        }
        if (!adyacencia.get(destino).contains(origen)) {
            adyacencia.get(destino).add(origen);
        }
    }

    public List<String> bfs(String inicio) {
        List<String> recorrido = new ArrayList<>();
        if (!adyacencia.containsKey(inicio)) {
            return recorrido;
        }
        Set<String> visitados = new HashSet<>();
        Queue<String> cola = new LinkedList<>();
        visitados.add(inicio);
        cola.offer(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            recorrido.add(actual);
            for (String vecino : adyacencia.get(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.offer(vecino);
                }
            }
        }
        return recorrido;
    }

    public List<String> dfs(String inicio) {
        List<String> recorrido = new ArrayList<>();
        if (!adyacencia.containsKey(inicio)) {
            return recorrido;
        }
        Set<String> visitados = new HashSet<>();
        dfsRec(inicio, visitados, recorrido);
        return recorrido;
    }

    private void dfsRec(String actual, Set<String> visitados, List<String> recorrido) {
        visitados.add(actual);
        recorrido.add(actual);
        for (String vecino : adyacencia.get(actual)) {
            if (!visitados.contains(vecino)) {
                dfsRec(vecino, visitados, recorrido);
            }
        }
    }

    public String mostrarGrafo() {
        if (adyacencia.isEmpty()) {
            return "El grafo aún no tiene vértices.";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, List<String>> entry : adyacencia.entrySet()) {
            sb.append(entry.getKey())
              .append(" -> ")
              .append(entry.getValue())
              .append("\n");
        }
        return sb.toString().trim();
    }
}

package com.tourplan.dsa.graphs;

import java.util.*;

// M4 - CO4: Topological sorting for scheduling travel itineraries
public class TopologicalSort {
    
    // Topological sort using DFS
    public static List<Integer> topologicalSort(Graph graph) {
        int n = graph.getNumVertices();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfsRec(graph, i, visited, stack);
            }
        }
        
        List<Integer> result = new ArrayList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        
        return result;
    }
    
    private static void dfsRec(Graph graph, int vertex, boolean[] visited, Stack<Integer> stack) {
        visited[vertex] = true;
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            int neighbor = edge.getTo();
            
            if (!visited[neighbor]) {
                dfsRec(graph, neighbor, visited, stack);
            }
        }
        
        stack.push(vertex);
    }
    
    // Topological sort using Kahn's algorithm (BFS-based)
    public static List<Integer> topologicalSortKahn(Graph graph) {
        int n = graph.getNumVertices();
        int[] inDegree = new int[n];
        
        // Calculate in-degrees
        for (int i = 0; i < n; i++) {
            for (Graph.Edge edge : graph.getNeighbors(i)) {
                inDegree[edge.getTo()]++;
            }
        }
        
        // Queue for vertices with 0 in-degree
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.add(i);
            }
        }
        
        List<Integer> result = new ArrayList<>();
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            result.add(vertex);
            
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getTo();
                inDegree[neighbor]--;
                
                if (inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }
        
        // Check if topological sort is possible
        if (result.size() != n) {
            System.out.println("⚠️ Graph has a cycle! Topological sort not possible.");
            return new ArrayList<>();
        }
        
        return result;
    }
    
    // Check if graph is a DAG (Directed Acyclic Graph)
    public static boolean isDAG(Graph graph) {
        int n = graph.getNumVertices();
        boolean[] visited = new boolean[n];
        boolean[] recStack = new boolean[n];
        
        for (int i = 0; i < n; i++) {
            if (!visited[i] && hasCycleRec(graph, i, visited, recStack)) {
                return false;
            }
        }
        
        return true;
    }
    
    private static boolean hasCycleRec(Graph graph, int vertex, boolean[] visited, boolean[] recStack) {
        visited[vertex] = true;
        recStack[vertex] = true;
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            int neighbor = edge.getTo();
            
            if (!visited[neighbor]) {
                if (hasCycleRec(graph, neighbor, visited, recStack)) {
                    return true;
                }
            } else if (recStack[neighbor]) {
                return true;
            }
        }
        
        recStack[vertex] = false;
        return false;
    }
}
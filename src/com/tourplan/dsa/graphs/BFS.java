package com.tourplan.dsa.graphs;

import java.util.*;

// M3 - CO3: BFS to explore reachable attractions
public class BFS {
    
    // Breadth-First Search to find all reachable destinations
    public static List<Integer> bfs(Graph graph, int start) {
        List<Integer> visited = new ArrayList<>();
        int n = graph.getNumVertices();
        boolean[] visitedArray = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        
        visitedArray[start] = true;
        queue.add(start);
        visited.add(start);
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            
            // Get all neighbors
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getTo();
                
                if (!visitedArray[neighbor]) {
                    visitedArray[neighbor] = true;
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        
        return visited;
    }
    
    // Find shortest path using BFS (unweighted graph)
    public static List<Integer> findShortestPath(Graph graph, int start, int end) {
        if (start == end) {
            List<Integer> path = new ArrayList<>();
            path.add(start);
            return path;
        }
        
        int n = graph.getNumVertices();
        Queue<List<Integer>> queue = new LinkedList<>();
        boolean[] visited = new boolean[n];
        
        List<Integer> initialPath = new ArrayList<>();
        initialPath.add(start);
        queue.add(initialPath);
        visited[start] = true;
        
        while (!queue.isEmpty()) {
            List<Integer> path = queue.poll();
            int vertex = path.get(path.size() - 1);
            
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getTo();
                
                if (!visited[neighbor]) {
                    List<Integer> newPath = new ArrayList<>(path);
                    newPath.add(neighbor);
                    
                    if (neighbor == end) {
                        return newPath;
                    }
                    
                    visited[neighbor] = true;
                    queue.add(newPath);
                }
            }
        }
        
        return new ArrayList<>(); // No path found
    }
    
    // BFS traversal with level information
    public static Map<Integer, Integer> bfsWithLevels(Graph graph, int start) {
        int n = graph.getNumVertices();
        Map<Integer, Integer> levels = new HashMap<>();
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[start] = true;
        queue.add(start);
        levels.put(start, 0);
        
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            int currentLevel = levels.get(vertex);
            
            for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                int neighbor = edge.getTo();
                
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    levels.put(neighbor, currentLevel + 1);
                    queue.add(neighbor);
                }
            }
        }
        
        return levels;
    }
}
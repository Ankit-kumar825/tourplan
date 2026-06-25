package com.tourplan.dsa.graphs;

import java.util.*;

// M3 - CO3: DFS to analyze travel connectivity
public class DFS {
    
    // Depth-First Search
    public static List<Integer> dfs(Graph graph, int start) {
        List<Integer> visited = new ArrayList<>();
        int n = graph.getNumVertices();
        boolean[] visitedArray = new boolean[n];
        
        dfsRec(graph, start, visitedArray, visited);
        
        return visited;
    }
    
    // Recursive DFS helper
    private static void dfsRec(Graph graph, int vertex, boolean[] visited, List<Integer> result) {
        visited[vertex] = true;
        result.add(vertex);
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            int neighbor = edge.getTo();
            
            if (!visited[neighbor]) {
                dfsRec(graph, neighbor, visited, result);
            }
        }
    }
    
    // Iterative DFS (using stack)
    public static List<Integer> dfsIterative(Graph graph, int start) {
        List<Integer> visited = new ArrayList<>();
        int n = graph.getNumVertices();
        boolean[] visitedArray = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        
        stack.push(start);
        
        while (!stack.isEmpty()) {
            int vertex = stack.pop();
            
            if (!visitedArray[vertex]) {
                visitedArray[vertex] = true;
                visited.add(vertex);
                
                // Add neighbors in reverse order for correct traversal
                List<Integer> neighbors = new ArrayList<>();
                for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                    neighbors.add(edge.getTo());
                }
                Collections.reverse(neighbors);
                
                for (int neighbor : neighbors) {
                    if (!visitedArray[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        
        return visited;
    }
    
    // Check if graph is connected
    public static boolean isConnected(Graph graph) {
        int n = graph.getNumVertices();
        
        if (n == 0) {
            return true;
        }
        
        boolean[] visited = new boolean[n];
        List<Integer> result = new ArrayList<>();
        
        dfsRec(graph, 0, visited, result);
        
        // Check if all vertices are visited
        return result.size() == n;
    }
    
    // Find number of connected components
    public static int countConnectedComponents(Graph graph) {
        int n = graph.getNumVertices();
        boolean[] visited = new boolean[n];
        int count = 0;
        
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> component = new ArrayList<>();
                dfsRec(graph, i, visited, component);
                count++;
            }
        }
        
        return count;
    }
    
    // DFS to find all paths from start to end
    public static List<List<Integer>> findAllPaths(Graph graph, int start, int end) {
        List<List<Integer>> allPaths = new ArrayList<>();
        List<Integer> currentPath = new ArrayList<>();
        boolean[] visited = new boolean[graph.getNumVertices()];
        
        findAllPathsRec(graph, start, end, visited, currentPath, allPaths);
        
        return allPaths;
    }
    
    private static void findAllPathsRec(Graph graph, int current, int end, 
                                        boolean[] visited, List<Integer> currentPath,
                                        List<List<Integer>> allPaths) {
        visited[current] = true;
        currentPath.add(current);
        
        if (current == end) {
            allPaths.add(new ArrayList<>(currentPath));
        } else {
            for (Graph.Edge edge : graph.getNeighbors(current)) {
                int neighbor = edge.getTo();
                
                if (!visited[neighbor]) {
                    findAllPathsRec(graph, neighbor, end, visited, currentPath, allPaths);
                }
            }
        }
        
        // Backtrack
        visited[current] = false;
        currentPath.remove(currentPath.size() - 1);
    }
}

package com.tourplan.services;

import com.tourplan.models.*;
import com.tourplan.dsa.trees.*;
import com.tourplan.dsa.graphs.*;
import com.tourplan.dsa.sorting.*;
import com.tourplan.dsa.greedy_dp.*;
import java.util.*;
import java.util.stream.*;

public class EnhancedTourPlanService {
    
    private BinarySearchTree destinationTree;
    private AVLTree bookingTree;
    private Graph tourismGraph;
    private List<Destination> destinations;
    private List<Hotel> hotels;
    private List<Booking> bookings;
    
    public EnhancedTourPlanService() {
        this.destinationTree = new BinarySearchTree();
        this.bookingTree = new AVLTree();
        this.destinations = new ArrayList<>();
        this.hotels = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.tourismGraph = new Graph(10);
    }
    
    public void addDestination(Destination dest) {
        destinationTree.insert(dest);
        destinations.add(dest);
    }
    
    public void addHotel(Hotel hotel) {
        hotels.add(hotel);
    }
    
    public void createBooking(Booking booking) {
        bookingTree.insert(booking);
        bookings.add(booking);
    }
    
    public List<Destination> getSortedItinerary() {
        return destinationTree.inorderTraversal();
    }
    
    public Destination getDestinationByID(int id) {
        return destinationTree.search(id);
    }
    
    public List<Destination> getTopAttractions(int n) {
        return HeapSort.getTopN(destinations, n);
    }
    
    public double planOptimalRoute(int fromID, int toID) {
        Dijkstra dijkstra = new Dijkstra();
        return dijkstra.getShortestDistance(tourismGraph, fromID, toID);
    }
    
    public double[][] getAllDistances() {
        return FloydWarshall.findAllPaths(tourismGraph);
    }
    
    public int getDestinationCount() {
        return destinations.size();
    }
    
    public List<Destination> getDestinationsByCategory(String category) {
        return destinations.stream()
            .filter(d -> d.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }
    
    public List<Destination> getDestinationsByRating(double minRating) {
        return destinations.stream()
            .filter(d -> d.getRating() >= minRating)
            .collect(Collectors.toList());
    }
    
    public List<Hotel> getHotelsByPriceRange(double minPrice, double maxPrice) {
        return hotels.stream()
            .filter(h -> h.getPricePerNight() >= minPrice && h.getPricePerNight() <= maxPrice)
            .collect(Collectors.toList());
    }
    
    public double calculateTotalTripCost(int days, int people, double dailyBudget) {
        return days * people * dailyBudget;
    }
    
    public List<Destination> recommendDestinations(String preference, double maxFee) {
        return destinations.stream()
            .filter(d -> d.getEntryFee() <= maxFee)
            .filter(d -> d.getCategory().equalsIgnoreCase(preference) || preference.equals("Any"))
            .sorted(Comparator.comparingDouble(Destination::getRating).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }
    
    public void connectDestinations(int from, int to, double distance, String mode) {
        tourismGraph.addUndirectedEdge(from, to, distance, mode);
    }
}
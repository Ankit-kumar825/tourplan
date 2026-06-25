package com.tourplan.services;

import com.tourplan.models.*;
import com.tourplan.dsa.trees.BinarySearchTree;
import com.tourplan.dsa.trees.AVLTree;
import com.tourplan.dsa.graphs.Graph;
import com.tourplan.dsa.graphs.Dijkstra;
import com.tourplan.dsa.graphs.FloydWarshall;
import com.tourplan.dsa.graphs.BFS;
import com.tourplan.dsa.graphs.DFS;
import com.tourplan.dsa.sorting.HeapSort;
import com.tourplan.dsa.greedy_dp.ActivitySelection;
import com.tourplan.dsa.greedy_dp.Knapsack01;
import java.util.*;
import java.io.*;

public class TourPlanService {
    
    private BinarySearchTree destinationTree;
    private AVLTree bookingTree;
    private Graph tourismGraph;
    private List<Destination> destinations;
    private List<Route> routes;
    private List<Hotel> hotels;
    private List<Booking> bookings;
    private List<TravelPackage> packages;
    private List<Tourist> tourists;
    private List<Payment> payments;
    
    public TourPlanService() {
        destinationTree = new BinarySearchTree();
        bookingTree = new AVLTree();
        tourismGraph = new Graph(20);
        destinations = new ArrayList<>();
        routes = new ArrayList<>();
        hotels = new ArrayList<>();
        bookings = new ArrayList<>();
        packages = new ArrayList<>();
        tourists = new ArrayList<>();
        payments = new ArrayList<>();
    }
    
    // ========== 1. DESTINATION MANAGEMENT ==========
    
    public void addDestination(Destination dest) {
        if (dest == null) return;
        destinationTree.insert(dest);
        destinations.add(dest);
    }
    
    public Destination getDestinationByID(int id) {
        return destinationTree.search(id);
    }
    
    public List<Destination> searchDestinationByName(String name) {
        List<Destination> result = new ArrayList<>();
        for (Destination d : destinations) {
            if (d.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }
    
    public List<Destination> searchDestinationByState(String state) {
        List<Destination> result = new ArrayList<>();
        for (Destination d : destinations) {
            if (d.getState().toLowerCase().contains(state.toLowerCase())) {
                result.add(d);
            }
        }
        return result;
    }
    
    public List<Destination> searchDestinationByCategory(String category) {
        List<Destination> result = new ArrayList<>();
        for (Destination d : destinations) {
            if (d.getCategory().equalsIgnoreCase(category)) {
                result.add(d);
            }
        }
        return result;
    }
    
    public boolean deleteDestination(int id) {
        Destination dest = getDestinationByID(id);
        if (dest != null) {
            destinationTree.delete(id);
            destinations.remove(dest);
            return true;
        }
        return false;
    }
    
    public List<Destination> getAllDestinations() {
        return destinationTree.inorderTraversal();
    }
    
    public int getDestinationCount() {
        return destinations.size();
    }
    
    public void loadDestinationsFromCSV(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 8) {
                    int destinationID = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    String state = data[2].trim();
                    String country = data[3].trim();
                    double rating = Double.parseDouble(data[4].trim());
                    String category = data[5].trim();
                    String bestSeason = data[6].trim();
                    double entryFee = Double.parseDouble(data[7].trim());
                    addDestination(new Destination(destinationID, name, state, country, rating, category, bestSeason, entryFee));
                }
            }
            System.out.println("✅ Destination CSV loaded successfully.");
        } catch (Exception e) {
            System.out.println("❌ Error loading destinations CSV: " + e.getMessage());
        }
    }
    
    // ========== 2. ROUTE MANAGEMENT ==========
    
    public void addRoute(Route route) {
        if (route == null) return;
        routes.add(route);
        
        int fromIndex = getDestinationIndex(route.getSource());
        int toIndex = getDestinationIndex(route.getDestination());
        
        if (fromIndex >= 0 && toIndex >= 0) {
            tourismGraph.addEdge(fromIndex, toIndex, route.getDistance(), route.getTransportType());
        }
    }
    
    public List<Route> getAllRoutes() {
        return new ArrayList<>(routes);
    }
    
    public List<Route> getRoutesBySource(String source) {
        List<Route> result = new ArrayList<>();
        for (Route r : routes) {
            if (r.getSource().equalsIgnoreCase(source)) {
                result.add(r);
            }
        }
        return result;
    }
    
    private int getDestinationIndex(String location) {
        for (int i = 0; i < destinations.size(); i++) {
            Destination d = destinations.get(i);
            if (d.getName().equalsIgnoreCase(location) || 
                d.getState().equalsIgnoreCase(location)) {
                return i;
            }
        }
        return -1;
    }
    
    public void loadRoutesFromCSV(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // header skip
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 6) {
                    int routeID = routes.size() + 1;
                    String source = data[0].trim();
                    String destination = data[1].trim();
                    double distance = Double.parseDouble(data[2].trim());
                    double cost = Double.parseDouble(data[3].trim());
                    String transport = data[4].trim();
                    String time = data[5].trim();

                    addRoute(new Route(routeID, source, destination, distance, cost, transport, time));
                }
            }
            System.out.println("✅ Route CSV loaded successfully.");
        } catch (Exception e) {
            System.out.println("❌ Error loading routes CSV: " + e.getMessage());
        }
    }
    
    // ========== 3. SHORTEST PATH ==========
    
    public double getShortestPath(int from, int to) {
        Dijkstra dijkstra = new Dijkstra();
        return dijkstra.getShortestDistance(tourismGraph, from, to);
    }
    
    public List<Integer> getShortestPathIndices(int from, int to) {
        Dijkstra dijkstra = new Dijkstra();
        return dijkstra.getShortestPath(tourismGraph, from, to);
    }
    
    public double[][] getAllDistances() {
        return FloydWarshall.findAllPaths(tourismGraph);
    }
    
    // ========== 4. BFS & DFS ==========
    
    public List<Destination> bfsTraversal(int start) {
        List<Integer> visited = BFS.bfs(tourismGraph, start);
        List<Destination> result = new ArrayList<>();
        for (int idx : visited) {
            if (idx >= 0 && idx < destinations.size()) {
                result.add(destinations.get(idx));
            }
        }
        return result;
    }
    
    public List<Destination> dfsTraversal(int start) {
        List<Integer> visited = DFS.dfs(tourismGraph, start);
        List<Destination> result = new ArrayList<>();
        for (int idx : visited) {
            if (idx >= 0 && idx < destinations.size()) {
                result.add(destinations.get(idx));
            }
        }
        return result;
    }
    
    // ========== 5. HOTEL MANAGEMENT ==========
    
    public void addHotel(Hotel hotel) {
        if (hotel == null) return;
        hotels.add(hotel);
    }
    
    public Hotel getHotelByName(String name) {
        if (name == null) return null;
        for (Hotel h : hotels) {
            if (h.getName().equalsIgnoreCase(name)) {
                return h;
            }
        }
        return null;
    }
    
    public Hotel getHotelByID(String hotelID) {
        if (hotelID == null) return null;
        for (Hotel h : hotels) {
            if (h.getHotelID().equalsIgnoreCase(hotelID)) {
                return h;
            }
        }
        return null;
    }
    
    public List<Hotel> searchHotelsByCity(String city) {
        List<Hotel> result = new ArrayList<>();
        for (Hotel h : hotels) {
            if (h.getCity().toLowerCase().contains(city.toLowerCase())) {
                result.add(h);
            }
        }
        return result;
    }
    
    public List<Hotel> searchHotelsByPriceRange(double minPrice, double maxPrice) {
        List<Hotel> result = new ArrayList<>();
        for (Hotel h : hotels) {
            if (h.getPricePerNight() >= minPrice && h.getPricePerNight() <= maxPrice) {
                result.add(h);
            }
        }
        return result;
    }
    
    public List<Hotel> searchHotelsByRating(double minRating) {
        List<Hotel> result = new ArrayList<>();
        for (Hotel h : hotels) {
            if (h.getRating() >= minRating) {
                result.add(h);
            }
        }
        return result;
    }
    
    public List<Hotel> getAllHotels() {
        return new ArrayList<>(hotels);
    }
    
    public int getHotelCount() {
        return hotels.size();
    }
    
    public void loadHotelsFromCSV(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // header skip
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length >= 7) {
                    String hotelID = data[0].trim();
                    String name = data[1].trim();
                    String city = data[2].trim();
                    double pricePerNight = Double.parseDouble(data[3].trim());
                    double rating = Double.parseDouble(data[4].trim());
                    int availableRooms = Integer.parseInt(data[5].trim());
                    String hotelType = data[6].trim();

                    addHotel(new Hotel(hotelID, name, city, pricePerNight, rating, availableRooms, hotelType));
                }
            }
            System.out.println("✅ Hotel CSV loaded successfully.");
        } catch (Exception e) {
            System.out.println("❌ Error loading hotels CSV: " + e.getMessage());
        }
    }
    // ========== 6. BOOKING MANAGEMENT (FIXED) ==========
    
    public void createBooking(Booking booking) {
        if (booking == null) {
            System.out.println("❌ Booking cannot be null!");
            return;
        }
        
        for (Booking b : bookings) {
            if (b.getBookingID().equalsIgnoreCase(booking.getBookingID())) {
                System.out.println("❌ Booking ID already exists!");
                return;
            }
        }
        
        Hotel hotel = getHotelByName(booking.getHotelName());
        if (hotel == null) {
            System.out.println("❌ Hotel not found: " + booking.getHotelName());
            return;
        }
        
        if (hotel.getAvailableRooms() < booking.getNumberOfRooms()) {
            System.out.println("❌ Not enough rooms! Available: " + hotel.getAvailableRooms());
            return;
        }
        
        bookings.add(booking);
        bookingTree.insert(booking);
        hotel.decreaseRooms(booking.getNumberOfRooms());
        
        System.out.println("\n✅ Booking Created Successfully!");
        System.out.println("   Booking ID: " + booking.getBookingID());
        System.out.println("   Hotel: " + booking.getHotelName());
        System.out.println("   Tourist: " + booking.getTouristName());
        System.out.println("   Rooms: " + booking.getNumberOfRooms());
        System.out.println("   Total: Rs. " + booking.getTotalAmount());
    }
    
    public boolean cancelBooking(String bookingID) {
        if (bookingID == null || bookingID.trim().isEmpty()) {
            return false;
        }
        
        Booking booking = getBookingByID(bookingID);
        if (booking == null) {
            System.out.println("❌ Booking not found!");
            return false;
        }
        
        if (booking.isCancelled()) {
            System.out.println("❌ Already cancelled!");
            return false;
        }
        
        booking.cancelBooking();
        
        Hotel hotel = getHotelByName(booking.getHotelName());
        if (hotel != null) {
            hotel.increaseRooms(booking.getNumberOfRooms());
        }
        
        System.out.println("\n✅ Booking Cancelled Successfully!");
        System.out.println("   Refund: Rs. " + booking.getTotalAmount());
        
        return true;
    }
    
    public Booking getBookingByID(String bookingID) {
        if (bookingID == null) return null;
        for (Booking b : bookings) {
            if (b.getBookingID().equalsIgnoreCase(bookingID)) {
                return b;
            }
        }
        return null;
    }
    
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }
    
    public List<Booking> getActiveBookings() {
        List<Booking> result = new ArrayList<>();
        for (Booking b : bookings) {
            if (!b.isCancelled()) {
                result.add(b);
            }
        }
        return result;
    }
    
    public int getBookingCount() {
        return bookings.size();
    }
    
    // ========== 7. TRAVEL PACKAGE ==========
    
    public void addPackage(TravelPackage pkg) {
        if (pkg == null) return;
        packages.add(pkg);
    }
    
    public List<TravelPackage> getAllPackages() {
        return new ArrayList<>(packages);
    }
    
    public List<TravelPackage> sortPackagesByPrice() {
        List<TravelPackage> sorted = new ArrayList<>(packages);
        sorted.sort(Comparator.comparingDouble(TravelPackage::getPrice));
        return sorted;
    }
    
    public List<TravelPackage> sortPackagesByRating() {
        List<TravelPackage> sorted = new ArrayList<>(packages);
        sorted.sort(Comparator.comparingDouble(TravelPackage::getRating).reversed());
        return sorted;
    }
    
    public List<TravelPackage> sortPackagesByPopularity() {
        List<TravelPackage> sorted = new ArrayList<>(packages);
        sorted.sort(Comparator.comparingInt(TravelPackage::getPopularity).reversed());
        return sorted;
    }
    
    public List<TravelPackage> sortPackagesByDuration() {
        List<TravelPackage> sorted = new ArrayList<>(packages);
        sorted.sort(Comparator.comparingInt(TravelPackage::getDuration));
        return sorted;
    }
    
    public int getPackageCount() {
        return packages.size();
    }
    
    // ========== 8. BUDGET OPTIMIZATION ==========
    
    public Knapsack01.TravelPackage[] createBudgetPackages() {
        Knapsack01.TravelPackage[] pkgs = new Knapsack01.TravelPackage[packages.size()];
        for (int i = 0; i < packages.size(); i++) {
            TravelPackage p = packages.get(i);
            pkgs[i] = new Knapsack01.TravelPackage(i, p.getPackageName(), p.getPrice(), p.getRating() * 10);
        }
        return pkgs;
    }
    
    // ========== 9. TOURIST MANAGEMENT ==========
    
    public void addTourist(Tourist tourist) {
        if (tourist == null) return;
        tourists.add(tourist);
    }
    
    public List<Tourist> getAllTourists() {
        return new ArrayList<>(tourists);
    }
    
    public int getTouristCount() {
        return tourists.size();
    }
    
    // ========== 10. PAYMENT ==========
    
    public void addPayment(Payment payment) {
        if (payment == null) return;
        payments.add(payment);
    }
    
    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }
    
    // ========== 11. ANALYTICS ==========
    
    public Destination getMostVisitedDestination() {
        if (destinations.isEmpty()) return null;
        Destination max = destinations.get(0);
        for (Destination d : destinations) {
            if (d.getVisitCount() > max.getVisitCount()) {
                max = d;
            }
        }
        return max;
    }
    
    public String getHighestRevenueCity() {
        Map<String, Double> cityRevenue = new HashMap<>();
        for (Booking b : bookings) {
            if (!b.isCancelled()) {
                Hotel hotel = getHotelByName(b.getHotelName());
                if (hotel != null) {
                    String city = hotel.getCity();
                    cityRevenue.put(city, cityRevenue.getOrDefault(city, 0.0) + b.getTotalAmount());
                }
            }
        }
        
        String maxCity = null;
        double maxRevenue = 0;
        for (Map.Entry<String, Double> entry : cityRevenue.entrySet()) {
            if (entry.getValue() > maxRevenue) {
                maxRevenue = entry.getValue();
                maxCity = entry.getKey();
            }
        }
        return maxCity;
    }
    
    public Hotel getTopRatedHotel() {
        if (hotels.isEmpty()) return null;
        Hotel top = hotels.get(0);
        for (Hotel h : hotels) {
            if (h.getRating() > top.getRating()) {
                top = h;
            }
        }
        return top;
    }
    
    public TravelPackage getMostPopularPackage() {
        if (packages.isEmpty()) return null;
        TravelPackage max = packages.get(0);
        for (TravelPackage p : packages) {
            if (p.getPopularity() > max.getPopularity()) {
                max = p;
            }
        }
        return max;
    }
    
    public double getTotalRevenue() {
        double total = 0;
        for (Booking b : bookings) {
            if (!b.isCancelled()) {
                total += b.getTotalAmount();
            }
        }
        return total;
    }
    
    public void clearAll() {
        destinations.clear();
        routes.clear();
        hotels.clear();
        bookings.clear();
        packages.clear();
        tourists.clear();
        payments.clear();
    }
}
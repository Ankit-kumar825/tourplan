package com.tourplan.utils;

import com.tourplan.models.*;

import com.tourplan.dsa.greedy_dp.ActivitySelection;
import com.tourplan.dsa.greedy_dp.Knapsack01;
import com.tourplan.services.TourPlanService;
import java.util.*;
import com.tourplan.db.DBConnection;
import java.sql.Connection;

public class Main {
    private static TourPlanService service = new TourPlanService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║     🌍 TOURPLAN - Smart Tourism System       ║");
        System.out.println("║     Advanced DSA-Based Travel Optimizer      ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:  addDestinationMenu(); break;
                case 2:  searchDestination(); break;
                case 3:  deleteDestination(); break;
                case 4:  addRouteMenu(); break;
                case 5:  viewRoutes(); break;
                case 6:  bfsTraversal(); break;
                case 7:  dfsTraversal(); break;
                case 8:  findShortestRoute(); break;
                case 9:  addHotelMenu(); break;
                case 10: hotelBooking(); break;
                case 11: cancelBooking(); break;
                case 12: addTravelPackage(); break;
                case 13: sortPackages(); break;
                case 14: budgetOptimization(); break;
                case 15: activityScheduling(); break;
                case 16: touristRegistration(); break;
                case 17: payment(); break;
                case 18: analyticsDashboard(); break;
                case 19:
                    System.out.println("\n👋 Thank you for using TourPlan!");
                    System.out.println("   Safe travels! ✈️\n");
                    running = false;
                    continue;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
            
            System.out.println("\n✨ " + "─".repeat(50));
            pressEnterToContinue();
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("         🗺️  MAIN MENU");
        System.out.println("═".repeat(50));
        System.out.println(" 1.  Add Destination");
        System.out.println(" 2.  Search Destination");
        System.out.println(" 3.  Delete Destination");
        System.out.println(" 4.  Add Route");
        System.out.println(" 5.  View Routes");
        System.out.println(" 6.  BFS Traversal");
        System.out.println(" 7.  DFS Traversal");
        System.out.println(" 8.  Find Shortest Route");
        System.out.println(" 9.  Add Hotel");
        System.out.println("10.  Hotel Booking");
        System.out.println("11.  Cancel Booking");
        System.out.println("12.  Add Travel Package");
        System.out.println("13.  Sort Packages");
        System.out.println("14.  Budget Optimization");
        System.out.println("15.  Activity Scheduling");
        System.out.println("16.  Tourist Registration");
        System.out.println("17.  Payment");
        System.out.println("18.  Analytics Dashboard");
        System.out.println("19.  Exit");
        System.out.println("═".repeat(50));
    }

    private static void addDestinationMenu() {
        System.out.println("\n📍 ADD DESTINATION");
        System.out.println("1. Add Manually");
        System.out.println("2. Upload CSV File");

        int choice = getIntInput("Choose: ");

        if (choice == 1) {
            addDestination();
        } else if (choice == 2) {
            String path = getStringInput("Enter CSV file path: ");
            service.loadDestinationsFromCSV(path);
        } else {
            System.out.println("❌ Invalid choice!");
        }
    }

    private static void addRouteMenu() {
        System.out.println("\n🛣️ ADD ROUTE");
        System.out.println("1. Add Manually");
        System.out.println("2. Upload CSV File");

        int choice = getIntInput("Choose: ");

        if (choice == 1) {
            addRoute();
        } else if (choice == 2) {
            String path = getStringInput("Enter CSV file path: ");
            service.loadRoutesFromCSV(path);
        } else {
            System.out.println("❌ Invalid choice!");
        }
    }

    private static void addHotelMenu() {
        System.out.println("\n🏨 ADD HOTEL");
        System.out.println("1. Add Manually");
        System.out.println("2. Upload CSV File");

        int choice = getIntInput("Choose: ");

        if (choice == 1) {
            addHotel();
        } else if (choice == 2) {
            String path = getStringInput("Enter CSV file path: ");
            service.loadHotelsFromCSV(path);
        } else {
            System.out.println("❌ Invalid choice!");
        }
    }
    
    private static void addDestination() {
        System.out.println("\n📍 ADD NEW DESTINATION");
        System.out.println("─".repeat(50));
        
        int id = getIntInput("Destination ID: ");
        String name = getStringInput("Destination Name: ");
        String state = getStringInput("State: ");
        String country = getStringInput("Country: ");
        double rating = getDoubleInput("Rating (1-5): ");
        String category = getStringInput("Category: ");
        String bestSeason = getStringInput("Best Season: ");
        double fee = getDoubleInput("Entry Fee (Rs.): ");
        
        service.addDestination(new Destination(id, name, state, country, rating, category, bestSeason, fee));
        
        System.out.println("\n✅ Destination added successfully!");
        System.out.println("   Total: " + service.getDestinationCount());
    }
    
    private static void searchDestination() {
        if (service.getDestinationCount() == 0) {
            System.out.println("\n⚠️  No destinations!");
            return;
        }
        
        System.out.println("\n🔍 SEARCH DESTINATION");
        System.out.println("1. By Name  2. By State  3. By Category  4. By ID");
        
        int choice = getIntInput("Choice: ");
        List<Destination> results = new ArrayList<>();
        
        switch (choice) {
            case 1: results = service.searchDestinationByName(getStringInput("Name: ")); break;
            case 2: results = service.searchDestinationByState(getStringInput("State: ")); break;
            case 3: results = service.searchDestinationByCategory(getStringInput("Category: ")); break;
            case 4: 
                Destination d = service.getDestinationByID(getIntInput("ID: "));
                if (d != null) results.add(d);
                break;
        }
        
        displayDestinations(results);
    }
    
    private static void deleteDestination() {
        if (service.getDestinationCount() == 0) {
            System.out.println("\n⚠️  No destinations!");
            return;
        }
        
        int id = getIntInput("\n🗑️  Enter ID to delete: ");
        if (service.deleteDestination(id)) {
            System.out.println("\n✅ Deleted successfully!");
        } else {
            System.out.println("\n❌ Not found!");
        }
    }
    
    private static void addRoute() {
        System.out.println("\n🛣️  ADD ROUTE");
        System.out.println("─".repeat(50));
        
        int routeID = service.getAllRoutes().size() + 1;
        String source = getStringInput("Source: ");
        String dest = getStringInput("Destination: ");
        double distance = getDoubleInput("Distance (KM): ");
        double cost = getDoubleInput("Cost (Rs.): ");
        String transport = getStringInput("Transport: ");
        String time = getStringInput("Time: ");
        
        service.addRoute(new Route(routeID, source, dest, distance, cost, transport, time));
        System.out.println("\n✅ Route added!");
    }
    
    private static void viewRoutes() {
        List<Route> routes = service.getAllRoutes();
        if (routes.isEmpty()) {
            System.out.println("\n⚠️  No routes!");
            return;
        }
        
        System.out.println("\n🗺️  ALL ROUTES");
        for (Route r : routes) {
            System.out.println(r);
        }
    }
    
    private static void bfsTraversal() {
        if (service.getDestinationCount() == 0) {
            System.out.println("\n⚠️  No destinations!");
            return;
        }
        
        List<Destination> all = service.getAllDestinations();
        System.out.println("\nAvailable:");
        for (int i = 0; i < all.size(); i++) {
            System.out.println("  " + i + ": " + all.get(i).getName());
        }
        
        int start = getIntInput("\nStart index: ");
        if (start < 0 || start >= all.size()) {
            System.out.println("❌ Invalid!");
            return;
        }
        
        List<Destination> nearby = service.bfsTraversal(start);
        System.out.println("\n✅ Nearby (BFS):");
        for (Destination d : nearby) {
            System.out.println("  → " + d.getName());
        }
    }
    
    private static void dfsTraversal() {
        if (service.getDestinationCount() == 0) {
            System.out.println("\n⚠️  No destinations!");
            return;
        }
        
        List<Destination> all = service.getAllDestinations();
        int start = getIntInput("\nStart index: ");
        
        List<Destination> connected = service.dfsTraversal(start);
        System.out.println("\n✅ Network (DFS):");
        for (int i = 0; i < connected.size(); i++) {
            if (i < connected.size() - 1) {
                System.out.print(connected.get(i).getName() + " → ");
            } else {
                System.out.println(connected.get(i).getName());
            }
        }
    }
    
    private static void findShortestRoute() {
        if (service.getDestinationCount() < 2) {
            System.out.println("\n⚠️  Need 2+ destinations!");
            return;
        }
        
        List<Destination> all = service.getAllDestinations();
        int from = getIntInput("\nFrom index: ");
        int to = getIntInput("To index: ");
        
        List<Integer> path = service.getShortestPathIndices(from, to);
        double distance = service.getShortestPath(from, to);
        
        if (path.isEmpty() || distance == Double.MAX_VALUE) {
            System.out.println("\n❌ No route!");
        } else {
            System.out.println("\n✅ Shortest Route:");
            for (int i = 0; i < path.size(); i++) {
                if (i < path.size() - 1) {
                    System.out.print(all.get(path.get(i)).getName() + " → ");
                } else {
                    System.out.println(all.get(path.get(i)).getName());
                }
            }
            System.out.printf("Distance: %.0f KM%n", distance);
        }
    }
    
    private static void addHotel() {
        System.out.println("\n🏨 ADD HOTEL");
        System.out.println("─".repeat(50));
        
        String id = getStringInput("Hotel ID: ");
        String name = getStringInput("Name: ");
        String city = getStringInput("City: ");
        double price = getDoubleInput("Price/Night: ");
        double rating = getDoubleInput("Rating: ");
        int rooms = getIntInput("Rooms: ");
        String type = getStringInput("Type: ");
        
        service.addHotel(new Hotel(id, name, city, price, rating, rooms, type));
        System.out.println("\n✅ Hotel added! Total: " + service.getHotelCount());
    }
    
    private static void hotelBooking() {
        if (service.getHotelCount() == 0) {
            System.out.println("\n⚠️  No hotels! Add first (Option 9)");
            return;
        }
        
        System.out.println("\n📝 HOTEL BOOKING");
        System.out.println("═".repeat(50));
        
        String bookingID = "B" + (service.getBookingCount() + 101);
        String touristName = getStringInput("Tourist Name: ");
        
        System.out.println("\nAvailable Hotels:");
        for (Hotel h : service.getAllHotels()) {
            System.out.printf("  %s - Rs.%.0f/night (%d rooms)%n",
                h.getName(), h.getPricePerNight(), h.getAvailableRooms());
        }
        
        String hotelName = getStringInput("\nHotel Name: ");
        Hotel hotel = service.getHotelByName(hotelName);
        
        if (hotel == null) {
            System.out.println("\n❌ Hotel not found!");
            return;
        }
        
        String checkIn = getStringInput("Check-In (DD/MM/YYYY): ");
        String checkOut = getStringInput("Check-Out (DD/MM/YYYY): ");
        int rooms = getIntInput("Rooms: ");
        
        if (rooms > hotel.getAvailableRooms()) {
            System.out.println("\n❌ Only " + hotel.getAvailableRooms() + " rooms available!");
            return;
        }
        
        int nights = 3;
        try {
            String[] in = checkIn.split("/");
            String[] out = checkOut.split("/");
            if (in.length == 3 && out.length == 3) {
                nights = Math.max(1, Integer.parseInt(out[0]) - Integer.parseInt(in[0]));
            }
        } catch (Exception e) {}
        
        double total = hotel.getPricePerNight() * nights * rooms;
        
        Booking booking = new Booking(bookingID, touristName, hotelName, checkIn, checkOut, rooms, total);
        service.createBooking(booking);
    }
    
    private static void cancelBooking() {
        if (service.getBookingCount() == 0) {
            System.out.println("\n⚠️  No bookings!");
            return;
        }
        
        String id = getStringInput("\n❌ Enter Booking ID: ");
        service.cancelBooking(id);
    }
    
    private static void addTravelPackage() {
        System.out.println("\n🎒 ADD PACKAGE");
        String id = "P" + (service.getPackageCount() + 101);
        String name = getStringInput("Name: ");
        String dest = getStringInput("Destination: ");
        double price = getDoubleInput("Price: ");
        int duration = getIntInput("Days: ");
        double rating = getDoubleInput("Rating: ");
        String transport = getStringInput("Transport (Yes/No): ");
        
        service.addPackage(new TravelPackage(id, name, dest, price, duration, rating, transport.equalsIgnoreCase("yes")));
        System.out.println("\n✅ Package added! Total: " + service.getPackageCount());
    }
    
    private static void sortPackages() {
        if (service.getPackageCount() == 0) {
            System.out.println("\n⚠️  No packages!");
            return;
        }
        
        System.out.println("\n1. Price  2. Rating  3. Popularity  4. Duration");
        int choice = getIntInput("Sort by: ");
        
        List<TravelPackage> sorted = new ArrayList<>();
        switch (choice) {
            case 1: sorted = service.sortPackagesByPrice(); break;
            case 2: sorted = service.sortPackagesByRating(); break;
            case 3: sorted = service.sortPackagesByPopularity(); break;
            case 4: sorted = service.sortPackagesByDuration(); break;
        }
        
        int rank = 1;
        for (TravelPackage p : sorted) {
            System.out.printf("%d. %s - Rs.%.0f (%d days, %.1f⭐)%n",
                rank++, p.getPackageName(), p.getPrice(), p.getDuration(), p.getRating());
        }
    }
    
    private static void budgetOptimization() {
        if (service.getPackageCount() == 0) {
            System.out.println("\n⚠️  No packages!");
            return;
        }
        
        double budget = getDoubleInput("\nBudget: ");
        Knapsack01.TravelPackage[] pkgs = service.createBudgetPackages();
        List<Knapsack01.TravelPackage> selected = Knapsack01.getSelectedPackages(pkgs, budget);
        
        System.out.println("\n✅ Selected: " + selected.size() + " packages");
        double total = 0;
        for (Knapsack01.TravelPackage p : selected) {
            System.out.println("  - " + p.getName() + " Rs." + p.getCost());
            total += p.getCost();
        }
        System.out.printf("Total: Rs.%.2f | Remaining: Rs.%.2f%n", total, budget - total);
    }
    
    private static void activityScheduling() {
        int count = getIntInput("\nActivities: ");
        List<ActivitySelection.Activity> activities = new ArrayList<>();
        
        for (int i = 0; i < count; i++) {
            String name = getStringInput("  Name: ");
            int start = getIntInput("  Start (HH): ") * 60;
            int end = getIntInput("  End (HH): ") * 60;
            double cost = getDoubleInput("  Cost: ");
            activities.add(new ActivitySelection.Activity(i+1, name, start, end, cost));
        }
        
        List<ActivitySelection.Activity> selected = ActivitySelection.selectMaxActivities(activities);
        System.out.println("\n✅ " + selected.size() + " activities selected");
    }
    
    private static void touristRegistration() {
        String id = "T" + (service.getTouristCount() + 101);
        String name = getStringInput("\nName: ");
        String phone = getStringInput("Phone: ");
        String email = getStringInput("Email: ");
        String gender = getStringInput("Gender: ");
        int age = getIntInput("Age: ");
        String country = getStringInput("Country: ");
        
        service.addTourist(new Tourist(id, name, phone, email, gender, age, country));
        System.out.println("\n✅ Registered! ID: " + id);
    }
    
    private static void payment() {
        if (service.getBookingCount() == 0) {
            System.out.println("\n⚠️  No bookings!");
            return;
        }
        
        String id = "PAY" + (service.getAllPayments().size() + 1);
        String bookingID = getStringInput("\nBooking ID: ");
        double amount = getDoubleInput("Amount: ");
        String method = getStringInput("Method: ");
        String date = getStringInput("Date: ");
        
        service.addPayment(new Payment(id, bookingID, amount, method, "Success", date));
        System.out.println("\n✅ Payment successful!");
    }
    
    private static void analyticsDashboard() {
        System.out.println("\n📊 ANALYTICS DASHBOARD");
        System.out.println("═".repeat(50));
        System.out.println("Destinations: " + service.getDestinationCount());
        System.out.println("Hotels: " + service.getHotelCount());
        System.out.println("Bookings: " + service.getBookingCount());
        System.out.println("Packages: " + service.getPackageCount());
        System.out.printf("Revenue: Rs.%.2f%n", service.getTotalRevenue());
        
        Hotel top = service.getTopRatedHotel();
        if (top != null) {
            System.out.println("Top Hotel: " + top.getName() + " (" + top.getRating() + "⭐)");
        }
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("❌ Invalid! " + prompt);
            scanner.next();
        }
        int v = scanner.nextInt();
        scanner.nextLine();
        return v;
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("❌ Invalid! " + prompt);
            scanner.next();
        }
        double v = scanner.nextDouble();
        scanner.nextLine();
        return v;
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static void pressEnterToContinue() {
        System.out.print("\n⏎ Enter to continue...");
        scanner.nextLine();
    }
    
    private static void displayDestinations(List<Destination> destinations) {
        if (destinations.isEmpty()) {
            System.out.println("\n❌ Not found!");
            return;
        }
        
        System.out.println("\nFound " + destinations.size() + ":");
        for (Destination d : destinations) {
            System.out.printf("  %s (%s) - %.1f⭐ Rs.%.0f%n",
                d.getName(), d.getState(), d.getRating(), d.getEntryFee());
        }
    }
    
    public class Testdb {
        public static void main(String[] args) {
            try (Connection con = DBConnection.getConnection()) {
                System.out.println("Connected to PostgreSQL successfully!");
            } catch (Exception e) {
                System.out.println("Connection failed: " + e.getMessage());
            }
        }
}}

package com.tourplan.models;

public class Payment {
    private String paymentID;
    private String bookingID;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private String date;
    
    public Payment(String paymentID, String bookingID, double amount,
                  String paymentMethod, String paymentStatus, String date) {
        this.paymentID = paymentID;
        this.bookingID = bookingID;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.date = date;
    }
    
    // Getters
    public String getPaymentID() { return paymentID; }
    public String getBookingID() { return bookingID; }
    public double getAmount() { return amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getDate() { return date; }
    
    @Override
    public String toString() {
        return String.format("%s - Rs.%.0f (%s) [%s]",
            paymentID, amount, paymentMethod, paymentStatus);
    }
}
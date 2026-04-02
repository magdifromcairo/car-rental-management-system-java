package crms.model;

import crms.user.Client;

public class Booking {

    private String bookingId;
    private Vehicle vehicle;
    private int rentalDays;
    private String status;

    private Client client;
    private String pickupLocation;
    private String dropoffLocation;

    public Booking(String bookingId, Vehicle vehicle, int rentalDays) {
        this.bookingId = bookingId;
        this.vehicle = vehicle;
        this.rentalDays = rentalDays;
        this.status = "Pending";
    }

    public double getTotalCost() {
        return vehicle.calculateCost(rentalDays);
    }

    public void approve() {
        status = "Approved";
        vehicle.setAvailable(false);
    }

    public void reject() {
        status = "Rejected";
    }

   

    public String getBookingId() {
        return bookingId;
    }

    public String getStatus() {
        return status;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public Client getClient() {
        return client;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    

    public void setClient(Client client) {
        this.client = client;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }
}
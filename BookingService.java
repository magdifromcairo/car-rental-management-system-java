package crms.service;

import crms.model.Vehicle;
import crms.model.Booking;

public class BookingService {

    public Booking createBooking(String id, Vehicle vehicle, int days) {
        if (!vehicle.isAvailable()) {
            System.out.println("Vehicle not available.");
            return null;
        }
        return new Booking(id, vehicle, days);
    }
}
package crms.main;
import crms.model.*;
import crms.user.*;
import crms.service.*;
import crms.payment.*;
import crms.part2.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Part 2
        CarRentalImplementer system = new CarRentalImplementer();
        system.InitializeRentalSystem(1, 1, 2);

        // Vehicles
        SUV suv = new SUV("1", "Toyota Land Cruiser", 100);
        Sedan sedan = new Sedan("2", "Honda Accord", 70);
        Economy eco = new Economy("3", "Kia Picanto", 40);

        BookingService bookingService = new BookingService();
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        System.out.println("=== SEARCH AND INQUIRY ===");
        System.out.println("Available Vehicles:");

        System.out.println("1. " + suv.getType() + " - " + suv.getModel() + " - $" + suv.getDailyRate());
        System.out.println("2. " + sedan.getType() + " - " + sedan.getModel() + " - $" + sedan.getDailyRate());
        System.out.println("3. " + eco.getType() + " - " + eco.getModel() + " - $" + eco.getDailyRate());

        // Select Vehicle
        System.out.println("\n=== SELECT VEHICLE ===");
        System.out.println("Select vehicle (1-3):");

        int choice = scanner.nextInt();
        scanner.nextLine();

        Vehicle selectedCar = null;

        switch (choice) {
            case 1: selectedCar = suv; break;
            case 2: selectedCar = sedan; break;
            case 3: selectedCar = eco; break;
            default:
                System.out.println("Invalid selection.");
                return;
        }

        // Client Data
        System.out.println("\n=== BOOK THE CAR ===");

        System.out.println("Enter Name:");
        String name = scanner.nextLine();

        System.out.println("Enter Address:");
        String address = scanner.nextLine();

        System.out.println("Enter Contact Details:");
        String contact = scanner.nextLine();

        System.out.println("Enter Driving License Number:");
        String licenseNumber = scanner.nextLine();

        System.out.println("Enter Rental Duration (days):");
        int days = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter Pick-up Location:");
        String pickup = scanner.nextLine();

        System.out.println("Enter Drop-off Location:");
        String dropoff = scanner.nextLine();

        Client client = new Client(name, address, contact, licenseNumber);

        // Old Booking System
        Booking booking = bookingService.createBooking("B1", selectedCar, days);

        if (booking == null) {
            System.out.println("Booking request failed.");
            return;
        }

        booking.setClient(client);
        booking.setPickupLocation(pickup);
        booking.setDropoffLocation(dropoff);

        // Verification
        System.out.println("\n=== VERIFICATION ===");

        if (!selectedCar.isAvailable()) {
            System.out.println("Vehicle not available.");
            return;
        }

        double baseCost = booking.getTotalCost();
        System.out.println("Base Cost: $" + baseCost);

        // Part 2 

        Agent agent = new Agent("Ahmed", "agent@crms.com");

        //BookingRecord
        BookingRecord br = system.Book(client, selectedCar, agent, days);

        //ProcessedRecord
        ProcessedRecord pr = system.Process(br);

        System.out.println("After Processing (insurance + discount): $" + pr.getTotalCost());

        //Payment
        if (!paymentProcessor.processPayment(pr.getTotalCost())) {
            System.out.println("Payment authorization failed.");
            return;
        }

        // FinalizedRecord
        FinalizedRecord fr = system.Finalize(pr);

        // Contract Confirmation
        System.out.println("\n=== CONTRACT CONFIRMATION ===");

        agent.reviewBooking(booking, true);

        if (!booking.getStatus().equals("Approved")) {
            System.out.println("Contract rejected.");
            return;
        }

        System.out.println("Contract Approved.");

        // Final Output
        System.out.println("\n=== FINAL RESULT ===");
        System.out.println("Payment Confirmed: " + fr.isPaymentConfirmed());
        System.out.println("Final Cost: $" + pr.getTotalCost());

        System.out.println("\n=== PICK-UP & ACTIVATION ===");
        System.out.println("Pick-up Location: " + pickup);
        System.out.println("Drop-off Location: " + dropoff);
        System.out.println("Ready for car collection ✅");

        scanner.close();
    }
}
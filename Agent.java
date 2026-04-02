package crms.user;

import crms.model.Booking;

public class Agent extends User {

    public Agent(String name, String email) {
        super(name, email);
    }

    @Override
    public void displayRole() {
        System.out.println("Agent: " + name);
    }

    public void reviewBooking(Booking booking, boolean approve) {
        if (approve) {
            booking.approve();
        } else {
            booking.reject();
        }
    }
}
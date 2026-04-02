package crms.part2;

import crms.model.Vehicle;
import crms.user.Client;
import crms.user.Agent;

public class CarRentalImplementer {

    public void InitializeRentalSystem(int clients, int cars, int agents) {
        System.out.println("System initialized.");
    }

    public BookingRecord Book(Client c, Vehicle v, Agent a, int days) {
        return new BookingRecord(c, v, a, days);
    }

    public ProcessedRecord Process(BookingRecord br) {
        return new ProcessedRecord(br);
    }

    public FinalizedRecord Finalize(ProcessedRecord pr) {
        return new FinalizedRecord(pr);
    }
}
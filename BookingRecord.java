package crms.part2;
import crms.model.Vehicle;
import crms.user.Client;
import crms.user.Agent;

public class BookingRecord {

    protected Client client;
    protected Vehicle vehicle;
    protected Agent agent;
    protected int days;
    protected double baseCost;

    public BookingRecord(Client client, Vehicle vehicle, Agent agent, int days) {
        this.client = client;
        this.vehicle = vehicle;
        this.agent = agent;
        this.days = days;
        this.baseCost = vehicle.getDailyRate() * days;
    }

    public double getBaseCost() {
        return baseCost;
    }
}
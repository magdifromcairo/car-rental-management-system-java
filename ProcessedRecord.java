package crms.part2;

public class ProcessedRecord extends BookingRecord {

    private double totalCost;

    public ProcessedRecord(BookingRecord br) {
        super(br.client, br.vehicle, br.agent, br.days);

        double insurance = 150;
        double discount = 50;

        totalCost = baseCost + insurance - discount;
    }

    public double getTotalCost() {
        return totalCost;
    }
}
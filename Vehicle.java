package crms.model;

public abstract class Vehicle {

    protected String id;
    protected String model;
    protected double dailyRate;
    protected boolean available = true;

    public Vehicle(String id, String model, double dailyRate) {
        this.id = id;
        this.model = model;
        this.dailyRate = dailyRate;
    }

    public String getModel() {
        return model;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double calculateCost(int days) {
        return dailyRate * days;
    }

    public abstract String getType();
}
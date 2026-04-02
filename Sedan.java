package crms.model;

public class Sedan extends Vehicle {

    public Sedan(String id, String model, double dailyRate) {
        super(id, model, dailyRate);
    }

    @Override
    public String getType() {
        return "Sedan";
    }
}
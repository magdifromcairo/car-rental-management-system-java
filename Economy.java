package crms.model;

public class Economy extends Vehicle {

    public Economy(String id, String model, double dailyRate) {
        super(id, model, dailyRate);
    }

    @Override
    public String getType() {
        return "Economy";
    }
}
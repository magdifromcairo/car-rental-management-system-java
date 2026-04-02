package crms.model;

public class SUV extends Vehicle {

    public SUV(String id, String model, double dailyRate) {
        super(id, model, dailyRate);
    }

    @Override
    public String getType() {
        return "SUV";
    }
}
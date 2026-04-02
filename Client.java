package crms.user;

public class Client extends User {

    private String address;
    private String licenseNumber;

    public Client(String name, String address, String email, String licenseNumber) {
        super(name, email);
        this.address = address;
        this.licenseNumber = licenseNumber;
    }

    @Override
    public void displayRole() {
        System.out.println("Client: " + name);
    }

    public String getAddress() {
        return address;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
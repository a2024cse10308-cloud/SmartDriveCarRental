public class Customer {

    private String name;
    private int age;
    private String mobileNumber;
    private String licenseNumber;

    public Customer(String name, int age,
                    String mobileNumber,
                    String licenseNumber) {

        this.name = name;
        this.age = age;
        this.mobileNumber = mobileNumber;
        this.licenseNumber = licenseNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
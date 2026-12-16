package bloodbank;

public final class Donor extends Person {
    private final String bloodType;
    private final int age;
    private int donations;
    public Donor(int id, String name, String phone, String bloodType, int age) {
        super(id, name, phone);
        if (!BloodType.isValid(bloodType)) throw new IllegalArgumentException("Invalid blood type.");
        if (age < 18 || age > 65) throw new IllegalArgumentException("Donor age must be 18-65.");
        this.bloodType = bloodType.toUpperCase(); this.age = age;
    }
    public String getBloodType() { return bloodType; }
    public int getAge() { return age; }
    public int getDonations() { return donations; }
    public void recordDonation() { donations++; }
    @Override public String describe() {
        return "Donor #" + getId() + " | " + getName() + " | " + bloodType + " | age " + age + " | donations " + donations;
    }
}


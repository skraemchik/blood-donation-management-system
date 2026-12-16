package bloodbank;

public final class Recipient extends Person {
    private final String bloodType;
    private final int unitsRequested;
    private boolean fulfilled;
    public Recipient(int id, String name, String phone, String bloodType, int unitsRequested) {
        super(id, name, phone);
        if (!BloodType.isValid(bloodType)) throw new IllegalArgumentException("Invalid blood type.");
        if (unitsRequested <= 0) throw new IllegalArgumentException("Units must be positive.");
        this.bloodType = bloodType.toUpperCase(); this.unitsRequested = unitsRequested;
    }
    public String getBloodType() { return bloodType; }
    public int getUnitsRequested() { return unitsRequested; }
    public boolean isFulfilled() { return fulfilled; }
    public void markFulfilled() { fulfilled = true; }
    @Override public String describe() {
        return "Request #" + getId() + " | " + getName() + " | " + bloodType + " | " + unitsRequested + " unit(s) | " + (fulfilled ? "FULFILLED" : "WAITING");
    }
}


package bloodbank;

public final class BloodType {
    private static final String[] TYPES = {"O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"};
    private BloodType() { }
    public static boolean isValid(String value) {
        if (value == null) return false;
        for (String type : TYPES) if (type.equalsIgnoreCase(value.trim())) return true;
        return false;
    }
    public static String[] all() { return TYPES.clone(); }
}


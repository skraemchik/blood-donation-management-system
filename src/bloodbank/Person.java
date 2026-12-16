package bloodbank;

/** Shared, private identity data for people in the blood bank. */
public abstract class Person {
    private final int id;
    private String name;
    private String phone;

    protected Person(int id, String name, String phone) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        setName(name);
        setPhone(phone);
        this.id = id;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }
    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) throw new IllegalArgumentException("Phone cannot be empty.");
        this.phone = phone.trim();
    }
    public abstract String describe();
}


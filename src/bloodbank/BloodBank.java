package bloodbank;

/** In-memory service. Arrays are deliberately used to match the assignment rubric. */
public final class BloodBank {
    private final Person[] people = new Person[100];
    private final Donor[] donors = new Donor[50];
    private final Recipient[] recipients = new Recipient[50];
    private final int[] stock = new int[8];
    private int peopleCount, donorCount, recipientCount;
    private static final String[] TYPES = BloodType.all();

    public Donor addDonor(int id, String name, String phone, String type, int age) {
        ensureRoom(peopleCount < people.length && donorCount < donors.length);
        ensureUniqueId(id);
        Donor donor = new Donor(id, name, phone, type, age);
        donors[donorCount++] = donor; people[peopleCount++] = donor;
        return donor;
    }
    public Recipient addRecipient(int id, String name, String phone, String type, int units) {
        ensureRoom(peopleCount < people.length && recipientCount < recipients.length);
        ensureUniqueId(id);
        Recipient recipient = new Recipient(id, name, phone, type, units);
        recipients[recipientCount++] = recipient; people[peopleCount++] = recipient;
        return recipient;
    }
    public Person findPerson(int id) {
        for (int i=0; i<peopleCount; i++) if (people[i].getId()==id) return people[i];
        return null;
    }
    public boolean removePerson(int id) {
        for (int i=0; i<peopleCount; i++) if (people[i].getId()==id) {
            Person found=people[i]; shiftLeft(people, i, peopleCount--);
            if (found instanceof Donor) { int p=indexDonor(id); shiftLeft(donors,p,donorCount--); }
            else { int p=indexRecipient(id); shiftLeft(recipients,p,recipientCount--); }
            return true;
        }
        return false;
    }
    public Donor[] findDonorsByType(String type) {
        return findDonorsByType(type, 0);
    }
    /** Overloaded search: filter by blood type and a minimum donor age. */
    public Donor[] findDonorsByType(String type, int minimumAge) {
        if (!BloodType.isValid(type)) throw new IllegalArgumentException("Invalid blood type.");
        if (minimumAge < 0 || minimumAge > 65) throw new IllegalArgumentException("Minimum age must be 0-65.");
        Donor[] matches=new Donor[donorCount]; int n=0;
        for(int i=0;i<donorCount;i++) if(donors[i].getBloodType().equalsIgnoreCase(type) && donors[i].getAge()>=minimumAge) matches[n++]=donors[i];
        Donor[] result=new Donor[n]; for(int i=0;i<n;i++) result[i]=matches[i]; return result;
    }
    public int getStock(String type) { return stock[indexType(type)]; }
    public void recordDonation(int donorId, int units) {
        if(units<=0) throw new IllegalArgumentException("Units must be positive.");
        Person p=findPerson(donorId);
        if(!(p instanceof Donor)) throw new IllegalArgumentException("Donor ID was not found.");
        Donor donor=(Donor)p; stock[indexType(donor.getBloodType())]+=units; donor.recordDonation();
    }
    public boolean fulfill(int requestId) {
        Recipient recipient=null;
        for(int i=0;i<recipientCount;i++) if(recipients[i].getId()==requestId) recipient=recipients[i];
        if(recipient==null) throw new IllegalArgumentException("Request ID was not found.");
        if(recipient.isFulfilled()) throw new IllegalArgumentException("Request is already fulfilled.");
        int index=indexType(recipient.getBloodType());
        if(stock[index]<recipient.getUnitsRequested()) return false;
        stock[index]-=recipient.getUnitsRequested(); recipient.markFulfilled(); return true;
    }
    public Person[] getPeople() { Person[] copy=new Person[peopleCount]; for(int i=0;i<peopleCount;i++) copy[i]=people[i]; return copy; }
    public Donor[] getDonors() { Donor[] copy=new Donor[donorCount]; for(int i=0;i<donorCount;i++) copy[i]=donors[i]; return copy; }
    public Recipient[] getRecipients() { Recipient[] copy=new Recipient[recipientCount]; for(int i=0;i<recipientCount;i++) copy[i]=recipients[i]; return copy; }
    private void ensureUniqueId(int id) { if(findPerson(id)!=null) throw new IllegalArgumentException("ID already exists."); }
    private void ensureRoom(boolean room) { if(!room) throw new IllegalStateException("Storage is full."); }
    private int indexType(String type) { if(!BloodType.isValid(type)) throw new IllegalArgumentException("Invalid blood type."); for(int i=0;i<TYPES.length;i++) if(TYPES[i].equalsIgnoreCase(type.trim())) return i; throw new IllegalArgumentException("Invalid blood type."); }
    private int indexDonor(int id) { for(int i=0;i<donorCount;i++) if(donors[i].getId()==id)return i; return -1; }
    private int indexRecipient(int id) { for(int i=0;i<recipientCount;i++) if(recipients[i].getId()==id)return i; return -1; }
    private static void shiftLeft(Object[] array, int at, int oldCount) { for(int i=at;i<oldCount-1;i++) array[i]=array[i+1]; array[oldCount-1]=null; }
}


package bloodbank;

/** Small dependency-free checks for core business rules. */
public final class SelfTest {
    private SelfTest() { }
    public static void main(String[] args) {
        BloodBank b=new BloodBank();
        Donor d=b.addDonor(1,"Test Donor","555-0100","O+",22);
        Recipient r=b.addRecipient(2,"Test Patient","555-0101","O+",2);
        check(b.findPerson(1)==d,"search finds donor");
        check(b.findDonorsByType("O+").length==1,"type filter");
        check(b.findDonorsByType("O+",25).length==0,"overloaded type-and-age filter");
        b.recordDonation(1,3); check(b.getStock("O+")==3,"donation increases stock");
        check(b.fulfill(2),"request is fulfilled with enough stock");
        check(b.getStock("O+")==1 && r.isFulfilled(),"fulfillment deducts units");
        check(b.removePerson(1) && b.findPerson(1)==null,"manual array removal");
        boolean rejected=false; try { b.addDonor(3,"Bad","555","X",20); } catch(IllegalArgumentException e) { rejected=true; }
        check(rejected,"invalid blood type is rejected");
        System.out.println("All 8 checks passed.");
    }
    private static void check(boolean condition,String message){if(!condition)throw new AssertionError("FAILED: "+message);System.out.println("PASS: "+message);}
}


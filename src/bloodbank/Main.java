package bloodbank;

import java.util.Scanner;

public final class Main {
    private static final Scanner IN=new Scanner(System.in);
    private static final BloodBank BANK=new BloodBank();
    private static int nextId=1;
    private Main() { }
    public static void main(String[] args) {
        seedDemoData();
        boolean running=true;
        while(running) {
            printMenu(); int choice=readInt("Choose: ");
            try {
                switch(choice) {
                    case 1 -> addDonor(); case 2 -> addRecipient(); case 3 -> listPeople();
                    case 4 -> searchDonor(); case 5 -> donate(); case 6 -> fulfillRequest();
                    case 7 -> showStock(); case 8 -> removePerson(); case 0 -> running=false;
                    default -> System.out.println("Choose a menu item from 0 to 8.");
                }
            } catch(IllegalArgumentException | IllegalStateException ex) { System.out.println("Cannot complete: "+ex.getMessage()); }
        }
        System.out.println("Thank you. Blood bank closed.");
    }
    private static void printMenu() {
        System.out.println("\n=== BLOOD DONATION MANAGEMENT SYSTEM ===");
        System.out.println("1 Add donor | 2 Add recipient/request | 3 List people | 4 Search donors by blood type");
        System.out.println("5 Record donation | 6 Fulfill request | 7 Show stock | 8 Remove person | 0 Exit");
    }
    private static void addDonor() { String name=readText("Name: "), phone=readText("Phone: "), type=readText("Blood type (O-, O+, A-, A+, B-, B+, AB-, AB+): "); int age=readInt("Age (18-65): "); Donor d=BANK.addDonor(nextId++,name,phone,type,age); System.out.println("Added "+d.describe()); }
    private static void addRecipient() { String name=readText("Name: "), phone=readText("Phone: "), type=readText("Blood type: "); int units=readInt("Units requested: "); Recipient r=BANK.addRecipient(nextId++,name,phone,type,units); System.out.println("Added "+r.describe()); }
    private static void listPeople() { Person[] people=BANK.getPeople(); if(people.length==0){System.out.println("No records.");return;} for(Person p:people) System.out.println(p.describe()); }
    private static void searchDonor() { String type=readText("Blood type: "); Donor[] found=BANK.findDonorsByType(type); if(found.length==0)System.out.println("No matching donors."); else for(Donor d:found)System.out.println(d.describe()); }
    private static void donate() { int id=readInt("Donor ID: "), units=readInt("Units to add: "); BANK.recordDonation(id,units); System.out.println("Donation recorded."); }
    private static void fulfillRequest() { int id=readInt("Request ID: "); if(BANK.fulfill(id))System.out.println("Request fulfilled; stock updated."); else System.out.println("Not enough matching blood in stock."); }
    private static void showStock() { for(String type:BloodType.all())System.out.printf("%-4s %d unit(s)%n",type,BANK.getStock(type)); }
    private static void removePerson() { int id=readInt("Person ID: "); System.out.println(BANK.removePerson(id)?"Record removed.":"ID not found."); }
    private static String readText(String prompt) { System.out.print(prompt); return IN.nextLine().trim(); }
    private static int readInt(String prompt) { while(true){System.out.print(prompt);String s=IN.nextLine().trim();try{return Integer.parseInt(s);}catch(NumberFormatException e){System.out.println("Enter a whole number.");}} }
    private static void seedDemoData() { BANK.addDonor(nextId++,"Amina Demo","+996 555 000001","O+",25); BANK.addDonor(nextId++,"Timur Demo","+996 555 000002","A-",31); BANK.addRecipient(nextId++,"Patient Demo","+996 555 000003","O+",2); }
}


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

// Interface for generating reports
interface Reportable {
    void generateReport();
}

// Abstract class for Users
abstract class User {
    protected String userId;
    protected String name;
    
    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }
    
    public abstract void displayRole();
}

// Donor class extending User
class Donor extends User {
    private String bloodGroup;
    
    public Donor(String userId, String name, String bloodGroup) {
        super(userId, name);
        this.bloodGroup = bloodGroup;
    }
    
    @Override
    public void displayRole() {
        System.out.println("Role: Donor | Name: " + name + " | Blood Group: " + bloodGroup);
    }
    
    public String getBloodGroup() { 
        return bloodGroup; 
    }
}

// Main System class - ONLY ONE public class
public class BloodBankSystemV2 implements Reportable {
    private ArrayList<Donor> donors;
    private Map<String, Integer> inventory;
    
    public BloodBankSystemV2() {
        donors = new ArrayList<>();
        inventory = new HashMap<>();
        String[] groups = {"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
        for(String g : groups) {
            inventory.put(g, 0);
        }
    }
    
    public void addDonor(String id, String name, String bg) {
        try {
            if(!inventory.containsKey(bg)) {
                throw new Exception("Invalid Blood Group!");
            }
            donors.add(new Donor(id, name, bg));
            System.out.println("[SUCCESS] Donor added successfully!");
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
    
    public void donateBlood(String id, int units) {
        try {
            if(units <= 0) {
                throw new Exception("Units must be greater than zero.");
            }
            for(Donor d : donors) {
                if(d.userId.equals(id)) {
                    inventory.put(d.getBloodGroup(), inventory.get(d.getBloodGroup()) + units);
                    System.out.println("[SUCCESS] Donation successful! " + units + " units of " + d.getBloodGroup() + " added.");
                    return;
                }
            }
            throw new Exception("Donor ID not found.");
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
    
    public void requestBlood(String bg, int units) {
        try {
            if(!inventory.containsKey(bg)) {
                throw new Exception("Invalid Blood Group!");
            }
            if(inventory.get(bg) >= units) {
                inventory.put(bg, inventory.get(bg) - units);
                System.out.println("[SUCCESS] Request Approved! Issued " + units + " units of " + bg);
            } else {
                throw new Exception("Insufficient stock. Available: " + inventory.get(bg) + " units.");
            }
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
    
    @Override
    public void generateReport() {
        System.out.println("\n=== BLOOD BANK INVENTORY REPORT ===");
        for(Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units");
        }
        System.out.println("===================================\n");
    }
    
    // MAIN METHOD IS INSIDE THE SAME CLASS
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BloodBankSystemV2 bank = new BloodBankSystemV2();
        
        // Pre-populate some data
        bank.addDonor("D01", "John Smith", "O+");
        bank.donateBlood("D01", 5);
        
        boolean running = true;
        while(running) {
            System.out.println("\n--- BLOOD BANK MENU ---");
            System.out.println("1. Add New Donor");
            System.out.println("2. Log Blood Donation");
            System.out.println("3. Request Blood");
            System.out.println("4. View Inventory Report");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch(choice) {
                    case 1:
                        System.out.print("Enter Donor ID: "); 
                        String id = scanner.nextLine();
                        System.out.print("Enter Name: "); 
                        String name = scanner.nextLine();
                        System.out.print("Enter Blood Group (e.g., A+): "); 
                        String bg = scanner.nextLine();
                        bank.addDonor(id, name, bg);
                        break;
                    case 2:
                        System.out.print("Enter Donor ID: "); 
                        String dId = scanner.nextLine();
                        System.out.print("Enter Units to Donate: "); 
                        int units = Integer.parseInt(scanner.nextLine());
                        bank.donateBlood(dId, units);
                        break;
                    case 3:
                        System.out.print("Enter Blood Group Needed: "); 
                        String rBg = scanner.nextLine();
                        System.out.print("Enter Units Needed: "); 
                        int rUnits = Integer.parseInt(scanner.nextLine());
                        bank.requestBlood(rBg, rUnits);
                        break;
                    case 4:
                        bank.generateReport();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;
                    default:
                        System.out.println("[ERROR] Invalid option! Please choose 1-5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Please enter a valid number.");
            }
        }
        scanner.close();
    }
}
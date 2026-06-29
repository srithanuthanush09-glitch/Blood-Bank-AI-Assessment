class Donor {
    String donorId;
    String name;
    String bloodGroup;
    String phone;  
    public Donor(String donorId, String name, String bloodGroup, String phone) {
        this.donorId = donorId;
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
    } 
    public void displayInfo() {
        System.out.println("donor id: " + donorId);
        System.out.println("name: " + name);
        System.out.println("blood group: " + bloodGroup);
        System.out.println("phone: " + phone);
    }
}
class BloodBank {
    Donor[] donors;
    int donorCount;
    int[] inventory;
    String[] bloodGroups;
    int donationCount;
    public BloodBank() {
        donors = new Donor[100];
        donorCount = 0;
        donationCount = 0;
        bloodGroups = new String[]{"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
        inventory = new int[8];
        for(int i = 0; i < 8; i++) {
            inventory[i] = 0;
        }
    }
    public void registerDonor(String id, String name, String bloodGroup, String phone) {
        donors[donorCount] = new Donor(id, name, bloodGroup, phone);
        donorCount++;
        System.out.println("donor registered: " + name);
    }
    public void searchDonorByBloodGroup(String bloodGroup) {
        System.out.println("\nSearching donors with blood group: " + bloodGroup);
        boolean found = false;   
        for(int i = 0; i < donorCount; i++) {
            if(donors[i].bloodGroup.equals(bloodGroup)) {
                donors[i].displayInfo();
                System.out.println("---");
                found = true;
            }
        }
        if(!found) {
            System.out.println("number of donors found with bloodgroup: " + bloodGroup);
        }
    }
    public void logBloodDonation(String donorId, String bloodGroup, int units) {
        boolean donorFound = false;
        for(int i = 0; i < donorCount; i++) {
            if(donors[i].donorId.equals(donorId)) {
                donorFound = true;
                break;
            }
        }
        if(!donorFound) {
            System.out.println("Donor not found!");
            return;
        }
        for(int i = 0; i < bloodGroups.length; i++) {
            if(bloodGroups[i].equals(bloodGroup)) {
                inventory[i] += units;
                break;
            }
        }
        donationCount++;
        System.out.println("donation logged: " + units + " units of " + bloodGroup);
        generateReceipt(donationCount, donorId, bloodGroup, units);
    }
    public void generateReceipt(int receiptId, String donorId, String bloodGroup, int units) {
        System.out.println("\n--- donation receipt #" + receiptId + " ---");
        System.out.println("donar id: " + donorId);
        System.out.println("blood group: " + bloodGroup);
        System.out.println("units donated: " + units);
        System.out.println("--------------------------------\n");
    }
    public void viewInventoryReport() {
        System.out.println("\n=== BLOOD INVENTORY REPORT ===");
        for(int i = 0; i < bloodGroups.length; i++) {
            System.out.println(bloodGroups[i] + ": " + inventory[i] + " units");
        }
        System.out.println("==============================\n");
    }  
    public boolean checkInventoryAvailability(String bloodGroup, int unitsNeeded) {
        for(int i = 0; i < bloodGroups.length; i++) {
            if(bloodGroups[i].equals(bloodGroup)) {
                System.out.println("checking " + bloodGroup + ": available = " + 
                                   inventory[i] + ", needed = " + unitsNeeded);            
                if(inventory[i] >= unitsNeeded) {
                    System.out.println("status: available");
                    return true;
                } else {
                    System.out.println("status: insufficient");
                    return false;
                }
            }
        }
        return false;
    }  
    public void processBloodRequest(String bloodGroup, int units, String requestId) {
        System.out.println("\nprocessing request #" + requestId);
        if(checkInventoryAvailability(bloodGroup, units)) {
            for(int i = 0; i < bloodGroups.length; i++) {
                if(bloodGroups[i].equals(bloodGroup)) {
                    inventory[i] -= units;
                    break;
                }
            }
            System.out.println("request approved: " + units + " units of " + bloodGroup + " issued");
        } else {
            System.out.println("request rejected: insufficient " + bloodGroup + " blood");
        }
    }
}
public class BloodBankSystemV1 {
    public static void main(String[] args) {
        System.out.println("=== BLOOD BANK MANAGEMENT SYSTEM ===\n");
        BloodBank bank = new BloodBank();
        System.out.println("--- registering donors ---");
        bank.registerDonor("D01", "thanu", "O+", "+940714318064");
        bank.registerDonor("D02", "kavi", "A+", "+940772345678");
        bank.registerDonor("D03", "sri", "B+", "+940723423456");
        bank.registerDonor("D04", "abi", "O+", "+940746574890");
        System.out.println("\n--- logging donations ---");
        bank.logBloodDonation("D01", "O+", 2);
        bank.logBloodDonation("D02", "A+", 1);
        bank.logBloodDonation("D03", "B+", 3);
        bank.logBloodDonation("D04", "O+", 1);
        bank.viewInventoryReport();
        System.out.println("--- searching donors ---");
        bank.searchDonorByBloodGroup("O+");
        System.out.println("\n--- processing requests ---");
        bank.processBloodRequest("O+", 1, "REQ001");
        bank.processBloodRequest("A+", 5, "REQ002");  
        bank.processBloodRequest("B+", 2, "REQ003");
        bank.viewInventoryReport();
    }
}


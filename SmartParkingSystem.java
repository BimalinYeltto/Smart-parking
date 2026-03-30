import java.util.Scanner;

public class SmartParkingSystem {

    int totalSlots = 50;
    int occupiedSlots;
    int availableSlots;

    void getParkingInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter occupied parking slots: ");
        occupiedSlots = sc.nextInt();
    }

    void calculateAvailableSlots() {
        availableSlots = totalSlots - occupiedSlots;
    }

    void analyzeParking() {
        System.out.println("\n--- Smart Parking Slot Management System ---");
        System.out.println("Total Slots      : " + totalSlots);
        System.out.println("Occupied Slots   : " + occupiedSlots);
        System.out.println("Available Slots  : " + availableSlots);

        if (availableSlots > 20) {
            System.out.println("Status: Parking Available");
            System.out.println("Action: Vehicles can enter easily.");
        } 
        else if (availableSlots >= 5) {
            System.out.println("Status: Parking Almost Full");
            System.out.println("Action: Guide vehicles carefully.");
        } 
        else {
            System.out.println("Status: Parking Full");
            System.out.println("Action: Redirect vehicles to another area.");
        }
    }

    void systemSuggestion() {
        if (availableSlots < 5)
            System.out.println("System Suggestion: Open overflow parking zone.");
        else
            System.out.println("System Suggestion: Current parking is manageable.");
    }

    public static void main(String[] args) {
        SmartParkingSystem obj = new SmartParkingSystem();

        obj.getParkingInput();
        obj.calculateAvailableSlots();
        obj.analyzeParking();
        obj.systemSuggestion();
    }
}
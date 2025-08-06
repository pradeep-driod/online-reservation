import java.util.*;

public class OnlineReservationSystem {

    // Reservation inner class
    static class Reservation {
        String pnr;
        String name;
        int age;
        String trainNumber;
        String trainName;
        String classType;
        String journeyDate;
        String from;
        String to;

        Reservation(String pnr, String name, int age, String trainNumber, String trainName,
                    String classType, String journeyDate, String from, String to) {
            this.pnr = pnr;
            this.name = name;
            this.age = age;
            this.trainNumber = trainNumber;
            this.trainName = trainName;
            this.classType = classType;
            this.journeyDate = journeyDate;
            this.from = from;
            this.to = to;
        }
    }

    static Scanner sc = new Scanner(System.in);
    static String loginId = "admin";
    static String password = "1234";
    static Map<String, Reservation> reservations = new HashMap<>();

    public static void main(String[] args) {
        if (!login()) {
            System.out.println("Invalid credentials! Exiting...");
            return;
        }

        int choice;
        do {
            System.out.println("\n=== ONLINE RESERVATION SYSTEM ===");
            System.out.println("1. Make Reservation");
            System.out.println("2. Cancel Reservation");
            System.out.println("3. View All Reservations");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a number!");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    makeReservation();
                    break;
                case 2:
                    cancelReservation();
                    break;
                case 3:
                    viewReservations();
                    break;
                case 4:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }

    static boolean login() {
        System.out.println("=== LOGIN FORM ===");
        System.out.print("Enter Login ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();
        return id.equals(loginId) && pass.equals(password);
    }

    static void makeReservation() {
        System.out.println("\n=== RESERVATION FORM ===");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        // Age input with validation
        System.out.print("Enter Age: ");
        int age;
        while (!sc.hasNextInt()) {
            System.out.println("Please enter a valid age (number only)!");
            sc.next();
        }
        age = sc.nextInt();
        sc.nextLine(); // FIX: consume leftover newline

        System.out.print("Enter Train Number: ");
        String trainNumber = sc.nextLine();
        String trainName = getTrainName(trainNumber);

        System.out.print("Enter Class Type (Sleeper/AC/First Class): ");
        String classType = sc.nextLine();
        System.out.print("Enter Date of Journey (DD-MM-YYYY): ");
        String date = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();

        String pnr = generatePNR();
        Reservation r = new Reservation(pnr, name, age, trainNumber, trainName, classType, date, from, to);
        reservations.put(pnr, r);

        System.out.println("Reservation Successful! Your PNR: " + pnr);
    }

    static void cancelReservation() {
        System.out.println("\n=== CANCELLATION FORM ===");
        System.out.print("Enter PNR Number: ");
        String pnr = sc.nextLine();

        if (reservations.containsKey(pnr)) {
            Reservation r = reservations.get(pnr);
            System.out.println("PNR Found! Passenger Name: " + r.name + ", Train: " + r.trainName);
            System.out.print("Confirm Cancellation? (yes/no): ");
            String confirm = sc.nextLine();
            if (confirm.equalsIgnoreCase("yes")) {
                reservations.remove(pnr);
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("Invalid PNR Number!");
        }
    }

    static void viewReservations() {
        System.out.println("\n=== ALL RESERVATIONS ===");
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation r : reservations.values()) {
            System.out.println("PNR: " + r.pnr + ", Name: " + r.name + ", Age: " + r.age +
                               ", Train: " + r.trainName + ", Date: " + r.journeyDate +
                               ", From: " + r.from + " To: " + r.to);
        }
    }

    static String getTrainName(String trainNumber) {
        switch (trainNumber) {
            case "12345": return "Rajdhani Express";
            case "54321": return "Shatabdi Express";
            case "98765": return "Duronto Express";
            default: return "Express Train";
        }
    }

    static String generatePNR() {
        return "PNR" + (1000 + reservations.size() + 1);
    }
}


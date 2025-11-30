package pkg1;

import java.util.Scanner;
public class CameraRentalApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Default login
        User user = new User("admin", "admin123");

        CameraService cameraService = new CameraService();
        WalletService walletService = new WalletService();

        System.out.println("+----------------------------------+");
        System.out.println("|  WELCOME TO CAMERA RENTAL APP    |");
        System.out.println("+----------------------------------+");

        System.out.print("USERNAME: ");
        String u = sc.nextLine();

        System.out.print("PASSWORD: ");
        String p = sc.nextLine();

        if (!u.equals(user.getUsername()) || !p.equals(user.getPassword())) {
            System.out.println("Invalid login! Exiting...");
            return;
        }

        int choice;

        do {
            System.out.println("\n1. MY CAMERA");
            System.out.println("2. RENT A CAMERA");
            System.out.println("3. VIEW ALL CAMERAS");
            System.out.println("4. MY WALLET");
            System.out.println("5. EXIT");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    cameraMenu(sc, user, cameraService);
                    break;

                case 2:
                    rentCamera(sc, user, cameraService);
                    break;

                case 3:
                    viewAllCameras(cameraService);
                    break;

                case 4:
                    walletMenu(sc, user, walletService);
                    break;

                case 5:
                    System.out.println("Thank you for using the app!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }

    // ---------------- MY CAMERA MENU -----------------

    private static void cameraMenu(Scanner sc, User user, CameraService service) {
        int opt;

        do {
            System.out.println("\n1. ADD");
            System.out.println("2. REMOVE");
            System.out.println("3. VIEW MY CAMERAS");
            System.out.println("4. GO BACK");
            System.out.print("Enter option: ");
            opt = sc.nextInt();

            switch (opt) {
                case 1:
                    addCamera(sc, user, service);
                    break;
                case 2:
                    removeCamera(sc, user, service);
                    break;
                case 3:
                    viewMyCameras(user, service);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        } while (true);
    }

    private static void addCamera(Scanner sc, User user, CameraService service) {
        sc.nextLine();  
        System.out.print("Enter Camera Brand: ");
        String brand = sc.nextLine();
        System.out.print("Enter Camera Model: ");
        String model = sc.nextLine();
        System.out.print("Enter Price Per Day: ");
        double price = sc.nextDouble();

        Camera cam = service.addCamera(brand, model, price, user.getUsername());
        user.addCamera(cam.getId());

        System.out.println("Camera Added Successfully!");
    }

    private static void removeCamera(Scanner sc, User user, CameraService service) {
        System.out.print("Enter Camera ID to remove: ");
        int id = sc.nextInt();

        if (service.removeCamera(id, user.getUsername())) {
            user.removeCamera(id);
            System.out.println("Camera removed successfully!");
        } else {
            System.out.println("Invalid Camera ID or Not Your Camera!");
        }
    }

    private static void viewMyCameras(User user, CameraService service) {
        System.out.println("\nYOUR CAMERAS:");
        System.out.println("ID   BRAND       MODEL       PRICE/DAY  STATUS");

        for (Camera cam : service.getUserCameras(user.getUsername())) {
            System.out.println(cam.toString());
        }
    }

    // ---------------- RENT CAMERA -----------------

    private static void rentCamera(Scanner sc, User user, CameraService service) {
        System.out.println("\nAVAILABLE CAMERAS:");
        System.out.println("ID   BRAND       MODEL       PRICE/DAY  STATUS");

        for (Camera cam : service.getAvailableCameras()) {
            System.out.println(cam.toString());
        }

        System.out.print("\nEnter camera ID to rent: ");
        int id = sc.nextInt();

        Camera cam = service.getCameraById(id);

        if (cam == null || cam.getStatus().equals("Rented")) {
            System.out.println("Invalid ID or Camera already rented!");
            return;
        }

        if (user.deduct(cam.getPricePerDay())) {
            cam.setStatus("Rented");
            System.out.println("Camera rented successfully!");
        } else {
            System.out.println("ERROR: Insufficient wallet balance!");
        }
    }

    // ---------------- VIEW ALL CAMERAS -----------------

    private static void viewAllCameras(CameraService service) {
        System.out.println("\nALL CAMERAS:");
        System.out.println("ID   BRAND       MODEL       PRICE/DAY  STATUS");

        for (Camera cam : service.getAllCameras()) {
            System.out.println(cam.toString());
        }
    }

    // ---------------- WALLET MENU -----------------

    private static void walletMenu(Scanner sc, User user, WalletService service) {
        System.out.println("YOUR WALLET BALANCE: INR " + user.getWalletBalance());

        System.out.print("Do you want to deposit money? (1.Yes / 2.No): ");
        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            service.addMoney(user, amount);
        }
    }
}
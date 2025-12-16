package view;

import java.util.Scanner;
import controller.ServiceController;
import controller.TransactionController;

public class AdminView {

    private Scanner scan = new Scanner(System.in);
    private ServiceController sc = new ServiceController();
    private TransactionController tc = new TransactionController();

    public void menu() {
        int choice;
        do {
            System.out.println("=== ADMIN MENU ===");
            System.out.println("1. View Services");
            System.out.println("2. View All Transactions");
            System.out.println("3. View Finished Transactions");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            choice = scan.nextInt(); scan.nextLine();

            switch (choice) {
                case 1:
                    sc.getAllServices().forEach(s ->
                        System.out.println(s.getServiceID() + " - " + s.getServiceName())
                    );
                    break;
                case 2:
                    tc.viewAllTransactions().forEach(t ->
                        System.out.println(t.getTransactionID() + " - " + t.getStatus())
                    );
                    break;
                case 3:
                    tc.viewFinishedTransactions().forEach(t ->
                        System.out.println(t.getTransactionID() + " - Finished")
                    );
                    break;
            }
        } while (choice != 0);
    }
}

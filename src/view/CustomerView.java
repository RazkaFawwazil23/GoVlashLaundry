package view;

import java.util.Scanner;
import controller.TransactionController;

public class CustomerView {

    private Scanner scan = new Scanner(System.in);
    private TransactionController tc = new TransactionController();
    private int customerID;

    public CustomerView(int customerID) {
        this.customerID = customerID;
    }

    public void menu() {
        int choice;
        do {
            System.out.println("=== CUSTOMER MENU ===");
            System.out.println("1. View My Transactions");
            System.out.println("2. Create Transaction");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            choice = scan.nextInt(); scan.nextLine();

            switch (choice) {
                case 1:
                    tc.viewCustomerHistory(customerID).forEach(t ->
                        System.out.println(t.getTransactionID() + " - " + t.getStatus())
                    );
                    break;
                case 2:
                    System.out.print("Service ID: ");
                    int sid = scan.nextInt();
                    System.out.print("Weight: ");
                    double w = scan.nextDouble();
                    scan.nextLine();

                    if (tc.createTransaction(customerID, sid, w)) {
                        System.out.println("Transaction created!");
                    } else {
                        System.out.println("Invalid weight!");
                    }
                    break;
            }
        } while (choice != 0);
    }
}

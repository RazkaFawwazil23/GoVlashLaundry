package view;

import java.util.Scanner;
import controller.TransactionController;

public class ReceptionistView {

    private Scanner scan = new Scanner(System.in);
    private TransactionController tc = new TransactionController();

    public void menu() {
        System.out.println("=== RECEPTIONIST MENU ===");
        tc.viewPendingTransactions().forEach(t ->
            System.out.println(t.getTransactionID())
        );

        System.out.print("Transaction ID: ");
        int tid = scan.nextInt();
        System.out.print("Staff ID: ");
        int sid = scan.nextInt();
        scan.nextLine();

        tc.assignStaff(tid, sid);
        System.out.println("Assigned!");
    }
}

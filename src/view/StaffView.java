package view;

import java.util.Scanner;
import controller.TransactionController;

public class StaffView {

    private Scanner scan = new Scanner(System.in);
    private TransactionController tc = new TransactionController();
    private int staffID;

    public StaffView(int staffID) {
        this.staffID = staffID;
    }

    public void menu() {
        tc.viewStaffTransactions(staffID).forEach(t ->
            System.out.println(t.getTransactionID())
        );

        System.out.print("Finish transaction ID: ");
        int tid = scan.nextInt();
        scan.nextLine();

        tc.finishTransaction(tid);
        System.out.println("Finished!");
    }
}

package view;

import java.util.Scanner;
import controller.UserController;
import model.User;

public class LoginView {

    private Scanner scan = new Scanner(System.in);
    private UserController uc = new UserController();

    public User login() {
        System.out.print("Email: ");
        String email = scan.nextLine();
        System.out.print("Password: ");
        String pass = scan.nextLine();
        return uc.login(email, pass);
    }
}

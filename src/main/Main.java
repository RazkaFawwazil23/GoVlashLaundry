package main;

import model.User;
import view.LoginView;

public class Main {
    public static void main(String[] args) {
        LoginView lv = new LoginView();
        User user = lv.login();

        if (user == null) {
            System.out.println("Login failed");
            return;
        }

        System.out.println("Welcome " + user.getUserName()
            + " (" + user.getUserRole() + ")");
    }
}

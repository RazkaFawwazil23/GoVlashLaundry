package controller;

import dataaccess.UserDA;
import model.User;

public class UserController {
    private UserDA userDA = new UserDA();

    public User login(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) return null;
        return userDA.login(email, password);
    }
}

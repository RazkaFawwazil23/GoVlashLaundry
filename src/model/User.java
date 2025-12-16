package model;

public class User {
    private int userID;
    private String userName;
    private String userEmail;
    private String userRole;
    private String userDOB;

    public User(int id, String name, String email, String role, String dob) {
        this.userID = id;
        this.userName = name;
        this.userEmail = email;
        this.userRole = role;
        this.userDOB = dob;
    }

    public int getUserID() { return userID; }
    public String getUserName() { return userName; }
    public String getUserEmail() { return userEmail; }
    public String getUserRole() { return userRole; }
    public String getUserDOB() { return userDOB; }
}

package org.example;

public class UserService {
    private Database database;

    public UserService(Database database) {
        this.database = database;
    }

    public void registerUser(String username) {
        System.out.println("Registering new user: " + username);
        database.saveUser(username);
    }
}
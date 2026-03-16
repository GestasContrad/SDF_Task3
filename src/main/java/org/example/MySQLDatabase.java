package org.example;

public class MySQLDatabase implements Database {
    @Override
    public void saveUser(String username) {
        System.out.println("Saving user '" + username + "' to MySQL Database...");
    }
}
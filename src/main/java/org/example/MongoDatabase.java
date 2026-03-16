package org.example;

public class MongoDatabase implements Database {
    @Override
    public void saveUser(String username) {
        System.out.println("Saving user '" + username + "' to Mongo Database...");
    }
}
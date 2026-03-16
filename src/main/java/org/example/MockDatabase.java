package org.example;

import java.util.ArrayList;
import java.util.List;

public class MockDatabase implements Database {
    private List<String> users = new ArrayList<>();

    @Override
    public void saveUser(String username) {
        users.add(username);
        System.out.println("Mocking DB: saved user '" + username + "' to internal list. Current users: " + users);
    }
}
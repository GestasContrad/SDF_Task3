package org.example;

public class Main {
    public static void main(String[] args) {
        //MySQL
        Database mysqlDb = new MySQLDatabase();
        UserService service1 = new UserService(mysqlDb);
        service1.registerUser("Adel");

        System.out.println(" ");

        //MongoDB
        Database mongoDb = new MongoDatabase();
        UserService service2 = new UserService(mongoDb);
        service2.registerUser("Stas");

        System.out.println(" ");

        //Mock
        Database mockDb = new MockDatabase();
        UserService testService = new UserService(mockDb);
        testService.registerUser("Stavr");
    }
}
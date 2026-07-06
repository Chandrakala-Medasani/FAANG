package com.encapsulation;

public class LoginEncap {

    public static void main(String[] args) {

        Login l = new Login();
        l.setUsername("test123@gmail.com");
        l.setPassword("Test@123");
        l.validateLogin();
    }
}

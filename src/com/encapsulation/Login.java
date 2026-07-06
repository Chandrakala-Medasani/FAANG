package com.encapsulation;

public class Login {

    private String Username;
    private String Password;

    public void setUsername(String username) {
        Username = username;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public  void validateLogin(){
        if(Username!=(null)&&Password!=(null))
            System.out.println("Login data received");
    }
}

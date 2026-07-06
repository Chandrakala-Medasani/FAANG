package com.variabletypes;

public class InstanceVariable {

    int empId = 5;
    String empName = "venkat";

    public static void main(String[] args) {
        InstanceVariable iv = new InstanceVariable();
        System.out.println(iv.empId);
        System.out.println(iv.empName);
    }
}

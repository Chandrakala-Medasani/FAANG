package com.encapsulation;

public class Employee {

    int eNo;
    String ename;
    String elocation;

    public void setENo(int eNo){
        this.eNo=eNo;
    }

    public int getENo(){
        return eNo;
    }

    public void setEname(String ename){
        this.ename=ename;
    }

    public String getEname(){
        return ename;
    }

    public void setElocation(String elocation){
        this.elocation=elocation;
    }

    public String getElocation(){
        return elocation;
    }
}

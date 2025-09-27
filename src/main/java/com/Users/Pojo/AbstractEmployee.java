package com.Users.Pojo;

public abstract class AbstractEmployee extends User{


    @Override
    public String toString() {
        return "Employee: "+ getName() + "ID: " + getId() ;
    }

}

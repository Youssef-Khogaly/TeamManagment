package com.Users.Pojo;

public class Engineer extends AbstractEmployee{

    @Override
    public String toString() {
        return "Engineer:" +getName() + " ID:"+getId() ;
    }

    @Override
    public UserRole getRole() {
        return UserRole.ENGINEER;
    }
}

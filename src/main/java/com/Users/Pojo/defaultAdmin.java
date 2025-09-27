package com.Users.Pojo;

public class defaultAdmin extends AbstractAdmin {


    @Override
    public String toString() {
        return "Default Admin:" +getName() + " ID:" + getId() ;
    }

    @Override
    public UserRole getRole() {
        return UserRole.DEFAULTADMIN;
    }
}

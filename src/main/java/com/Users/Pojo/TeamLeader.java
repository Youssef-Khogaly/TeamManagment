package com.Users.Pojo;

public class TeamLeader extends AbstractManager {

    @Override
    public String toString() {
        return  "TeamLeader:"+ getName() + " ID:" +getId();
    }

    @Override
    public UserRole getRole() {
        return UserRole.TEAMLEADER;
    }
}

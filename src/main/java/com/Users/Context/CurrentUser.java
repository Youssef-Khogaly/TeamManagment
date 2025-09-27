package com.Users.Context;

import com.Users.Pojo.User;

public class CurrentUser {
    private static User usr;
    public static User getCurrentUser() {
        return usr;
    }
    public static void setCurrentUser(User usr) {
        CurrentUser.usr = usr;
    }
    public static void clear(){
        usr = null;
    }
}

package com.Users.Pojo;

import java.util.List;

public abstract class AbstractManager extends AbstractEmployee{
    private List<AbstractEmployee> staffList;

    public List<AbstractEmployee> getStaffList() {
        return staffList;
    }

    public void setStaffList(List<AbstractEmployee> staffList) {
        this.staffList = staffList;
    }
    public void addStaff(AbstractEmployee staff){
        this.staffList.add(staff);
    }
    public void removeStaff(AbstractEmployee staff){
        staffList.remove(staff);
    }

}

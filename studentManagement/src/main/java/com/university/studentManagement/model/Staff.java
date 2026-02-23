package com.university.studentManagement.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Staff {
    private String NameStaff;
    private String TittleStaff;
    private double StaffSalary;

    public Staff(String nameStaff, String tittleStaff, double staffSalary) {
        NameStaff = nameStaff;
        TittleStaff = tittleStaff;
        this.StaffSalary = staffSalary;
    }

}

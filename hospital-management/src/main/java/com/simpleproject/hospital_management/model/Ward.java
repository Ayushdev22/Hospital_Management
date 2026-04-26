package com.simpleproject.hospital_management.model;

public class Ward {
    private int wardNo;
    private String specialization;
    private String wardBoyName ;

    public int getWardNo() {
        return wardNo;
    }

    public void setWardNo(int wardNo) {
        this.wardNo = wardNo;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getWardBoyName() {
        return wardBoyName;
    }

    public void setWardBoyName(String wardBoyName) {
        this.wardBoyName = wardBoyName;
    }
}

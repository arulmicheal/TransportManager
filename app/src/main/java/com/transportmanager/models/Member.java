package com.transportmanager.models;

public class Member {
    private long id;
    private String name;
    private String phone;
    private String address;
    private String joiningDate;

    public Member() {}

    public Member(long id, String name, String phone, String address, String joiningDate) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.joiningDate = joiningDate;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }
}

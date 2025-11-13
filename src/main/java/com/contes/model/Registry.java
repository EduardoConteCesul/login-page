package com.contes.model;

import org.bson.types.ObjectId;

public class Registry {

    private ObjectId id;
    private String userName;
    private String pass;

    public Registry() {}

    public Registry(String userName, String pass) {
        this.userName = userName;
        this.pass = pass;
    }

    public ObjectId getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
}

package com.apps.archive.Service;

import com.apps.archive.model.Userapp;

public interface UserService {
    public Userapp createUser(Userapp user);
    public boolean checkemail(String email);

}

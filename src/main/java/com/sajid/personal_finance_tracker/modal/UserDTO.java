package com.sajid.personal_finance_tracker.modal;

import java.util.List;


public class UserDTO {
    private String name;
    private int age;
    private String email;
    private String currency;
    private List<String> roles;

    public UserDTO(int age, String name, String email, String currency, List<String> roles) {
        this.age = age;
        this.name = name;
        this.email = email;
        this.currency = currency;
        this.roles = roles;
    }
}

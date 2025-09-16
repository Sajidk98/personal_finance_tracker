package com.sajid.personal_finance_tracker.modal;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.mongodb.lang.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


@Document(collection = "users")
public class UserEntity {
    @Id
    private String id;
    private String name;
    private int age;
    private String email;
    private String currency;

    @NonNull
    @JsonIgnore
    private String userName;
    @NonNull
    @JsonIgnore
    private String password;
    private List<String> roles;



    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public List<String> getRoles() {
        return roles;
    }

    public UserEntity() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCurrency() { return currency;}
    public void setCurrency(String currency) {this.currency = currency;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getUserName(){return userName;}
    public void setUserName(String userName){this.userName=userName;}

    public String getPassword(){return password;}
    public void setPassword(String password){this.password=password;}
}
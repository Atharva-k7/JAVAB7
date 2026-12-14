package org.example;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity

public class users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int user_id;

    @OneToMany(mappedBy = "user")
    private List<Expense> expenses =
            new ArrayList<>();
    private String name;

    private double phone_no;

    public users (){}


    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPhone_no() {
        return (long) phone_no;
    }

    public void setPhone_no(long phone_no) {
        this.phone_no = phone_no;
    }
    @Override
    public String toString(){
        return ("user ="+name+"\nphone"+phone_no+"\n\n");
    }
}

package com.example.currencyconverter.db;

import android.net.Uri;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Insert;
import androidx.room.PrimaryKey;

import java.util.ArrayList;

@Entity
public class Info {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String country;
    public String user_name ;
    public String profileImageUri;
    public String password;
    public String email ;

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return user_name;
    }

    public String getPassword() {
        return password;
    }

    public String getCountry() {
        return country;
    }
}

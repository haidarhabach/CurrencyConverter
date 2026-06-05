package com.example.currencyconverter.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface InfoDao {

    @Insert
    public void InsertInfo(Info... i);

    @Delete
    public void DeleteInfo(Info d);
    @Query("select * from Info where user_name= :user")
    public Info checkUserInfo(String user);
    @Update
    public void UpdateInfo(Info d);

    @Query("select * from Info where id= :id")
    Info getInfoById(int id);

    @Query("SELECT * from Info where id = :user_id LIMIT 1")
    public Info getUserByID(int user_id);
}

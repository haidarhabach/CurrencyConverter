package com.example.currencyconverter.db;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.ArrayList;
import java.util.List;
@Dao
public interface MassegDao {
    @Insert
    void insertMessage(Masseg message);

    @Query("DELETE from Masseg where userId= :id")
    public void DeleteUserRelatedToMasseg(int id);

    @Query("SELECT Masseg.id,Masseg.text,Masseg.timestamp,Masseg.userId, Info.user_name FROM Masseg INNER JOIN Info ON Masseg.userId = Info.id ORDER BY Masseg.timestamp ASC")
    LiveData<List<Masseg>>getAllMasseg();
}

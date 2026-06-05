package com.example.currencyconverter.db;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
@Database(entities = {Info.class, Masseg.class},version = 4)
public abstract  class AppDataBase extends RoomDatabase {
    public abstract InfoDao infoDao();
    public abstract MassegDao massegDao();

}

package com.example.currencyconverter.db;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@Entity(
        tableName = "Masseg",
        foreignKeys = @ForeignKey(
                entity = Info.class,
                parentColumns = "id",
                childColumns = "userId",
                onDelete = ForeignKey.CASCADE
        )
)
public class Masseg {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public String user_name;
    public int userId;     // FK here
    public String text;
    public long timestamp;

    // getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public long getTimestamp() { return timestamp; }
    public String getYmdDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date(timestamp));
    }
}

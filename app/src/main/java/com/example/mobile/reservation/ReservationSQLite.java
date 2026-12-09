package com.example.mobile.reservation;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ReservationSQLite extends SQLiteOpenHelper {
    public static final String TABLE = "reservation";
    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE + " (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "client TEXT NOT NULL, " +
                    "salle TEXT NOT NULL, " +
                    "date TEXT NOT NULL, " +
                    "statut TEXT NOT NULL);";

    public ReservationSQLite(Context context) {
        super(context, "reservation.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }
}
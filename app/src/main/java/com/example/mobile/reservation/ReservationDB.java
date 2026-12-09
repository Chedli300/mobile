package com.example.mobile.reservation;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ReservationDB {
    private SQLiteDatabase bdd;
    private final ReservationSQLite helper;

    public ReservationDB(Context context) {
        helper = new ReservationSQLite(context);
    }

    public void open() { bdd = helper.getWritableDatabase(); }
    public void close() { bdd.close(); }

    public long insert(Reservation r) {
        ContentValues v = new ContentValues();
        v.put("client", r.getClient());
        v.put("salle", r.getSalle());
        v.put("date", r.getDate());
        v.put("statut", "Confirmée");
        return bdd.insert(ReservationSQLite.TABLE, null, v);
    }

    public int update(int id, Reservation r) {
        ContentValues v = new ContentValues();
        v.put("client", r.getClient());
        v.put("salle", r.getSalle());
        v.put("date", r.getDate());
        return bdd.update(ReservationSQLite.TABLE, v, "id = " + id, null);
    }

    public int delete(int id) {
        return bdd.delete(ReservationSQLite.TABLE, "id = " + id, null);
    }

    public List<Reservation> getAll() {
        List<Reservation> liste = new ArrayList<>();
        Cursor c = bdd.query(ReservationSQLite.TABLE, null, null, null, null, null, "date");
        while (c.moveToNext()) {
            liste.add(new Reservation(c.getInt(0), c.getString(1),
                    c.getString(2), c.getString(3), c.getString(4)));
        }
        c.close();
        return liste;
    }

    public boolean estDejaReservee(String salle, String date) {
        Cursor c = bdd.query(ReservationSQLite.TABLE, null,
                "salle = ? AND date = ?", new String[]{salle, date}, null, null, null);
        boolean existe = c.getCount() > 0;
        c.close();
        return existe;
    }
    public boolean estDejaReservee(String salle, String date, int idExclu) {
        Cursor c = bdd.query(ReservationSQLite.TABLE, null,
                "salle = ? AND date = ? AND id <> ?",
                new String[]{salle, date, String.valueOf(idExclu)}, null, null, null);
        boolean existe = c.getCount() > 0;
        c.close();
        return existe;
    }
}
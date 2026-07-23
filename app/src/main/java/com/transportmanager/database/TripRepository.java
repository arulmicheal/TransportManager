package com.transportmanager.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.transportmanager.models.Trip;
import java.util.ArrayList;
import java.util.List;

public class TripRepository {
    private DatabaseHelper dbHelper;

    public TripRepository(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long addTrip(Trip trip) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_TRIP_MEMBER_ID, trip.getMemberId());
        values.put(DatabaseHelper.COLUMN_TRIP_DATE, trip.getDate());
        values.put(DatabaseHelper.COLUMN_TRIP_AMOUNT, trip.getAmount());
        values.put(DatabaseHelper.COLUMN_TRIP_DESTINATION, trip.getDestination());
        return db.insert(DatabaseHelper.TABLE_TRIPS, null, values);
    }

    public List<Trip> getTripsByMember(long memberId) {
        List<Trip> trips = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_TRIPS, null,
                DatabaseHelper.COLUMN_TRIP_MEMBER_ID + " = ?",
                new String[]{String.valueOf(memberId)}, null, null, DatabaseHelper.COLUMN_TRIP_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                Trip trip = new Trip();
                trip.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_ID)));
                trip.setMemberId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_MEMBER_ID)));
                trip.setDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_DATE)));
                trip.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_AMOUNT)));
                trip.setDestination(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_DESTINATION)));
                trips.add(trip);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return trips;
    }

    public List<Trip> getAllTrips() {
        List<Trip> trips = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_TRIPS, null, null, null, null, null, DatabaseHelper.COLUMN_TRIP_DATE + " DESC");

        if (cursor.moveToFirst()) {
            do {
                Trip trip = new Trip();
                trip.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_ID)));
                trip.setMemberId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_MEMBER_ID)));
                trip.setDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_DATE)));
                trip.setAmount(cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_AMOUNT)));
                trip.setDestination(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TRIP_DESTINATION)));
                trips.add(trip);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return trips;
    }
}

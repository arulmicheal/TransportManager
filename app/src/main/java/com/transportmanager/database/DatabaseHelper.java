package com.transportmanager.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "transport_manager.db";
    private static final int DATABASE_VERSION = 1;

    // Table Members
    public static final String TABLE_MEMBERS = "members";
    public static final String COLUMN_MEMBER_ID = "id";
    public static final String COLUMN_MEMBER_NAME = "name";
    public static final String COLUMN_MEMBER_PHONE = "phone";
    public static final String COLUMN_MEMBER_ADDRESS = "address";
    public static final String COLUMN_MEMBER_JOINING_DATE = "joining_date";

    // Table Trips
    public static final String TABLE_TRIPS = "trips";
    public static final String COLUMN_TRIP_ID = "id";
    public static final String COLUMN_TRIP_MEMBER_ID = "member_id";
    public static final String COLUMN_TRIP_DATE = "date";
    public static final String COLUMN_TRIP_AMOUNT = "amount";
    public static final String COLUMN_TRIP_DESTINATION = "destination";

    private static final String CREATE_TABLE_MEMBERS = "CREATE TABLE " + TABLE_MEMBERS + "("
            + COLUMN_MEMBER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_MEMBER_NAME + " TEXT,"
            + COLUMN_MEMBER_PHONE + " TEXT,"
            + COLUMN_MEMBER_ADDRESS + " TEXT,"
            + COLUMN_MEMBER_JOINING_DATE + " TEXT"
            + ")";

    private static final String CREATE_TABLE_TRIPS = "CREATE TABLE " + TABLE_TRIPS + "("
            + COLUMN_TRIP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_TRIP_MEMBER_ID + " INTEGER,"
            + COLUMN_TRIP_DATE + " TEXT,"
            + COLUMN_TRIP_AMOUNT + " REAL,"
            + COLUMN_TRIP_DESTINATION + " TEXT,"
            + "FOREIGN KEY(" + COLUMN_TRIP_MEMBER_ID + ") REFERENCES " + TABLE_MEMBERS + "(" + COLUMN_MEMBER_ID + ")"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_MEMBERS);
        db.execSQL(CREATE_TABLE_TRIPS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRIPS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEMBERS);
        onCreate(db);
    }
}

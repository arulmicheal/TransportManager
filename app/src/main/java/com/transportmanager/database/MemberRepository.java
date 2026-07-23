package com.transportmanager.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.transportmanager.models.Member;
import java.util.ArrayList;
import java.util.List;

public class MemberRepository {
    private DatabaseHelper dbHelper;

    public MemberRepository(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long addMember(Member member) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_MEMBER_NAME, member.getName());
        values.put(DatabaseHelper.COLUMN_MEMBER_PHONE, member.getPhone());
        values.put(DatabaseHelper.COLUMN_MEMBER_ADDRESS, member.getAddress());
        values.put(DatabaseHelper.COLUMN_MEMBER_JOINING_DATE, member.getJoiningDate());
        return db.insert(DatabaseHelper.TABLE_MEMBERS, null, values);
    }

    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DatabaseHelper.TABLE_MEMBERS, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Member member = new Member();
                member.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MEMBER_ID)));
                member.setName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MEMBER_NAME)));
                member.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MEMBER_PHONE)));
                member.setAddress(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MEMBER_ADDRESS)));
                member.setJoiningDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_MEMBER_JOINING_DATE)));
                members.add(member);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return members;
    }

    public int updateMember(Member member) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_MEMBER_NAME, member.getName());
        values.put(DatabaseHelper.COLUMN_MEMBER_PHONE, member.getPhone());
        values.put(DatabaseHelper.COLUMN_MEMBER_ADDRESS, member.getAddress());
        values.put(DatabaseHelper.COLUMN_MEMBER_JOINING_DATE, member.getJoiningDate());
        return db.update(DatabaseHelper.TABLE_MEMBERS, values, DatabaseHelper.COLUMN_MEMBER_ID + " = ?",
                new String[]{String.valueOf(member.getId())});
    }

    public void deleteMember(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_MEMBERS, DatabaseHelper.COLUMN_MEMBER_ID + " = ?",
                new String[]{String.valueOf(id)});
    }
}

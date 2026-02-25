package com.chandan.lab;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "College.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "BCA6th";
    private static final String COL_ROLL = "roll";
    private static final String COL_NAME = "name";
    private static final String COL_BATCH = "batch";
    private static final String COL_COURSE = "course";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ROLL + " INTEGER PRIMARY KEY, " +
                COL_NAME + " TEXT, " +
                COL_BATCH + " TEXT, " +
                COL_COURSE + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
        onCreate(db);
    }

    // Insert
    public boolean insertStudent(int roll, String name, String batch, String course) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_ROLL, roll);
        cv.put(COL_NAME, name);
        cv.put(COL_BATCH, batch);
        cv.put(COL_COURSE, course);
        long result = db.insert(TABLE_NAME, null, cv);
        return result != -1;
    }

    // Update
    public boolean updateStudent(int roll, String name, String batch, String course) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, name);
        cv.put(COL_BATCH, batch);
        cv.put(COL_COURSE, course);
        int result = db.update(TABLE_NAME, cv, COL_ROLL + "=?", new String[]{String.valueOf(roll)});
        return result > 0;
    }

    // Delete
    public boolean deleteStudent(int roll) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_NAME, COL_ROLL + "=?", new String[]{String.valueOf(roll)});
        return result > 0;
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM "+TABLE_NAME, null);
        if(cursor.moveToFirst()){
            do {
                int roll = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ROLL));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String batch = cursor.getString(cursor.getColumnIndexOrThrow(COL_BATCH));
                String course = cursor.getString(cursor.getColumnIndexOrThrow(COL_COURSE));
                list.add(new Student(roll, name, batch, course));
            } while(cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}

package net.rolandbrt.buildhabits.helpers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import net.rolandbrt.buildhabits.models.Habit;
import net.rolandbrt.buildhabits.utils.Util;

import java.util.ArrayList;
import java.util.List;

public class HabitDatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "habits.db";
    private static final int DATABASE_VERSION = 4;

    public static final String TABLE_HABITS = "habits";

    public HabitDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_HABITS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "`trigger` TEXT, " +
                "`action` TEXT, " +
                "reward TEXT, " +
                "objective TEXT, " +
                "days TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HABITS);
        onCreate(db);
    }

    // CRUD Methods

    public void insertHabit(Habit habit) {
        Log.d("db_insert", habit.toString());
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", habit.getName());
        values.put("trigger", habit.getTrigger());
        values.put("action", habit.getAction());
        values.put("reward", habit.getReward());
        values.put("objective", habit.getObjective());
        values.put("days", Util.serializeBooleanArray(habit.getDays()));
        int id = (int) db.insert(TABLE_HABITS, null, values);
        habit.setId(id);
        db.close();
    }

    public List<Habit> getAllHabits() {
        List<Habit> habits = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_HABITS, null);
        if (cursor.moveToFirst()) {
            do {
                Habit habit = new Habit(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("trigger")),
                        cursor.getString(cursor.getColumnIndexOrThrow("action")),
                        cursor.getString(cursor.getColumnIndexOrThrow("reward")),
                        cursor.getString(cursor.getColumnIndexOrThrow("objective")),
                        Util.deserializeBooleanArray(cursor.getString(cursor.getColumnIndexOrThrow("days")))
                );
                Log.d("db_all", habit.toString());
                habits.add(habit);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return habits;
    }

    public void updateHabit(Habit habit) {
        Log.d("db_update", habit.toString());
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", habit.getName());
        values.put("trigger", habit.getTrigger());
        values.put("action", habit.getAction());
        values.put("reward", habit.getReward());
        values.put("objective", habit.getObjective());
        values.put("days", Util.serializeBooleanArray(habit.getDays()));
        db.update(TABLE_HABITS, values, "id = ?", new String[]{String.valueOf(habit.getId())});
        db.close();
    }

    public void deleteHabit(int habitId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HABITS, "id = ?", new String[]{String.valueOf(habitId)});
        db.close();
    }
}
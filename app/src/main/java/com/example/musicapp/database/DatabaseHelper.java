package com.example.musicapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.musicapp.models.Song;
import com.example.musicapp.models.User;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "MusicApp.db";
    private static final int DATABASE_VERSION = 1;

    // User table
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USER_NAME = "name";
    private static final String COLUMN_USER_EMAIL = "email";
    private static final String COLUMN_USER_PASSWORD = "password";
    private static final String COLUMN_USER_ROLE = "role";

    // Song table
    private static final String TABLE_SONGS = "songs";
    private static final String COLUMN_SONG_ID = "id";
    private static final String COLUMN_SONG_TITLE = "title";
    private static final String COLUMN_SONG_ARTIST = "artist";
    private static final String COLUMN_SONG_DURATION = "duration";
    private static final String COLUMN_SONG_AUDIO_URL = "audio_url";
    private static final String COLUMN_SONG_THUMBNAIL_URL = "thumbnail_url";
    private static final String COLUMN_SONG_CATEGORY = "category";

    // Create tables SQL
    private static final String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
            + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_USER_NAME + " TEXT,"
            + COLUMN_USER_EMAIL + " TEXT UNIQUE,"
            + COLUMN_USER_PASSWORD + " TEXT,"
            + COLUMN_USER_ROLE + " TEXT"
            + ")";

    private static final String CREATE_SONGS_TABLE = "CREATE TABLE " + TABLE_SONGS + "("
            + COLUMN_SONG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_SONG_TITLE + " TEXT,"
            + COLUMN_SONG_ARTIST + " TEXT,"
            + COLUMN_SONG_DURATION + " TEXT,"
            + COLUMN_SONG_AUDIO_URL + " TEXT,"
            + COLUMN_SONG_THUMBNAIL_URL + " TEXT,"
            + COLUMN_SONG_CATEGORY + " TEXT"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_SONGS_TABLE);

        // Insert default admin user
        ContentValues adminValues = new ContentValues();
        adminValues.put(COLUMN_USER_NAME, "Admin");
        adminValues.put(COLUMN_USER_EMAIL, "admin@musicapp.com");
        adminValues.put(COLUMN_USER_PASSWORD, "admin123");
        adminValues.put(COLUMN_USER_ROLE, "admin");
        db.insert(TABLE_USERS, null, adminValues);

        // Insert default user
        ContentValues userValues = new ContentValues();
        userValues.put(COLUMN_USER_NAME, "John Doe");
        userValues.put(COLUMN_USER_EMAIL, "user@musicapp.com");
        userValues.put(COLUMN_USER_PASSWORD, "user123");
        userValues.put(COLUMN_USER_ROLE, "user");
        db.insert(TABLE_USERS, null, userValues);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SONGS);
        onCreate(db);
    }

    // User methods
    public long addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_NAME, user.getName());
        values.put(COLUMN_USER_EMAIL, user.getEmail());
        values.put(COLUMN_USER_PASSWORD, user.getPassword());
        values.put(COLUMN_USER_ROLE, user.getRole());

        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result;
    }

    public boolean checkUser(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID};
        String selection = COLUMN_USER_EMAIL + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();

        return count > 0;
    }

    public User getUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID, COLUMN_USER_NAME, COLUMN_USER_EMAIL, COLUMN_USER_ROLE};
        String selection = COLUMN_USER_EMAIL + " = ? AND " + COLUMN_USER_PASSWORD + " = ?";
        String[] selectionArgs = {email, password};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);

        User user = null;
        if (cursor != null && cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID)));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_NAME)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_EMAIL)));
            user.setRole(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ROLE)));
            cursor.close();
        }
        db.close();
        return user;
    }

    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_USER_ID, COLUMN_USER_NAME, COLUMN_USER_EMAIL, COLUMN_USER_ROLE};
        String selection = COLUMN_USER_ID + " = ?";
        String[] selectionArgs = {String.valueOf(userId)};

        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs,
                null, null, null);

        User user = null;
        if (cursor != null && cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_USER_ID)));
            user.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_NAME)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_EMAIL)));
            user.setRole(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ROLE)));
            cursor.close();
        }
        db.close();
        return user;
    }

    // Song methods
    public long addSong(Song song) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SONG_TITLE, song.getTitle());
        values.put(COLUMN_SONG_ARTIST, song.getArtist());
        values.put(COLUMN_SONG_DURATION, song.getDuration());
        values.put(COLUMN_SONG_AUDIO_URL, song.getAudioUrl());
        values.put(COLUMN_SONG_THUMBNAIL_URL, song.getThumbnailUrl());
        values.put(COLUMN_SONG_CATEGORY, song.getCategory());

        long result = db.insert(TABLE_SONGS, null, values);
        db.close();
        return result;
    }

    public List<Song> getAllSongs() {
        List<Song> songList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {
                COLUMN_SONG_ID,
                COLUMN_SONG_TITLE,
                COLUMN_SONG_ARTIST,
                COLUMN_SONG_DURATION,
                COLUMN_SONG_AUDIO_URL,
                COLUMN_SONG_THUMBNAIL_URL,
                COLUMN_SONG_CATEGORY
        };

        Cursor cursor = db.query(TABLE_SONGS, columns, null, null,
                null, null, COLUMN_SONG_TITLE + " ASC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Song song = new Song();
                song.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SONG_ID)));
                song.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_TITLE)));
                song.setArtist(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_ARTIST)));
                song.setDuration(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_DURATION)));
                song.setAudioUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_AUDIO_URL)));
                song.setThumbnailUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_THUMBNAIL_URL)));
                song.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_CATEGORY)));
                songList.add(song);
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return songList;
    }

    public int updateSong(Song song) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SONG_TITLE, song.getTitle());
        values.put(COLUMN_SONG_ARTIST, song.getArtist());
        values.put(COLUMN_SONG_DURATION, song.getDuration());
        values.put(COLUMN_SONG_AUDIO_URL, song.getAudioUrl());
        values.put(COLUMN_SONG_THUMBNAIL_URL, song.getThumbnailUrl());
        values.put(COLUMN_SONG_CATEGORY, song.getCategory());

        return db.update(TABLE_SONGS, values, COLUMN_SONG_ID + " = ?",
                new String[]{String.valueOf(song.getId())});
    }

    public void deleteSong(int songId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SONGS, COLUMN_SONG_ID + " = ?",
                new String[]{String.valueOf(songId)});
        db.close();
    }
}
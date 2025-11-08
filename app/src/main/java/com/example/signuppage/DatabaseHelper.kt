package com.example.signuppage

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    // This object holds all the constant names for the database, table, and columns.
    // It prevents spelling mistakes when you reference these names elsewhere.
    companion object {
        private const val DATABASE_VERSION = 1
        private const val DATABASE_NAME = "UserManager.db"
        private const val TABLE_USERS = "users"
        private const val KEY_ID = "id"
        private const val KEY_USER_NAME = "username"
        private const val KEY_EMAIL = "email"
        private const val KEY_PASSWORD = "password"
    }

    // This function is called only once, the very first time the database is created.
    override fun onCreate(db: SQLiteDatabase?) {
        // This is the SQL command to create the 'users' table.
        // TEXT UNIQUE means no two rows can have the same username or email.
        val createUsersTable = ("CREATE TABLE " + TABLE_USERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USER_NAME + " TEXT UNIQUE,"
                + KEY_EMAIL + " TEXT UNIQUE,"
                + KEY_PASSWORD + " TEXT" + ")")
        db?.execSQL(createUsersTable)
    }

    // This function is called when you change the DATABASE_VERSION.
    // It's used for updating the database schema in future app versions.
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    /**
     * This is the definition for the 'addUser' function.
     * It takes username, email, and password as input.
     * It returns 'true' if the user was added successfully, and 'false' if there was an error.
     */
    fun addUser(username: String, email: String, password: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(KEY_USER_NAME, username)
        values.put(KEY_EMAIL, email)
        values.put(KEY_PASSWORD, password)

        // The insert() method returns the new row ID, or -1L if an error occurred.
        val success = db.insert(TABLE_USERS, null, values)
        db.close()
        return (success != -1L)
    }

    /**
     * This is the definition for the 'checkUser' function.
     * It takes email and password as input.
     * It returns 'true' if a user with that exact email and password combination exists, and 'false' otherwise.
     */
    fun checkUser(email: String, password: String): Boolean {
        val db = this.readableDatabase
        val columns = arrayOf(KEY_ID)
        val selection = "$KEY_EMAIL = ? AND $KEY_PASSWORD = ?"
        val selectionArgs = arrayOf(email, password)

        val cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null)
        val count = cursor.count
        cursor.close()
        db.close()

        return count > 0
    }
}

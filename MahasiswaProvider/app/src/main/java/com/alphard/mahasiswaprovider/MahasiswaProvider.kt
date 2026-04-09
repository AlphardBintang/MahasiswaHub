package com.alphard.mahasiswaprovider

import android.content.*
import android.database.Cursor
import android.net.Uri

class MahasiswaProvider : ContentProvider() {
    companion object {
        const val AUTHORITY = "com.alphard.mahasiswaprovider"
        val CONTENT_URI: Uri = Uri.parse("content://$AUTHORITY/mahasiswa")

        private const val MAHASISWA_DIR = 1
        private const val MAHASISWA_ITEM = 2
        private val uriMatcher = UriMatcher(UriMatcher.NO_MATCH).apply {
            addURI(AUTHORITY, "mahasiswa", MAHASISWA_DIR)
            addURI(AUTHORITY, "mahasiswa/#", MAHASISWA_ITEM)
        }
    }

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(): Boolean {
        dbHelper = DatabaseHelper(context!!)
        return true
    }

    override fun query(uri: Uri, projection: Array<String>?, selection: String?,
                       selectionArgs: Array<String>?, sortOrder: String?): Cursor? {
        val db = dbHelper.readableDatabase
        val cursor = when (uriMatcher.match(uri)) {
            MAHASISWA_DIR -> db.query("mahasiswa", projection, selection, selectionArgs, null, null, sortOrder)
                MAHASISWA_ITEM -> {
                val id = uri.lastPathSegment
                db.query("mahasiswa", projection, "id = ?", arrayOf(id), null, null, null)
            }
            else -> throw IllegalArgumentException("Unknown URI: $uri")
        }
        cursor?.setNotificationUri(context?.contentResolver, uri)
        return cursor
    }

    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        val db = dbHelper.writableDatabase
        val id = db.insert("mahasiswa", null, values)
        context?.contentResolver?.notifyChange(uri, null)
        return Uri.withAppendedPath(CONTENT_URI, id.toString())
    }

    override fun delete(uri: Uri, s: String?, sa: Array<String>?): Int {
        val db = dbHelper.writableDatabase
        val count = db.delete("mahasiswa", s, sa)
        context?.contentResolver?.notifyChange(uri, null)
        return count
    }

    override fun update(uri: Uri, v: ContentValues?, s: String?, sa: Array<String>?): Int {
        val db = dbHelper.writableDatabase
        val count = db.update("mahasiswa", v, s, sa)
        context?.contentResolver?.notifyChange(uri, null)
        return count
    }

    override fun getType(uri: Uri) = when (uriMatcher.match(uri)) {
        MAHASISWA_DIR -> "vnd.android.cursor.dir/vnd.$AUTHORITY.mahasiswa"
        MAHASISWA_ITEM -> "vnd.android.cursor.item/vnd.$AUTHORITY.mahasiswa"
        else -> null
    }
}
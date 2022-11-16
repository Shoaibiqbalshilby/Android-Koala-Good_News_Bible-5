package com.pkemo.NIVBible.Notes.db;



import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.pkemo.NIVBible.Notes.dao.DaoAccess;
import com.pkemo.NIVBible.Notes.model.Note;


@Database(entities = {Note.class}, version = 1, exportSchema = false)
public abstract class NoteDatabase extends RoomDatabase {

    public abstract DaoAccess daoAccess();
}

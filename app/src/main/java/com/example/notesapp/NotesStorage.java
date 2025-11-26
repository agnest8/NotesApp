package com.example.notesapp;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.Iterator;

public class NotesStorage {

    private static final String PREF_NAME = "notes_storage";
    private static final String KEY_NOTES = "notes";

    public static void saveNote(Context context, String name, String content) {
        try {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String json = prefs.getString(KEY_NOTES, "{}");

            JSONObject obj = new JSONObject(json);
            obj.put(name, content);

            prefs.edit().putString(KEY_NOTES, obj.toString()).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteNote(Context context, String name) {
        try {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String json = prefs.getString(KEY_NOTES, "{}");

            JSONObject obj = new JSONObject(json);
            obj.remove(name);

            prefs.edit().putString(KEY_NOTES, obj.toString()).apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<String> getNoteNames(Context context) {
        ArrayList<String> list = new ArrayList<>();
        try {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String json = prefs.getString(KEY_NOTES, "{}");

            JSONObject obj = new JSONObject(json);
            Iterator<String> keys = obj.keys();

            while (keys.hasNext()) {
                list.add(keys.next());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static ArrayList<String> getAllNotes(Context context) {
        ArrayList<String> list = new ArrayList<>();
        try {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            String json = prefs.getString(KEY_NOTES, "{}");

            JSONObject obj = new JSONObject(json);
            Iterator<String> keys = obj.keys();

            while (keys.hasNext()) {
                String name = keys.next();
                String content = obj.getString(name);
                list.add(name + ":\n" + content);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return list;
    }
}


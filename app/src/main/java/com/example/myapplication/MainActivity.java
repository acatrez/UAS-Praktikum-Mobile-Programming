package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btnTambah;
    ListView listNote;

    DatabaseHelper db;

    ArrayList<Integer> noteIds;
    ArrayList<String> notes;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnTambah = findViewById(R.id.btnTambah);
        listNote = findViewById(R.id.listNote);

        db = new DatabaseHelper(this);

        btnTambah.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddNoteActivity.class));
        });

        loadNotes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {

        notes = new ArrayList<>();
        noteIds = new ArrayList<>();

        Cursor cursor = db.getAllNotes();

        while (cursor.moveToNext()) {

            noteIds.add(
                    cursor.getInt(cursor.getColumnIndexOrThrow("id"))
            );

            notes.add(
                    cursor.getString(cursor.getColumnIndexOrThrow("title"))
            );
        }

        cursor.close();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                notes
        );

        listNote.setAdapter(adapter);

        listNote.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent = new Intent(MainActivity.this, DetailNoteActivity.class);

            intent.putExtra("id", noteIds.get(position));

            startActivity(intent);

        });
    }

}
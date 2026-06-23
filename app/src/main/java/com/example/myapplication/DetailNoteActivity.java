package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class DetailNoteActivity extends AppCompatActivity {

    EditText tvTitle, tvDescription;
    Button btnEdit, btnDelete;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_note);

        tvTitle = findViewById(R.id.tvTitle);
        tvDescription = findViewById(R.id.tvDescription);

        btnEdit = findViewById(R.id.btnEdit);

        btnDelete = findViewById(R.id.btnDelete);

        db = new DatabaseHelper(this);

        String title = getIntent().getStringExtra("title");

        Cursor cursor = db.getNoteByTitle(title);

        if (cursor.moveToFirst()) {

            tvTitle.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("title")
                    )
            );

            tvDescription.setText(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow("description")
                    )
            );

        }

        cursor.close();
        btnEdit.setOnClickListener(v -> {

            String newTitle = tvTitle.getText().toString().trim();
            String newDescription = tvDescription.getText().toString().trim();

            boolean berhasil = db.updateNote(
                    title,
                    newTitle,
                    newDescription
            );

            if (berhasil) {
                finish();
            }

        });

        btnDelete.setOnClickListener(v -> {

            boolean berhasil = db.deleteNote(title);

            if (berhasil) {
                finish();
            }

        });
    }
}
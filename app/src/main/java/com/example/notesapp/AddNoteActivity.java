package com.example.notesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddNoteActivity extends AppCompatActivity {

    private EditText txtTitle, txtContent;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        txtTitle = findViewById(R.id.txtTitle);
        txtContent = findViewById(R.id.txtContent);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {
        String title = txtTitle.getText().toString().trim();
        String content = txtContent.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Title is required!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (content.isEmpty()) {
            Toast.makeText(this, "Content cannot be empty!", Toast.LENGTH_SHORT).show();
            return;
        }

        NotesStorage.saveNote(this, title, content);
        Toast.makeText(this, "Note saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}

package com.example.todolist20;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class taskEditor extends AppCompatActivity {
    TextView taskTV;
    EditText fromET;
    EditText toET;
    static String Data1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_taskeditor);
        taskTV = findViewById(R.id.taskEdit);
        fromET = findViewById(R.id.fromet);
        toET = findViewById(R.id.toet);
        Data1 = "taskData";


    }

    public void saveData(View view) {
        Intent sendIntent = new Intent(this, taskEditor.class);
        sendIntent.putExtra(Data1,taskTV.getText().toString());
        sendIntent.putExtra("fromData",fromET.getText().toString());
        sendIntent.putExtra("toData",toET.getText().toString());

        startActivity(sendIntent);
    }
}
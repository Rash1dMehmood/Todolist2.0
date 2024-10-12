package com.example.todolist20;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;

import java.util.Calendar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class taskEditor extends AppCompatActivity {
    TextView taskTV, fromET, toET;
    TimePickerDialog tpd;
    Calendar calendar;
    int cH, cM;
    String amPm;
    public static final String Data1 = "taskData";
    public static final String Data2 = "fromData";
    public static final String Data3 = "toData";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_taskeditor);
        Intent receive = getIntent();

        taskTV = findViewById(R.id.taskEdit);
        fromET = findViewById(R.id.fromet);
        toET = findViewById(R.id.toet);

        if (receive.getStringExtra(MainActivity.sData1) != "null")
            taskTV.setText(receive.getStringExtra(MainActivity.sData1));
        if (receive.getStringExtra(MainActivity.sData2) != "null")
            fromET.setText(receive.getStringExtra(MainActivity.sData2));
        if (receive.getStringExtra(MainActivity.sData3) != "null")
            toET.setText(receive.getStringExtra(MainActivity.sData3));


        fromET.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendar = Calendar.getInstance();
                cH = calendar.get(Calendar.HOUR_OF_DAY);
                cM = calendar.get(Calendar.MINUTE);
                tpd = new TimePickerDialog(taskEditor.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if (hourOfDay < 12)
                            amPm = "AM";
                        else {
                            hourOfDay -= 12;
                            amPm = "PM";
                        }
                        fromET.setText(String.format("%02d:%02d ", hourOfDay, minute) + amPm);

                    }
                }, cH, cM, false);
                tpd.show();
            }
        });
        toET.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendar = Calendar.getInstance();
                cH = calendar.get(Calendar.HOUR_OF_DAY);
                cM = calendar.get(Calendar.MINUTE);
                tpd = new TimePickerDialog(taskEditor.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if (hourOfDay < 12)
                            amPm = "AM";
                        else {
                            hourOfDay -= 12;
                            amPm = "PM";
                        }
                        toET.setText(String.format("%02d:%02d ", hourOfDay, minute) + amPm);

                    }
                }, cH, cM, false);
                tpd.show();
            }
        });


    }

    public void saveData(View view) {
        if(taskTV.getText().toString() != null && fromET.getText().toString().matches("(.*):(.*) (AM|PM)") && toET.getText().toString().matches("(.*):(.*) (AM|PM)") )
        {
            Intent returnIntent = new Intent(this, taskEditor.class);
            returnIntent.putExtra(Data1, taskTV.getText().toString());
            returnIntent.putExtra(Data2, fromET.getText().toString());
            returnIntent.putExtra(Data3, toET.getText().toString());
            setResult(RESULT_OK, returnIntent);
            finish();
        }
    }
}
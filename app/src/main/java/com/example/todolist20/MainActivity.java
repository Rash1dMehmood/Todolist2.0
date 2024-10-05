package com.example.todolist20;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Toast;


import androidx.activity.EdgeToEdge;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    Button addButton;
    LinearLayout Llayout;
    public static final String sData1 = "taskData";
    public static final String sData2= "fromData";
    public static final String sData3 = "toData";
    public int bgNo = 0 ;

    ActivityResultLauncher<Intent> startForResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult o) {
            if (o != null && o.getResultCode() == RESULT_OK) {
                if (o.getData() != null && o.getData().getStringExtra(taskEditor.Data1) != null) {
                    addCard(o.getData().getStringExtra(taskEditor.Data1),
                            o.getData().getStringExtra(taskEditor.Data2),
                            o.getData().getStringExtra(taskEditor.Data3));

                }
            }
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        addButton = findViewById(R.id.addB);
        Llayout = findViewById(R.id.container);
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent sendIntent = new Intent(MainActivity.this, taskEditor.class);
                startForResult.launch(sendIntent);
            }
        });
    }

    private void addCard(String text,String from, String to) {
        if (text == null || text.isEmpty()) {
            Toast.makeText(this, "no text of the created task", Toast.LENGTH_LONG).show();
            return;
        }
        if(bgNo == 0 || bgNo == 3)
            bgNo = 1;
        else
            bgNo++;

        View view = getLayoutInflater().inflate(R.layout.card, null);

        ConstraintLayout cardbg = view.findViewById(R.id.cLayout);
        if(bgNo == 1)
            cardbg.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cardbgpic1));
        else if(bgNo == 2)
            cardbg.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cardbgpic2));
        else if(bgNo == 3)
            cardbg.setBackground(ContextCompat.getDrawable(getApplicationContext(),R.drawable.cardbgpic3));

        TextView nameView = view.findViewById(R.id.name);
        TextView fromTime = view.findViewById(R.id.fromtextClock);
        TextView toTIme = view.findViewById(R.id.totextClock);
        Button delete = view.findViewById(R.id.Ebutton);
        nameView.setText(text);
        fromTime.setText(from);
        toTIme.setText(to);

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent = new Intent(MainActivity.this, taskEditor.class);
                sendIntent.putExtra(sData1,nameView.getText().toString());
                sendIntent.putExtra(sData2,fromTime.getText().toString());
                sendIntent.putExtra(sData3,toTIme.getText().toString());
                Llayout.removeView(view);
                startForResult.launch(sendIntent);
            }
        });
        Llayout.addView(view);
    }

}
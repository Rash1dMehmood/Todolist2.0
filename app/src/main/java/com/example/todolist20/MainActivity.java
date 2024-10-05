package com.example.todolist20;

import android.content.Intent;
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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    Button addButton;
    AlertDialog dialogB;
    LinearLayout Llayout;

    ActivityResultLauncher<Intent> startForResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult o) {
            if(o != null && o.getResultCode() == RESULT_OK){
                if(o.getData() != null && o.getData().getShortExtra(taskEditor.Data1)){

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
        Intent sendIntent = new Intent( this,taskEditor.class);
        //buildDialog();
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivityForResult(sendIntent, 1);
            }
        });
    }

    private void buildDialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog,null);


        EditText name = view.findViewById(R.id.nameEdit);
        final String[] text = new String[1];
        Toast toast = Toast.makeText(this,"no text inserted in the dialog task",Toast.LENGTH_LONG);
        builder.setView(view);
        builder.setTitle("Enter your task")
                .setPositiveButton("Save", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (name != null) {
                            text[0] = String.valueOf(name.getText()); // or simply text = String.valueOf(name.getText());
                        } else {
                            toast.show();
                        }
                        addCard(text[0]);
                    }
                })
                .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
        dialogB = builder.create();

    }

    private void addCard(String text){
        if (text == null || text.isEmpty()) {
            Toast.makeText(this,"no text of the created task",Toast.LENGTH_LONG).show();
            return;
        }

     View view = getLayoutInflater().inflate(R.layout.card,null);

        TextView nameView = view.findViewById(R.id.name);
        Button delete = view.findViewById(R.id.Ebutton);
        nameView.setText(text);
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               Llayout.removeView(view);
            }
        });
        Llayout.addView(view);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
    }
}
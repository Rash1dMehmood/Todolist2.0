package com.example.todolist20;

import android.content.Context;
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
import androidx.core.widget.ListViewAutoScrollHelper;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;


public class MainActivity extends AppCompatActivity {
    Button addButton;
    LinearLayout Llayout;
    public static final String sData1 = "taskData";
    public static final String sData2 = "fromData";
    public static final String sData3 = "toData";
    public int bgNo = 0;
    static ArrayList<String> taskList;
    static ArrayList<String> fromList;
    static ArrayList<String> toList;

    ActivityResultLauncher<Intent> startForResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult o) {
            if (o != null && o.getResultCode() == RESULT_OK) {
                if (o.getData() != null && o.getData().getStringExtra(taskEditor.Data1) != null) {
                    addCard(o.getData().getStringExtra(taskEditor.Data1),
                            o.getData().getStringExtra(taskEditor.Data2),
                            o.getData().getStringExtra(taskEditor.Data3));
                    taskList.add(o.getData().getStringExtra(taskEditor.Data1));
                    fromList.add(o.getData().getStringExtra(taskEditor.Data2));
                    toList.add(o.getData().getStringExtra(taskEditor.Data3));

                }
            }
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        taskList = new ArrayList<>();
        fromList = new ArrayList<>();
        toList = new ArrayList<>();
        addButton = findViewById(R.id.addB);
        Llayout = findViewById(R.id.container);
        loadContent();
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent sendIntent = new Intent(MainActivity.this, taskEditor.class);
                startForResult.launch(sendIntent);
            }
        });
    }

    private void addCard(String text, String from, String to) {
        if (text == null || text.isEmpty()) {
            Toast.makeText(this, "no text of the created task", Toast.LENGTH_LONG).show();
            return;
        }


        if (bgNo == 0 || bgNo == 3)
            bgNo = 1;
        else
            bgNo++;

        View view = getLayoutInflater().inflate(R.layout.card, null);

        ConstraintLayout cardbg = view.findViewById(R.id.cLayout);
        if (bgNo == 1)
            cardbg.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.cardbgpic1));
        else if (bgNo == 2)
            cardbg.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.cardbgpic2));
        else if (bgNo == 3)
            cardbg.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.cardbgpic3));

        TextView nameView = view.findViewById(R.id.name);
        TextView fromTime = view.findViewById(R.id.fromtextClock);
        TextView toTIme = view.findViewById(R.id.totextClock);
        Button edit = view.findViewById(R.id.Ebutton);
        Button delete = view.findViewById(R.id.Dbutton);
        nameView.setText(text);
        fromTime.setText(from);
        toTIme.setText(to);

        edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent = new Intent(MainActivity.this, taskEditor.class);
                sendIntent.putExtra(sData1, nameView.getText().toString());
                sendIntent.putExtra(sData2, fromTime.getText().toString());
                sendIntent.putExtra(sData3, toTIme.getText().toString());
                deleteData(nameView.getText().toString());
                Llayout.removeView(view);
                startForResult.launch(sendIntent);
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteData(nameView.getText().toString());
                Llayout.removeView(view);
            }
        });
        Llayout.addView(view);
    }

    public void deleteData(String s)
    {
        for(int a=0;a<taskList.size();a++)
        {
            if(taskList.get(a)== s)
            {
                taskList.remove(a);
                fromList.remove(a);
                toList.remove(a);
            }
        }
    }
    public void loadContent() {
        File path = getApplicationContext().getFilesDir();

        File readTaskl = new File(path, "tasklist.txt");
        File readFroml = new File(path, "fromlist.txt");
        File readtoL = new File(path, "tolist.txt");
        byte[] contentTask = new byte[(int) readTaskl.length()];
        byte[] contentFrom = new byte[(int) readFroml.length()];
        byte[] contentTo = new byte[(int) readtoL.length()];

        FileInputStream stream = null;
        try {
            stream = new FileInputStream(readTaskl);
            stream.read(contentTask);
            String t = new String(contentTask);
            t = t.substring(1, t.length() - 1);
            //Toast.makeText(this,t, Toast.LENGTH_LONG).show();
            taskList = new ArrayList<>(Arrays.asList(t.split(", ")));

            stream = new FileInputStream(readFroml);
            stream.read(contentFrom);
            t = new String(contentFrom);
            t = t.substring(1, t.length() - 1);
            //Toast.makeText(this,t, Toast.LENGTH_LONG).show();
            fromList = new ArrayList<>(Arrays.asList(t.split(", ")));

            stream = new FileInputStream(readtoL);
            stream.read(contentTo);
            t = new String(contentTo);
            t = t.substring(1, t.length() - 1);
            //Toast.makeText(this,t, Toast.LENGTH_LONG).show();
            toList = new ArrayList<>(Arrays.asList(t.split(", ")));

            int size = taskList.size();
            for (int a = 0; a < size; a++) {
                addCard(taskList.get(a), fromList.get(a), toList.get(a));
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onDestroy() {

        File path = getApplicationContext().getFilesDir();
        try {
            FileOutputStream writer;
            writer = new FileOutputStream(new File(path, "tasklist.txt"));
            writer.write(taskList.toString().getBytes());
            writer.close();
            writer = new FileOutputStream(new File(path, "fromlist.txt"));
            writer.write(fromList.toString().getBytes());
            writer.close();
            writer = new FileOutputStream(new File(path, "tolist.txt"));
            writer.write(toList.toString().getBytes());
            writer.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        super.onDestroy();
    }

}
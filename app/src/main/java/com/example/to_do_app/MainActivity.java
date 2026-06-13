package com.example.to_do_app; // Aapka package name yahi hai

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    EditText editTextTask;
    Button buttonAdd;
    ListView listViewTasks;
    ArrayList<String> tasks;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        editTextTask = findViewById(R.id.editTextTask);
        buttonAdd = findViewById(R.id.buttonAdd);
        listViewTasks = findViewById(R.id.listViewTasks);

        // Pehle se save kiye gaye tasks ko screen par dikhane ke liye
        loadTasks();

        // "Add Task" Button click hone par task save karne ka logic (CREATE)
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taskText = editTextTask.getText().toString().trim();
                if (!taskText.isEmpty()) {
                    boolean inserted = dbHelper.insertTask(taskText);
                    if (inserted) {
                        Toast.makeText(MainActivity.this, "Task Added Successfully!", Toast.LENGTH_SHORT).show();
                        editTextTask.setText(""); // Input box khaali karein
                        loadTasks(); // List refresh karein
                    } else {
                        Toast.makeText(MainActivity.this, "Something went wrong", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Please enter a task!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Kisi task par Long Press (thodi der daba kar rakhna) karne par delete karne ka logic (DELETE)
        listViewTasks.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedTask = tasks.get(position);
                dbHelper.deleteTask(selectedTask);
                Toast.makeText(MainActivity.this, "Task Deleted", Toast.LENGTH_SHORT).show();
                loadTasks(); // List refresh karein
                return true;
            }
        });
    }

    // Database se data laakar ListView mein set karne ka function (READ)
    private void loadTasks() {
        tasks = dbHelper.getAllTasks();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tasks);
        listViewTasks.setAdapter(adapter);
    }
}
package com.example.taskflowapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Paint;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etTask;
    private Button btnAdd;
    private LinearLayout taskContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etTask = findViewById(R.id.etTask);
        btnAdd = findViewById(R.id.btnAdd);
        taskContainer = findViewById(R.id.taskContainer);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taskText = etTask.getText().toString();
                if (taskText.isEmpty()) {
                    Toast.makeText(MainActivity.this, R.string.toast_empty_task, Toast.LENGTH_SHORT).show();
                } else {
                    TextView taskView = new TextView(MainActivity.this, null, 0, R.style.TaskItem);
                    taskView.setText(taskText);
                    taskView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            boolean isCompleted = (taskView.getPaintFlags() & Paint.STRIKE_THRU_TEXT_FLAG) != 0;
                            if (isCompleted) {
                                new AlertDialog.Builder(MainActivity.this)
                                    .setMessage(R.string.dialog_reactivate_message)
                                    .setPositiveButton(R.string.dialog_yes, new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {
                                            taskView.setPaintFlags(taskView.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
                                        }
                                    })
                                    .setNegativeButton(R.string.dialog_no, null)
                                    .show();
                            } else {
                                taskView.setPaintFlags(taskView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                            }
                        }
                    });
                    taskContainer.addView(taskView);
                    etTask.setText("");
                    Toast.makeText(MainActivity.this, R.string.toast_task_added, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
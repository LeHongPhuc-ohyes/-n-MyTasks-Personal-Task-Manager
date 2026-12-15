package com.example.mytasks;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity implements TaskAdapter.TaskActionListener {
    private DatabaseHelper databaseHelper;
    private final List<Task> visibleTasks = new ArrayList<>();
    private TaskAdapter adapter;
    private TextView textSummary;
    private TextView textEmpty;
    private String currentFilter = "ALL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);
        textSummary = findViewById(R.id.textSummary);
        textEmpty = findViewById(R.id.textEmpty);
        ListView listTasks = findViewById(R.id.listTasks);
        Button buttonAdd = findViewById(R.id.buttonAddTask);
        Button buttonAll = findViewById(R.id.buttonAll);
        Button buttonPending = findViewById(R.id.buttonPending);
        Button buttonCompleted = findViewById(R.id.buttonCompleted);

        adapter = new TaskAdapter(this, visibleTasks, this);
        listTasks.setAdapter(adapter);

        buttonAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddTaskActivity.class)));

        buttonAll.setOnClickListener(v -> {
            currentFilter = "ALL";
            refreshTasks();
        });
        buttonPending.setOnClickListener(v -> {
            currentFilter = "PENDING";
            refreshTasks();
        });
        buttonCompleted.setOnClickListener(v -> {
            currentFilter = "COMPLETED";
            refreshTasks();
        });

        listTasks.setOnItemLongClickListener((parent, view, position, id) -> {
            Task task = visibleTasks.get(position);
            new android.app.AlertDialog.Builder(this)
                    .setTitle("Xóa công việc")
                    .setMessage("Bạn có chắc muốn xóa "" + task.getTitle() + "" không?")
                    .setNegativeButton("Hủy", null)
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        databaseHelper.deleteTask(task.getId());
                        refreshTasks();
                        Toast.makeText(this, "Đã xóa công việc", Toast.LENGTH_SHORT).show();
                    })
                    .show();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshTasks();
    }

    private void refreshTasks() {
        List<Task> allTasks = databaseHelper.getAllTasks();
        int completedCount = 0;
        int pendingCount = 0;

        visibleTasks.clear();
        for (Task task : allTasks) {
            if (task.isCompleted()) completedCount++;
            else pendingCount++;

            if ("ALL".equals(currentFilter)
                    || ("PENDING".equals(currentFilter) && !task.isCompleted())
                    || ("COMPLETED".equals(currentFilter) && task.isCompleted())) {
                visibleTasks.add(task);
            }
        }

        textSummary.setText("Tổng: " + allTasks.size() + "  •  Chưa xong: " +
                pendingCount + "  •  Hoàn thành: " + completedCount);
        textEmpty.setVisibility(visibleTasks.isEmpty() ? View.VISIBLE : View.GONE);
        adapter.notifyDataSetChanged();
    }

    @Override
    public void onCompletedChanged(Task task, boolean completed) {
        databaseHelper.setCompleted(task.getId(), completed);
        refreshTasks();
    }

    @Override
    public void onTaskClicked(Task task) {
        Intent intent = new Intent(this, AddTaskActivity.class);
        intent.putExtra(AddTaskActivity.EXTRA_TASK_ID, task.getId());
        intent.putExtra(AddTaskActivity.EXTRA_TITLE, task.getTitle());
        intent.putExtra(AddTaskActivity.EXTRA_DESCRIPTION, task.getDescription());
        intent.putExtra(AddTaskActivity.EXTRA_DUE_DATE, task.getDueDate());
        startActivity(intent);
    }
}

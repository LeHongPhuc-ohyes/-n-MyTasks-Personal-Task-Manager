package com.example.mytasks;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Locale;

public class AddTaskActivity extends Activity {
    public static final String EXTRA_TASK_ID = "task_id";
    public static final String EXTRA_TITLE = "task_title";
    public static final String EXTRA_DESCRIPTION = "task_description";
    public static final String EXTRA_DUE_DATE = "task_due_date";

    private DatabaseHelper databaseHelper;
    private EditText editTitle;
    private EditText editDescription;
    private TextView textDueDate;
    private int taskId = -1;
    private String dueDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        databaseHelper = new DatabaseHelper(this);
        editTitle = findViewById(R.id.editTaskTitle);
        editDescription = findViewById(R.id.editTaskDescription);
        textDueDate = findViewById(R.id.textDueDate);
        Button buttonChooseDate = findViewById(R.id.buttonChooseDate);
        Button buttonSave = findViewById(R.id.buttonSaveTask);
        Button buttonCancel = findViewById(R.id.buttonCancelTask);
        TextView textScreenTitle = findViewById(R.id.textScreenTitle);

        if (getIntent().hasExtra(EXTRA_TASK_ID)) {
            taskId = getIntent().getIntExtra(EXTRA_TASK_ID, -1);
            editTitle.setText(getIntent().getStringExtra(EXTRA_TITLE));
            editDescription.setText(getIntent().getStringExtra(EXTRA_DESCRIPTION));
            dueDate = getIntent().getStringExtra(EXTRA_DUE_DATE);
            if (dueDate == null) dueDate = "";
            textScreenTitle.setText("Chỉnh sửa công việc");
            buttonSave.setText("Lưu thay đổi");
        }

        updateDateLabel();
        buttonChooseDate.setOnClickListener(v -> showDatePicker());
        buttonSave.setOnClickListener(v -> saveTask());
        buttonCancel.setOnClickListener(v -> finish());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    dueDate = String.format(Locale.getDefault(), "%02d/%02d/%04d",
                            dayOfMonth, month + 1, year);
                    updateDateLabel();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void updateDateLabel() {
        textDueDate.setText(dueDate.isEmpty() ? "Chưa chọn ngày" : dueDate);
    }

    private void saveTask() {
        String title = editTitle.getText().toString().trim();
        String description = editDescription.getText().toString().trim();

        if (title.isEmpty()) {
            editTitle.setError("Vui lòng nhập tên công việc");
            editTitle.requestFocus();
            return;
        }

        long result;
        if (taskId == -1) {
            result = databaseHelper.insertTask(title, description, dueDate);
        } else {
            result = databaseHelper.updateTask(taskId, title, description, dueDate);
        }

        if (result != -1) {
            Toast.makeText(this, taskId == -1 ? "Đã thêm công việc" : "Đã cập nhật công việc",
                    Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Không thể lưu công việc. Vui lòng thử lại.",
                    Toast.LENGTH_LONG).show();
        }
    }
}

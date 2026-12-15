package com.example.mytasks;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import java.util.List;

public class TaskAdapter extends BaseAdapter {
    public interface TaskActionListener {
        void onCompletedChanged(Task task, boolean completed);
        void onTaskClicked(Task task);
    }

    private final Context context;
    private final List<Task> tasks;
    private final TaskActionListener listener;

    public TaskAdapter(Context context, List<Task> tasks, TaskActionListener listener) {
        this.context = context;
        this.tasks = tasks;
        this.listener = listener;
    }

    @Override public int getCount() { return tasks.size(); }
    @Override public Object getItem(int position) { return tasks.get(position); }
    @Override public long getItemId(int position) { return tasks.get(position).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        }

        Task task = tasks.get(position);
        TextView title = row.findViewById(R.id.textTaskTitle);
        TextView details = row.findViewById(R.id.textTaskDetails);
        CheckBox completed = row.findViewById(R.id.checkTaskCompleted);

        title.setText(task.getTitle());
        String description = task.getDescription() == null ? "" : task.getDescription().trim();
        String date = task.getDueDate() == null ? "" : task.getDueDate().trim();
        String detailText = description;
        if (!date.isEmpty()) {
            detailText = detailText.isEmpty() ? "Hạn: " + date : detailText + "  •  Hạn: " + date;
        }
        details.setText(detailText.isEmpty() ? "Chạm để chỉnh sửa công việc" : detailText);

        completed.setOnCheckedChangeListener(null);
        completed.setChecked(task.isCompleted());
        if (task.isCompleted()) {
            title.setPaintFlags(title.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            title.setAlpha(0.55f);
        } else {
            title.setPaintFlags(title.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            title.setAlpha(1f);
        }
        completed.setOnCheckedChangeListener((buttonView, isChecked) ->
                listener.onCompletedChanged(task, isChecked));

        row.setOnClickListener(v -> listener.onTaskClicked(task));
        return row;
    }
}

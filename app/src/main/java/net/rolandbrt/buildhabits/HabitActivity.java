package net.rolandbrt.buildhabits;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import net.rolandbrt.buildhabits.adapters.HabitRowAdapter;
import net.rolandbrt.buildhabits.models.Habit;

public class HabitActivity extends AppCompatActivity {
    private Habit habit;

    private TextView completion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit);

        habit = (Habit) getIntent().getSerializableExtra("habit");

        TextView name = findViewById(R.id.nameText);

        completion = findViewById(R.id.completionText);

        RecyclerView tableGrid = findViewById(R.id.tableGrid);

        if (habit != null) {
            tableGrid.setLayoutManager(new LinearLayoutManager(this));
            tableGrid.setAdapter(new HabitRowAdapter(habit, (position, value) -> {
                completion.setText(habit.getCompletion());
            }));

            name.setText(habit.getName());
            completion.setText(habit.getCompletion());
        }
        findViewById(R.id.button_save).setOnClickListener(v -> {
            Intent result = new Intent();
            result.putExtra("habit", habit);
            setResult(RESULT_OK, result);
            finish();
        });
        findViewById(R.id.button_back).setOnClickListener(v -> finish());
        findViewById(R.id.button_delete).setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("deletedHabitId", habit.getId());
            setResult(RESULT_FIRST_USER, resultIntent);
            finish();
        });
    }
}

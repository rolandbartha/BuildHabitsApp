package net.rolandbrt.buildhabits;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HabitActivity extends AppCompatActivity {
    private Habit habit;

    private EditText name, trigger, action, reward, objective;
    private TextView completion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit);

        habit = (Habit) getIntent().getSerializableExtra("habit");

        name = findViewById(R.id.editNameText);
        trigger = findViewById(R.id.editTriggerText);
        action = findViewById(R.id.editActionText);
        reward = findViewById(R.id.editRewardText);
        objective = findViewById(R.id.editObjectiveText);

        completion = findViewById(R.id.completionText);

        RecyclerView tableGrid = findViewById(R.id.tableGrid);

        if (habit != null) {
            tableGrid.setLayoutManager(new LinearLayoutManager(this));
            tableGrid.setAdapter(new HabitRowAdapter(habit, (position, value) -> {
                completion.setText(habit.getCompletion());
            }));

            name.setText(habit.getName());
            trigger.setText(habit.getTrigger());
            action.setText(habit.getAction());
            reward.setText(habit.getReward());
            objective.setText(habit.getObjective());
            completion.setText(habit.getCompletion());
        }

        Button saveButton = findViewById(R.id.button_save);
        findViewById(R.id.button_back).setOnClickListener(v -> finish());

        saveButton.setOnClickListener(v -> {
            habit.setName(name.getText().toString());
            habit.setTrigger(trigger.getText().toString());
            habit.setAction(action.getText().toString());
            habit.setReward(reward.getText().toString());
            habit.setObjective(objective.getText().toString());

            Intent result = new Intent();
            result.putExtra("habit", habit);
            setResult(RESULT_OK, result);
            finish();
        });
    }
}

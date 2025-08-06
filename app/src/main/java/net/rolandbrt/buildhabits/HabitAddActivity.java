package net.rolandbrt.buildhabits;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import net.rolandbrt.buildhabits.models.Habit;

public class HabitAddActivity extends AppCompatActivity {
    private Habit habit;

    private EditText name, trigger, action, reward, objective;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit_add);

        habit = (Habit) getIntent().getSerializableExtra("habit");

        name = findViewById(R.id.editNameText);
        trigger = findViewById(R.id.editTriggerText);
        action = findViewById(R.id.editActionText);
        reward = findViewById(R.id.editRewardText);
        objective = findViewById(R.id.editObjectiveText);

        findViewById(R.id.button_save).setOnClickListener(v -> {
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
        findViewById(R.id.button_delete).setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("deletedHabitId", habit.getId());
            setResult(RESULT_FIRST_USER, resultIntent);
            finish();
        });
    }
}
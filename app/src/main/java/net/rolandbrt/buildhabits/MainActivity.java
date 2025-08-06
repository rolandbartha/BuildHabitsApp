package net.rolandbrt.buildhabits;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import net.rolandbrt.buildhabits.adapters.HabitAdapter;
import net.rolandbrt.buildhabits.helpers.HabitDatabaseHelper;
import net.rolandbrt.buildhabits.models.Habit;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final HabitDatabaseHelper db = new HabitDatabaseHelper(this);
    private final List<Habit> habits = new ArrayList<>();

    private HabitAdapter adapter;
    private final ActivityResultLauncher<Intent> habitEditorLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Habit updatedHabit = (Habit) result.getData().getSerializableExtra("habit");
                    if (updatedHabit != null) {
                        db.updateHabit(updatedHabit);
                        int position = getPositionById(updatedHabit.getId());
                        if (position != -1) {
                            habits.set(position, updatedHabit);
                            adapter.notifyItemChanged(position);
                        }
                    }
                } else if (result.getResultCode() == RESULT_FIRST_USER && result.getData() != null) {
                    int deletedId = result.getData().getIntExtra("deletedHabitId", -1);
                    if (deletedId != -1) {
                        db.deleteHabit(deletedId);
                        int position = getPositionById(deletedId);
                        if (position != -1) {
                            habits.remove(position);
                            adapter.notifyItemRemoved(position);
                        }
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        habits.addAll(db.getAllHabits());

        adapter = new HabitAdapter(habits, (habit) -> {
            Intent intent = new Intent(MainActivity.this, HabitActivity.class);
            intent.putExtra("habit", habit);
            habitEditorLauncher.launch(intent);
        });

        RecyclerView habitView = findViewById(R.id.habitList);
        habitView.setLayoutManager(new LinearLayoutManager(this));
        habitView.setAdapter(adapter);

        findViewById(R.id.addHabitButton).setOnClickListener(v -> {
            Habit habit = new Habit();
            habit.setDays(new boolean[30]);
            habits.add(habit);
            db.insertHabit(habit);
            adapter.notifyItemChanged(habit.getId());
            Intent intent = new Intent(MainActivity.this, HabitAddActivity.class);
            intent.putExtra("habit", habit);
            habitEditorLauncher.launch(intent);
        });
    }

    private int getPositionById(int id) {
        for (int i = 0; i < habits.size(); i++) {
            if (habits.get(i).getId() == id) {
                return i;
            }
        }
        return -1;
    }
}
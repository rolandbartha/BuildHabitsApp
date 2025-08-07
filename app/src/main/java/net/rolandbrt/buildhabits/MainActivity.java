package net.rolandbrt.buildhabits;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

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
                    Habit habit = (Habit) result.getData().getSerializableExtra("habit");
                    if (habit != null) {
                        int position;
                        if (habit.getId() > 0 &&
                                (position = getPositionById(habit.getId())) != -1) {
                            habits.set(position, habit);
                            db.updateHabit(habit);
                            adapter.notifyItemChanged(position);
                            Log.d("update", "id: " + habit.getId() + " " + position);
                        } else if (habit.getId() == 0) {
                            habits.add(habit);
                            db.insertHabit(habit);
                            position = getPositionById(habit.getId());
                            if (position != -1) {
                                adapter.notifyItemInserted(position);
                                Log.d("insert", "id: " + habit.getId() + " " + position);
                            }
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
                            Log.d("remove", "id: " + deletedId + " " + position);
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
            Intent intent = new Intent(this, HabitActivity.class);
            intent.putExtra("habit", habit);
            habitEditorLauncher.launch(intent);
        });

        RecyclerView habitView = findViewById(R.id.habitList);
        habitView.setLayoutManager(new LinearLayoutManager(this));
        habitView.setAdapter(adapter);

        findViewById(R.id.addHabitButton).setOnClickListener(v -> {
            Habit habit = new Habit();
            habit.setDays(new boolean[30]);
            Intent intent = new Intent(this, HabitAddActivity.class);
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
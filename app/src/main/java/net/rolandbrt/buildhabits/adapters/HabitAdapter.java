package net.rolandbrt.buildhabits.adapters;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import net.rolandbrt.buildhabits.R;
import net.rolandbrt.buildhabits.models.Habit;

import java.util.List;

public class HabitAdapter extends RecyclerView.Adapter<HabitAdapter.ViewHolder> {

    public interface ClickListener {
        void onClick(Habit habit);
    }

    private final List<Habit> habits;
    private final ClickListener listener;

    public HabitAdapter(List<Habit> habits, ClickListener listener) {
        this.habits = habits;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameText, percentageText, triggerText, actionText, rewardText,objectiveText;

        public ViewHolder(View view) {
            super(view);
            nameText = view.findViewById(R.id.nameText);
            percentageText = view.findViewById(R.id.percentageText);
            triggerText = view.findViewById(R.id.triggerText);
            actionText = view.findViewById(R.id.actionText);
            rewardText = view.findViewById(R.id.rewardText);
            objectiveText = view.findViewById(R.id.objectiveText);
        }

        public void bind(Habit habit) {
            nameText.setText(habit.getName());
            percentageText.setText(habit.getCompletion());
            triggerText.setText(habit.getTrigger());
            actionText.setText(habit.getAction());
            rewardText.setText(habit.getReward());
            objectiveText.setText(habit.getObjective());
        }
    }

    @NonNull
    @Override
    public HabitAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.habit_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Habit habit = habits.get(position);
        holder.itemView.setOnClickListener(null);
        holder.bind(habit);
        holder.itemView.setOnClickListener(v -> listener.onClick(habit));
    }

    @Override
    public int getItemCount() {
        return habits.size();
    }
}
package net.rolandbrt.buildhabits.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import net.rolandbrt.buildhabits.R;
import net.rolandbrt.buildhabits.models.Habit;

public class HabitDayAdapter extends RecyclerView.Adapter<HabitDayAdapter.ViewHolder> {

    public interface CheckListener {
        void onChange(int position, boolean value);
    }

    private final Habit habit;
    private final CheckListener listener;

    public HabitDayAdapter(Habit habit, CheckListener listener) {
        this.habit = habit;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView dayText;
        CheckBox doneCheck;

        public ViewHolder(View view) {
            super(view);
            dayText = view.findViewById(R.id.dayText);
            doneCheck = view.findViewById(R.id.doneCheck);
        }

        public void bind(int count, boolean done) {
            dayText.setText("Day " + (count + 1));
            doneCheck.setChecked(done);
        }
    }

    @NonNull
    @Override
    public HabitDayAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.habit_day, parent, false);
        return new HabitDayAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(HabitDayAdapter.ViewHolder holder, int position) {
        boolean done = habit.getDays()[position];
        holder.doneCheck.setOnCheckedChangeListener(null);
        holder.bind(position, done);
        holder.doneCheck.setOnCheckedChangeListener((button, checked) -> {
            habit.getDays()[position] = checked;
            listener.onChange(position, checked);
        });
    }

    @Override
    public int getItemCount() {
        return habit.getDays().length;
    }
}
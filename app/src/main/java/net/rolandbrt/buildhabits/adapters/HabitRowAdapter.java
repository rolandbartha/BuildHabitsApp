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

public class HabitRowAdapter extends RecyclerView.Adapter<HabitRowAdapter.ViewHolder> {

    public interface CheckListener {
        void onChange(int position, boolean value);
    }

    private final Habit habit;
    private final CheckListener listener;

    public HabitRowAdapter(Habit habit, CheckListener listener) {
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
    public HabitRowAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_habit, parent, false);
        return new HabitRowAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(HabitRowAdapter.ViewHolder holder, int position) {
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
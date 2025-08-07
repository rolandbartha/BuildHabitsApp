package net.rolandbrt.buildhabits.models;

import androidx.annotation.NonNull;

import net.rolandbrt.buildhabits.utils.Util;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Habit implements Serializable {
    private int id;
    private String name, trigger, action, reward, objective;
    private boolean[] days;

    public String getCompletion() {
        float completed = 0;
        for (boolean day : days)
            if (day) completed++;
        return Util.df.format((completed / days.length) * 100.0) + "%";
    }

    @NonNull
    @Override
    public String toString() {
        return id + "," + name + "," + trigger + "," + action + "," +
                reward + "," + objective + "," + getCompletion();
    }
}
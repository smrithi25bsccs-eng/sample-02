package com.kindnesskarma.app.ui;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.kindnesskarma.app.R;

import java.util.List;
import java.util.Set;

public class CalendarAdapter extends RecyclerView.Adapter<CalendarAdapter.ViewHolder> {

    public static class DayCell {
        public final int dayNumber; // 0 for empty padding cells
        public final String isoDate;

        public DayCell(int dayNumber, String isoDate) {
            this.dayNumber = dayNumber;
            this.isoDate = isoDate;
        }
    }

    public interface OnDayClickListener {
        void onDayClick(DayCell cell, boolean isActive);
    }

    private final List<DayCell> cells;
    private final Set<String> activeDates;
    private final String todayIso;
    private final OnDayClickListener listener;

    public CalendarAdapter(List<DayCell> cells, Set<String> activeDates, String todayIso, OnDayClickListener listener) {
        this.cells = cells;
        this.activeDates = activeDates;
        this.todayIso = todayIso;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_calendar_day, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DayCell cell = cells.get(position);
        if (cell.dayNumber == 0) {
            holder.tvDay.setText("");
            holder.tvDay.setBackground(null);
            holder.itemView.setOnClickListener(null);
            return;
        }

        holder.tvDay.setText(String.valueOf(cell.dayNumber));
        boolean isActive = activeDates.contains(cell.isoDate);
        boolean isToday = todayIso.equals(cell.isoDate);

        if (isActive) {
            GradientDrawable bg = new GradientDrawable();
            bg.setShape(GradientDrawable.OVAL);
            bg.setColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.primary));
            if (isToday) {
                bg.setStroke(4, ContextCompat.getColor(holder.itemView.getContext(), R.color.accent));
            }
            holder.tvDay.setBackground(bg);
            holder.tvDay.setTextColor(Color.WHITE);
            holder.tvDay.setTypeface(null, Typeface.BOLD);
        } else if (isToday) {
            GradientDrawable bg = new GradientDrawable();
            bg.setShape(GradientDrawable.OVAL);
            bg.setColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.primary_light));
            bg.setStroke(3, ContextCompat.getColor(holder.itemView.getContext(), R.color.primary));
            holder.tvDay.setBackground(bg);
            holder.tvDay.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.primary_dark));
            holder.tvDay.setTypeface(null, Typeface.BOLD);
        } else {
            holder.tvDay.setBackground(null);
            holder.tvDay.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.text_primary));
            holder.tvDay.setTypeface(null, Typeface.NORMAL);
        }

        holder.itemView.setOnClickListener(v -> listener.onDayClick(cell, isActive));
    }

    @Override
    public int getItemCount() {
        return cells.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvDay;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDay = itemView.findViewById(R.id.tv_calendar_day);
        }
    }
}

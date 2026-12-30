package com.kindnesskarma.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kindnesskarma.app.R;
import com.kindnesskarma.app.data.KarmaManager;
import com.kindnesskarma.app.model.ActivityLog;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class ActivityFragment extends Fragment {

    private KarmaManager karmaManager;
    private Calendar displayedMonth;
    private TextView tvCalendarMonth;
    private RecyclerView rvCalendar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_activity, container, false);
        karmaManager = KarmaManager.getInstance(requireContext());
        displayedMonth = Calendar.getInstance();
        displayedMonth.set(Calendar.DAY_OF_MONTH, 1);

        List<ActivityLog> logs = karmaManager.getActivityLogs();
        TextView tvActsCount = view.findViewById(R.id.tv_acts_count);
        TextView tvActivityKarma = view.findViewById(R.id.tv_activity_karma);
        RecyclerView rvBadges = view.findViewById(R.id.rv_badges);
        RecyclerView rvActivity = view.findViewById(R.id.rv_activity);
        tvCalendarMonth = view.findViewById(R.id.tv_calendar_month);
        rvCalendar = view.findViewById(R.id.rv_calendar);

        tvActsCount.setText(String.valueOf(logs.size()));
        tvActivityKarma.setText(String.valueOf(karmaManager.getTotalKarma()));

        rvBadges.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvBadges.setAdapter(new BadgeAdapter(karmaManager.getBadges()));

        rvCalendar.setLayoutManager(new GridLayoutManager(requireContext(), 7));
        view.findViewById(R.id.btn_prev_month).setOnClickListener(v -> {
            displayedMonth.add(Calendar.MONTH, -1);
            renderCalendar();
        });
        view.findViewById(R.id.btn_next_month).setOnClickListener(v -> {
            displayedMonth.add(Calendar.MONTH, 1);
            renderCalendar();
        });
        renderCalendar();

        rvActivity.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvActivity.setAdapter(new ActivityAdapter(logs));

        return view;
    }

    private void renderCalendar() {
        SimpleDateFormat monthFmt = new SimpleDateFormat("MMMM yyyy", Locale.getDefault());
        SimpleDateFormat isoFmt = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        tvCalendarMonth.setText(monthFmt.format(displayedMonth.getTime()));

        Calendar cal = (Calendar) displayedMonth.clone();
        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK) - 1; // 0 = Sunday
        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        List<CalendarAdapter.DayCell> cells = new ArrayList<>();
        for (int i = 0; i < firstDayOfWeek; i++) {
            cells.add(new CalendarAdapter.DayCell(0, ""));
        }
        for (int day = 1; day <= daysInMonth; day++) {
            cal.set(Calendar.DAY_OF_MONTH, day);
            cells.add(new CalendarAdapter.DayCell(day, isoFmt.format(cal.getTime())));
        }

        Set<String> activeDates = karmaManager.getActiveDates();
        String todayIso = isoFmt.format(new Date());

        rvCalendar.setAdapter(new CalendarAdapter(cells, activeDates, todayIso, (cell, isActive) -> {
            String msg = isActive
                    ? cell.isoDate + ": Kindness act completed!"
                    : cell.isoDate + ": No acts logged yet";
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show();
        }));
    }
}

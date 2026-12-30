package com.kindnesskarma.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kindnesskarma.app.R;
import com.kindnesskarma.app.data.KarmaManager;
import com.kindnesskarma.app.model.ActivityLog;

import java.util.List;

public class ActivityFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_activity, container, false);
        KarmaManager karmaManager = KarmaManager.getInstance(requireContext());

        List<ActivityLog> logs = karmaManager.getActivityLogs();
        TextView tvActsCount = view.findViewById(R.id.tv_acts_count);
        TextView tvActivityKarma = view.findViewById(R.id.tv_activity_karma);
        RecyclerView rvActivity = view.findViewById(R.id.rv_activity);

        tvActsCount.setText(String.valueOf(logs.size()));
        tvActivityKarma.setText(String.valueOf(karmaManager.getTotalKarma()));
        rvActivity.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvActivity.setAdapter(new ActivityAdapter(logs));

        return view;
    }
}

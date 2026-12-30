package com.kindnesskarma.app.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kindnesskarma.app.R;
import com.kindnesskarma.app.data.KarmaManager;
import com.kindnesskarma.app.model.Challenge;

import java.util.List;

public class ChallengesFragment extends Fragment {

    private KarmaManager karmaManager;
    private TextView tvTotalKarma;
    private TextView tvStreak;
    private TextView tvRankBadge;
    private RecyclerView rvChallenges;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenges, container, false);
        karmaManager = KarmaManager.getInstance(requireContext());

        tvTotalKarma = view.findViewById(R.id.tv_total_karma);
        tvStreak = view.findViewById(R.id.tv_streak);
        tvRankBadge = view.findViewById(R.id.tv_rank_badge);
        rvChallenges = view.findViewById(R.id.rv_challenges);
        rvChallenges.setLayoutManager(new LinearLayoutManager(requireContext()));

        view.findViewById(R.id.btn_log_custom).setOnClickListener(v -> showLogCustomDialog());

        refreshUI();
        return view;
    }

    private void refreshUI() {
        tvTotalKarma.setText(String.valueOf(karmaManager.getTotalKarma()));
        tvStreak.setText(karmaManager.getDailyStreak() + " days");
        tvRankBadge.setText(karmaManager.getRankTitle());

        List<Challenge> challenges = karmaManager.getDailyChallenges();
        rvChallenges.setAdapter(new ChallengeAdapter(challenges, challenge -> {
            karmaManager.completeChallenge(challenge);
            Toast.makeText(requireContext(), "+" + challenge.getKarmaPoints() + " Karma earned!", Toast.LENGTH_SHORT).show();
            refreshUI();
        }));
    }

    private void showLogCustomDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_log_kindness, null);
        EditText etTitle = dialogView.findViewById(R.id.et_act_title);
        EditText etCategory = dialogView.findViewById(R.id.et_act_category);

        new AlertDialog.Builder(requireContext())
                .setTitle("Log Kindness Act (+25 Karma)")
                .setView(dialogView)
                .setPositiveButton("Log", (dialog, which) -> {
                    String title = etTitle.getText().toString().trim();
                    String category = etCategory.getText().toString().trim();
                    if (!title.isEmpty()) {
                        karmaManager.logCustomKindness(title, category.isEmpty() ? "Kindness" : category, 25);
                        Toast.makeText(requireContext(), "+25 Karma earned!", Toast.LENGTH_SHORT).show();
                        refreshUI();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

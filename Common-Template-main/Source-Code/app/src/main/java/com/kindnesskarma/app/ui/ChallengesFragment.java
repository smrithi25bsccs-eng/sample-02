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

import com.google.android.material.chip.ChipGroup;
import com.kindnesskarma.app.R;
import com.kindnesskarma.app.data.KarmaManager;
import com.kindnesskarma.app.model.Challenge;

import java.util.ArrayList;
import java.util.List;

public class ChallengesFragment extends Fragment {

    private KarmaManager karmaManager;
    private TextView tvTotalKarma;
    private TextView tvStreak;
    private TextView tvCompletedCount;
    private TextView tvRankBadge;
    private TextView tvQuote;
    private RecyclerView rvChallenges;
    private String selectedCategory = "All";
    private String pendingPhotoUri = "";
    private android.widget.ImageView pendingPhotoPreview;

    private final androidx.activity.result.ActivityResultLauncher<String> photoPickerLauncher =
            registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    pendingPhotoUri = uri.toString();
                    if (pendingPhotoPreview != null) {
                        pendingPhotoPreview.setVisibility(View.VISIBLE);
                        pendingPhotoPreview.setImageURI(uri);
                    }
                }
            });

    private final String[] quotes = {
            "“No act of kindness, no matter how small, is ever wasted.” — Aesop",
            "“Carry out a random act of kindness, with no expectation of reward.” — Princess Diana",
            "“Kindness is a language which the deaf can hear and the blind can see.” — Mark Twain",
            "“A single act of kindness throws out roots in all directions.” — Amelia Earhart"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenges, container, false);
        karmaManager = KarmaManager.getInstance(requireContext());

        tvTotalKarma = view.findViewById(R.id.tv_total_karma);
        tvStreak = view.findViewById(R.id.tv_streak);
        tvCompletedCount = view.findViewById(R.id.tv_completed_count);
        tvRankBadge = view.findViewById(R.id.tv_rank_badge);
        tvQuote = view.findViewById(R.id.tv_motivational_quote);
        rvChallenges = view.findViewById(R.id.rv_challenges);
        rvChallenges.setLayoutManager(new LinearLayoutManager(requireContext()));

        view.findViewById(R.id.btn_log_custom).setOnClickListener(v -> showLogCustomDialog());
        view.findViewById(R.id.btn_random_challenge).setOnClickListener(v -> {
            Challenge randomChallenge = karmaManager.generateRandomChallenge(selectedCategory);
            showChallengeDetailsDialog(randomChallenge);
        });

        ChipGroup chipGroup = view.findViewById(R.id.chip_group_categories);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            if (id == R.id.chip_helping_people) selectedCategory = "Helping People";
            else if (id == R.id.chip_environment) selectedCategory = "Environment";
            else if (id == R.id.chip_animal_care) selectedCategory = "Animal Care";
            else if (id == R.id.chip_family) selectedCategory = "Family";
            else if (id == R.id.chip_community_service) selectedCategory = "Community Service";
            else selectedCategory = "All";
            refreshUI();
        });

        refreshUI();
        return view;
    }

    private void refreshUI() {
        tvTotalKarma.setText(String.valueOf(karmaManager.getTotalKarma()));
        tvStreak.setText(karmaManager.getDailyStreak() + " days");
        tvCompletedCount.setText(String.valueOf(karmaManager.getActivityLogs().size()));
        tvRankBadge.setText(karmaManager.getRankTitle());
        int quoteIndex = karmaManager.getActivityLogs().size() % quotes.length;
        tvQuote.setText(quotes[quoteIndex]);

        List<Challenge> allChallenges = karmaManager.getDailyChallenges();
        List<Challenge> filtered = new ArrayList<>();
        for (Challenge c : allChallenges) {
            if ("All".equals(selectedCategory) || selectedCategory.equals(c.getCategory())) {
                filtered.add(c);
            }
        }
        rvChallenges.setAdapter(new ChallengeAdapter(filtered, karmaManager.getTotalKarma(), new ChallengeAdapter.OnChallengeCompleteListener() {
            @Override
            public void onComplete(Challenge challenge) {
                String milestone = karmaManager.completeChallenge(challenge);
                Toast.makeText(requireContext(), "+" + challenge.getKarmaPoints() + " Karma earned!", Toast.LENGTH_SHORT).show();
                if (milestone != null) {
                    new AlertDialog.Builder(requireContext())
                            .setTitle("Streak Milestone Unlocked!")
                            .setMessage(milestone)
                            .setPositiveButton("Awesome!", null)
                            .show();
                }
                refreshUI();
            }

            @Override
            public void onSelect(Challenge challenge) {
                showChallengeDetailsDialog(challenge);
            }
        }));
    }

    private void showChallengeDetailsDialog(Challenge challenge) {
        String message = challenge.getDescription() + "\n\n"
                + "Instructions:\n" + challenge.getInstructions() + "\n\n"
                + "Difficulty: " + challenge.getDifficulty() + "\n"
                + "Estimated Time: " + challenge.getEstimatedTime() + "\n"
                + "Reward: +" + challenge.getKarmaPoints() + " Karma";

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext())
                .setTitle(challenge.getTitle() + " (" + challenge.getCategory() + ")")
                .setMessage(message)
                .setNegativeButton("Close", null);

        if (!challenge.isCompleted()) {
            builder.setPositiveButton("Complete Challenge", (d, w) -> {
                String milestone = karmaManager.completeChallenge(challenge);
                Toast.makeText(requireContext(), "+" + challenge.getKarmaPoints() + " Karma earned!", Toast.LENGTH_SHORT).show();
                if (milestone != null) {
                    new AlertDialog.Builder(requireContext())
                            .setTitle("Streak Milestone Unlocked!")
                            .setMessage(milestone)
                            .setPositiveButton("Awesome!", null)
                            .show();
                }
                refreshUI();
            });
        }
        builder.show();
    }

    private void showLogCustomDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_log_kindness, null);
        EditText etTitle = dialogView.findViewById(R.id.et_act_title);
        EditText etDesc = dialogView.findViewById(R.id.et_act_desc);
        EditText etLocation = dialogView.findViewById(R.id.et_act_location);
        android.widget.Spinner spinnerCategory = dialogView.findViewById(R.id.spinner_act_category);
        android.widget.Button btnPickDate = dialogView.findViewById(R.id.btn_pick_date);
        android.widget.Button btnAttachPhoto = dialogView.findViewById(R.id.btn_attach_photo);
        pendingPhotoPreview = dialogView.findViewById(R.id.iv_photo_preview);
        pendingPhotoUri = "";

        btnAttachPhoto.setOnClickListener(v -> photoPickerLauncher.launch("image/*"));

        String[] categories = {"Helping People", "Environment", "Animal Care", "Family", "Community Service"};
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(adapter);

        final String[] selectedDate = {""};
        btnPickDate.setOnClickListener(v -> {
            java.util.Calendar cal = java.util.Calendar.getInstance();
            new android.app.DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
                java.util.Calendar chosen = java.util.Calendar.getInstance();
                chosen.set(year, month, dayOfMonth);
                String formatted = new java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.getDefault()).format(chosen.getTime());
                selectedDate[0] = formatted;
                btnPickDate.setText("Date: " + formatted);
            }, cal.get(java.util.Calendar.YEAR), cal.get(java.util.Calendar.MONTH), cal.get(java.util.Calendar.DAY_OF_MONTH)).show();
        });

        new AlertDialog.Builder(requireContext())
                .setTitle("Log Kindness Act (+25 Karma)")
                .setView(dialogView)
                .setPositiveButton("Log", (dialog, which) -> {
                    String title = etTitle.getText().toString().trim();
                    String desc = etDesc.getText().toString().trim();
                    String location = etLocation.getText().toString().trim();
                    String category = spinnerCategory.getSelectedItem().toString();
                    if (!title.isEmpty()) {
                        karmaManager.logCustomKindness(title, desc, category, 25, selectedDate[0], pendingPhotoUri, location);
                        Toast.makeText(requireContext(), "+25 Karma earned!", Toast.LENGTH_SHORT).show();
                        refreshUI();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}

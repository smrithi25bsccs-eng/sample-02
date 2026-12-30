package com.kindnesskarma.app.ui;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.kindnesskarma.app.R;
import com.kindnesskarma.app.data.KarmaManager;
import com.kindnesskarma.app.model.CommunityPin;

import java.util.List;

public class CommunityMapFragment extends Fragment {

    private TextView tvPinTitle;
    private TextView tvPinNeighborhood;
    private TextView tvPinDesc;
    private TextView tvPinKarma;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);

        tvPinTitle = view.findViewById(R.id.tv_pin_title);
        tvPinNeighborhood = view.findViewById(R.id.tv_pin_neighborhood);
        tvPinDesc = view.findViewById(R.id.tv_pin_desc);
        tvPinKarma = view.findViewById(R.id.tv_pin_karma);
        FrameLayout mapCanvas = view.findViewById(R.id.map_canvas);
        RecyclerView rvLeaderboard = view.findViewById(R.id.rv_leaderboard);
        ChipGroup chipGroup = view.findViewById(R.id.chip_group_leaderboard);

        KarmaManager karmaManager = KarmaManager.getInstance(requireContext());
        List<CommunityPin> pins = karmaManager.getCommunityPins();
        if (!pins.isEmpty()) {
            showPinDetails(pins.get(0));
        }

        rvLeaderboard.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvLeaderboard.setAdapter(new LeaderboardAdapter(karmaManager.getLeaderboard("Global")));

        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            int id = checkedIds.get(0);
            String scope = "Global";
            if (id == R.id.chip_country) scope = "Country";
            else if (id == R.id.chip_friends) scope = "Friends";
            rvLeaderboard.setAdapter(new LeaderboardAdapter(karmaManager.getLeaderboard(scope)));
        });

        view.findViewById(R.id.btn_community_feed).setOnClickListener(v ->
                new android.app.AlertDialog.Builder(requireContext())
                        .setTitle("Community Feed")
                        .setMessage("Maya Lin shared: \"Planted 3 trees at Oakwood Park!\"\n♥ 24 Likes  •  💬 5 Comments\n\nAarav Patel shared: \"Donated 10 books to the community library.\"\n♥ 18 Likes  •  💬 3 Comments")
                        .setPositiveButton("Like Latest ♥", (d, w) ->
                                android.widget.Toast.makeText(requireContext(), "Liked Maya Lin's kindness post!", android.widget.Toast.LENGTH_SHORT).show())
                        .setNegativeButton("Close", null)
                        .show());

        view.findViewById(R.id.btn_find_friends).setOnClickListener(v ->
                new android.app.AlertDialog.Builder(requireContext())
                        .setTitle("Find & Follow Friends")
                        .setItems(new String[]{"Maya Lin (410 Karma) — Follow", "Liam Brooks (220 Karma) — Follow", "Sofia Gomez (145 Karma) — Follow"}, (d, which) ->
                                android.widget.Toast.makeText(requireContext(), "Followed friend! You can now celebrate their achievements.", android.widget.Toast.LENGTH_SHORT).show())
                        .setNegativeButton("Close", null)
                        .show());

        mapCanvas.post(() -> {
            int width = mapCanvas.getWidth();
            int height = mapCanvas.getHeight();
            int pinSize = (int) (36 * getResources().getDisplayMetrics().density);

            for (int i = 0; i < pins.size(); i++) {
                CommunityPin pin = pins.get(i);
                TextView marker = new TextView(requireContext());
                marker.setText(String.valueOf(i + 1));
                marker.setTextColor(Color.WHITE);
                marker.setGravity(Gravity.CENTER);
                marker.setTextSize(13f);

                GradientDrawable bg = new GradientDrawable();
                bg.setShape(GradientDrawable.OVAL);
                bg.setColor(ContextCompat.getColor(requireContext(), R.color.primary));
                bg.setStroke(4, Color.WHITE);
                marker.setBackground(bg);

                FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(pinSize, pinSize);
                params.leftMargin = Math.max(0, Math.min(width - pinSize, (int) (pin.getXPercent() * width) - pinSize / 2));
                params.topMargin = Math.max(0, Math.min(height - pinSize, (int) (pin.getYPercent() * height) - pinSize / 2));
                marker.setLayoutParams(params);

                marker.setOnClickListener(v -> showPinDetails(pin));
                mapCanvas.addView(marker);
            }
        });

        return view;
    }

    private void showPinDetails(CommunityPin pin) {
        tvPinTitle.setText(pin.getTitle());
        tvPinNeighborhood.setText(pin.getNeighborhood() + " • " + pin.getCategory());
        tvPinDesc.setText(pin.getDescription());
        tvPinKarma.setText("+" + pin.getKarmaPoints() + " Community Karma");
    }
}

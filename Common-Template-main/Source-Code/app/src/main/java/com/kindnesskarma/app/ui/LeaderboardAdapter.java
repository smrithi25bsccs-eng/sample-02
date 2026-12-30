package com.kindnesskarma.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.kindnesskarma.app.R;
import com.kindnesskarma.app.model.LeaderboardEntry;

import java.util.List;

public class LeaderboardAdapter extends RecyclerView.Adapter<LeaderboardAdapter.ViewHolder> {

    private final List<LeaderboardEntry> entries;

    public LeaderboardAdapter(List<LeaderboardEntry> entries) {
        this.entries = entries;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LeaderboardEntry entry = entries.get(position);
        holder.tvRank.setText("#" + entry.getRank());
        holder.tvName.setText(entry.getName());
        holder.tvMeta.setText(entry.getCountry() + " • " + entry.getActsCount() + " acts");
        holder.tvKarma.setText(entry.getKarmaPoints() + " Karma");

        int bg = entry.isCurrentUser()
                ? ContextCompat.getColor(holder.itemView.getContext(), R.color.primary_light)
                : ContextCompat.getColor(holder.itemView.getContext(), R.color.surface);
        holder.card.setCardBackgroundColor(bg);
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final MaterialCardView card;
        final TextView tvRank;
        final TextView tvName;
        final TextView tvMeta;
        final TextView tvKarma;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.card_leader);
            tvRank = itemView.findViewById(R.id.tv_leader_rank);
            tvName = itemView.findViewById(R.id.tv_leader_name);
            tvMeta = itemView.findViewById(R.id.tv_leader_meta);
            tvKarma = itemView.findViewById(R.id.tv_leader_karma);
        }
    }
}

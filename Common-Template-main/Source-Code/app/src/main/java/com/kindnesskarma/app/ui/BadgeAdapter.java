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
import com.kindnesskarma.app.model.Badge;

import java.util.List;

public class BadgeAdapter extends RecyclerView.Adapter<BadgeAdapter.ViewHolder> {

    private final List<Badge> badges;

    public BadgeAdapter(List<Badge> badges) {
        this.badges = badges;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_badge, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Badge badge = badges.get(position);
        holder.tvTitle.setText(badge.getTitle());

        if (badge.isUnlocked()) {
            holder.tvStatus.setText("Unlocked ★");
            holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.accent_light));
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.text_primary));
            holder.tvDesc.setText(badge.getDescription());
            holder.card.setAlpha(1.0f);
        } else {
            holder.tvStatus.setText("Locked");
            holder.tvStatus.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.divider));
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.text_secondary));
            holder.tvDesc.setText("Goal: " + badge.getRequirement());
            holder.card.setAlpha(0.75f);
        }
    }

    @Override
    public int getItemCount() {
        return badges.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final MaterialCardView card;
        final TextView tvStatus;
        final TextView tvTitle;
        final TextView tvDesc;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.card_badge);
            tvStatus = itemView.findViewById(R.id.tv_badge_status);
            tvTitle = itemView.findViewById(R.id.tv_badge_title);
            tvDesc = itemView.findViewById(R.id.tv_badge_desc);
        }
    }
}

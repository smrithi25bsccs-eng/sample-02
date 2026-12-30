package com.kindnesskarma.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.kindnesskarma.app.R;
import com.kindnesskarma.app.model.Challenge;

import java.util.List;

public class ChallengeAdapter extends RecyclerView.Adapter<ChallengeAdapter.ViewHolder> {

    public interface OnChallengeCompleteListener {
        void onComplete(Challenge challenge);
        void onSelect(Challenge challenge);
    }

    private final List<Challenge> challenges;
    private final int totalKarma;
    private final OnChallengeCompleteListener listener;

    public ChallengeAdapter(List<Challenge> challenges, int totalKarma, OnChallengeCompleteListener listener) {
        this.challenges = challenges;
        this.totalKarma = totalKarma;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_challenge, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Challenge item = challenges.get(position);
        holder.tvCategory.setText(item.getCategory());
        holder.tvDifficulty.setText(item.getDifficulty());
        holder.tvKarmaReward.setText("+" + item.getKarmaPoints() + " Karma");
        holder.tvTitle.setText(item.getTitle());
        holder.tvDesc.setText(item.getDescription());
        holder.itemView.setOnClickListener(v -> listener.onSelect(item));

        if (item.isCompleted()) {
            holder.btnComplete.setText("Completed ✓");
            holder.btnComplete.setEnabled(false);
            holder.btnComplete.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.success));
        } else if (item.getRequiredKarma() > totalKarma) {
            holder.btnComplete.setText("Locked (Requires " + item.getRequiredKarma() + " Karma)");
            holder.btnComplete.setEnabled(false);
            holder.btnComplete.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.text_secondary));
        } else {
            holder.btnComplete.setText("Complete Challenge");
            holder.btnComplete.setEnabled(true);
            holder.btnComplete.setBackgroundColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.primary));
            holder.btnComplete.setOnClickListener(v -> listener.onComplete(item));
        }
    }

    @Override
    public int getItemCount() {
        return challenges.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvCategory;
        final TextView tvDifficulty;
        final TextView tvKarmaReward;
        final TextView tvTitle;
        final TextView tvDesc;
        final MaterialButton btnComplete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tv_category);
            tvDifficulty = itemView.findViewById(R.id.tv_difficulty);
            tvKarmaReward = itemView.findViewById(R.id.tv_karma_reward);
            tvTitle = itemView.findViewById(R.id.tv_challenge_title);
            tvDesc = itemView.findViewById(R.id.tv_challenge_desc);
            btnComplete = itemView.findViewById(R.id.btn_complete);
        }
    }
}

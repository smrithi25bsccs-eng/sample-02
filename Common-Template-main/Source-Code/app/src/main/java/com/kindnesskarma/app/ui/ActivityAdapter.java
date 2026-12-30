package com.kindnesskarma.app.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kindnesskarma.app.R;
import com.kindnesskarma.app.model.ActivityLog;

import java.util.List;

public class ActivityAdapter extends RecyclerView.Adapter<ActivityAdapter.ViewHolder> {

    private final List<ActivityLog> logs;

    public ActivityAdapter(List<ActivityLog> logs) {
        this.logs = logs;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_activity, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ActivityLog log = logs.get(position);
        holder.tvTitle.setText(log.getTitle());
        if (log.getDescription() != null && !log.getDescription().isEmpty()) {
            holder.tvDesc.setVisibility(View.VISIBLE);
            holder.tvDesc.setText(log.getDescription());
        } else {
            holder.tvDesc.setVisibility(View.GONE);
        }
        String meta = log.getCategory() + " • " + log.getTimestamp();
        if (log.getLocation() != null && !log.getLocation().isEmpty()) {
            meta += " • " + log.getLocation();
        }
        holder.tvMeta.setText(meta);
        holder.tvKarma.setText("+" + log.getKarmaEarned());
        if (log.getPhotoUri() != null && !log.getPhotoUri().isEmpty()) {
            holder.ivPhoto.setVisibility(View.VISIBLE);
            holder.ivPhoto.setImageURI(android.net.Uri.parse(log.getPhotoUri()));
        } else {
            holder.ivPhoto.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return logs.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvTitle;
        final TextView tvDesc;
        final TextView tvMeta;
        final TextView tvKarma;
        final android.widget.ImageView ivPhoto;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_act_title);
            tvDesc = itemView.findViewById(R.id.tv_act_desc);
            tvMeta = itemView.findViewById(R.id.tv_act_meta);
            tvKarma = itemView.findViewById(R.id.tv_act_karma);
            ivPhoto = itemView.findViewById(R.id.iv_act_photo);
        }
    }
}

package com.example.ecohero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AchievementAdapter extends RecyclerView.Adapter<AchievementAdapter.AchievementViewHolder> {

    private List<Achievement> achievementList;

    public AchievementAdapter(List<Achievement> achievementList) {
        this.achievementList = achievementList;
    }

    @NonNull
    @Override
    public AchievementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.achievement_item, parent, false);
        return new AchievementViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AchievementViewHolder holder, int position) {
        Achievement achievement = achievementList.get(position);
        holder.bind(achievement);
    }

    @Override
    public int getItemCount() {
        return achievementList.size();
    }

    public void updateAchievements(List<Achievement> achievements) {
        this.achievementList = achievements;
        notifyDataSetChanged();
    }

    class AchievementViewHolder extends RecyclerView.ViewHolder {
        private TextView titleText, descriptionText, statusText, unlockedText;

        public AchievementViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.achievementTitle);
            descriptionText = itemView.findViewById(R.id.achievementDescription);
            statusText = itemView.findViewById(R.id.achievementStatus);
            unlockedText = itemView.findViewById(R.id.achievementUnlocked);
        }

        public void bind(Achievement achievement) {
            titleText.setText(achievement.getTitle());
            descriptionText.setText(achievement.getDescription());

            if (achievement.isUnlocked()) {
                statusText.setVisibility(View.GONE);
                unlockedText.setVisibility(View.VISIBLE);
            } else {
                statusText.setVisibility(View.VISIBLE);
                unlockedText.setVisibility(View.GONE);
            }
        }
    }
}

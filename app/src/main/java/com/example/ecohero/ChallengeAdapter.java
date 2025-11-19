package com.example.ecohero;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChallengeAdapter extends RecyclerView.Adapter<ChallengeAdapter.ChallengeViewHolder> {

    private List<Challenge> challengeList;
    private OnChallengeCompleteListener completeListener;

    public interface OnChallengeCompleteListener {
        void onChallengeComplete(Challenge challenge);
    }

    public ChallengeAdapter(List<Challenge> challengeList, OnChallengeCompleteListener completeListener) {
        this.challengeList = challengeList;
        this.completeListener = completeListener;
    }

    @NonNull
    @Override
    public ChallengeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.challenge_item, parent, false);
        return new ChallengeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChallengeViewHolder holder, int position) {
        Challenge challenge = challengeList.get(position);
        holder.bind(challenge);
    }

    @Override
    public int getItemCount() {
        return challengeList.size();
    }

    public void updateChallenges(List<Challenge> challenges) {
        this.challengeList = challenges;
        notifyDataSetChanged();
    }

    class ChallengeViewHolder extends RecyclerView.ViewHolder {
        private TextView titleText, descriptionText, categoryText, pointsText, completedText;
        private Button completeButton;

        public ChallengeViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.challengeTitle);
            descriptionText = itemView.findViewById(R.id.challengeDescription);
            categoryText = itemView.findViewById(R.id.challengeCategory);
            pointsText = itemView.findViewById(R.id.challengePoints);
            completedText = itemView.findViewById(R.id.completedText);
            completeButton = itemView.findViewById(R.id.completeButton);
        }

        public void bind(Challenge challenge) {
            titleText.setText(challenge.getTitle());
            descriptionText.setText(challenge.getDescription());
            categoryText.setText(challenge.getCategory());
            pointsText.setText("+" + challenge.getPoints());

            if (challenge.isCompleted()) {
                completeButton.setVisibility(View.GONE);
                completedText.setVisibility(View.VISIBLE);
            } else {
                completeButton.setVisibility(View.VISIBLE);
                completedText.setVisibility(View.GONE);
                completeButton.setOnClickListener(v -> {
                    if (completeListener != null) {
                        completeListener.onChallengeComplete(challenge);
                    }
                });
            }
        }
    }
}

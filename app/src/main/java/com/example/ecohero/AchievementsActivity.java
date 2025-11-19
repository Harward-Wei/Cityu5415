package com.example.ecohero;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class AchievementsActivity extends AppCompatActivity {

    private ChallengeViewModel viewModel;
    private AppDatabase database;
    private RecyclerView achievementsRecyclerView;
    private AchievementAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievements);

        database = AppDatabase.getDatabase(this);

        initializeViews();
        setupViewModel();
        setupRecyclerView();
        observeData();
    }

    private void initializeViews() {
        achievementsRecyclerView = findViewById(R.id.achievementsRecyclerView);
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(ChallengeViewModel.class);
        viewModel.setDatabase(database);
    }

    private void setupRecyclerView() {
        adapter = new AchievementAdapter(new ArrayList<>());
        achievementsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        achievementsRecyclerView.setAdapter(adapter);
    }

    private void observeData() {
        viewModel.getAchievements().observe(this, achievements -> {
            if (achievements != null) {
                adapter.updateAchievements(achievements);
            }
        });
    }
}
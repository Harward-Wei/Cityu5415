package com.example.ecohero;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class StatsActivity extends AppCompatActivity {

    private ChallengeViewModel viewModel;
    private AppDatabase database;
    private TextView totalCarbonReduction, totalWaterSaved, totalEnergySaved;
    private TextView totalChallengesCompleted, completionRate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        database = AppDatabase.getDatabase(this);

        initializeViews();
        setupViewModel();
        observeData();
    }

    private void initializeViews() {
        totalCarbonReduction = findViewById(R.id.totalCarbonReduction);
        totalWaterSaved = findViewById(R.id.totalWaterSaved);
        totalEnergySaved = findViewById(R.id.totalEnergySaved);
        totalChallengesCompleted = findViewById(R.id.totalChallengesCompleted);
        completionRate = findViewById(R.id.completionRate);
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(ChallengeViewModel.class);
        viewModel.setDatabase(database);
    }

    private void observeData() {
        viewModel.getUser().observe(this, user -> {
            if (user != null) {
                updateStats(user);
            }
        });
    }

    private void updateStats(User user) {
        // 计算环保贡献（简化计算）
        int carbonReduction = user.getTotalPoints() * 2; // 每积分减少2g碳排放
        int waterSaved = user.getChallengesCompleted() * 50; // 每次挑战节约50L水
        int energySaved = user.getTotalPoints() * 5; // 每积分节约5Wh能源

        totalCarbonReduction.setText("减少碳排放: " + carbonReduction + "g");
        totalWaterSaved.setText("节约用水: " + waterSaved + "L");
        totalEnergySaved.setText("节约能源: " + energySaved + "Wh");

        totalChallengesCompleted.setText("总完成挑战: " + user.getChallengesCompleted());

        // 假设总共有18个挑战
        int totalChallenges = 18;
        int completionPercentage = (user.getChallengesCompleted() * 100) / totalChallenges;
        completionRate.setText("完成率: " + completionPercentage + "%");
    }
}

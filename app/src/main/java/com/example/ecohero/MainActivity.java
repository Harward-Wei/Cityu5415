package com.example.ecohero;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class MainActivity extends AppCompatActivity implements ChallengeAdapter.OnChallengeCompleteListener {

    private ChallengeViewModel viewModel;
    private AppDatabase database;
    private TextView userName, userLevel, totalPoints, completedChallenges;
    private RecyclerView challengesRecyclerView;
    private ChallengeAdapter adapter;
    private LottieAnimationView celebrationAnimation;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // 显示ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            getSupportActionBar().setTitle("Eco Hero");
        }
        database = AppDatabase.getDatabase(this);
        initializeViews();
        setupViewModel();
        setupRecyclerView();
        setupBottomNavigation();
        observeData();
    }
    // 添加菜单创建方法
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }
    // 添加菜单点击处理
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_achievements) {
            // 跳转到成就页面
            Intent intent = new Intent(this, AchievementsActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_stats) {
            // 跳转到统计页面
            Intent intent = new Intent(this, StatsActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void initializeViews() {
        userName = findViewById(R.id.userName);
        userLevel = findViewById(R.id.userLevel);
        totalPoints = findViewById(R.id.totalPoints);
        completedChallenges = findViewById(R.id.completedChallenges);
        challengesRecyclerView = findViewById(R.id.challengesRecyclerView);

        celebrationAnimation = findViewById(R.id.celebrationAnimation);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
    }
    private void setupBottomNavigation() {
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.navigation_home) {
                    // 已经在首页，不需要跳转
                    return true;
                } else if (itemId == R.id.navigation_achievements) {
                    // 跳转到成就页面
                    Intent achievementsIntent = new Intent(MainActivity.this, AchievementsActivity.class);
                    startActivity(achievementsIntent);
                    return true;
                } else if (itemId == R.id.navigation_stats) {
                    // 跳转到统计页面
                    Intent statsIntent = new Intent(MainActivity.this, StatsActivity.class);
                    startActivity(statsIntent);
                    return true;
                }
                return false;
            }
        });
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(ChallengeViewModel.class);
        // 设置数据库
        viewModel.setDatabase(database);
    }

    private void setupRecyclerView() {
        adapter = new ChallengeAdapter(null, this);
        challengesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        challengesRecyclerView.setAdapter(adapter);
    }

    private void observeData() {
        viewModel.getChallenges().observe(this, challenges -> {
            if (challenges != null) {
                adapter.updateChallenges(challenges);
            }
        });

        viewModel.getUser().observe(this, user -> {
            if (user != null) {
                updateUserInfo(user);
            }
        });
    }

    private void updateUserInfo(User user) {
        userName.setText(user.getName());
        userLevel.setText("等级: " + user.getLevel());
        totalPoints.setText(user.getTotalPoints() + " 积分");
        completedChallenges.setText("完成: " + user.getChallengesCompleted());
    }

    @Override
    public void onChallengeComplete(Challenge challenge) {
        viewModel.completeChallenge(challenge);

// 播放庆祝动画（新添加的代码）
        celebrationAnimation.setVisibility(View.VISIBLE);
        celebrationAnimation.playAnimation();

        // 3秒后隐藏动画
        new Handler().postDelayed(() -> {
            celebrationAnimation.setVisibility(View.GONE);
        }, 3000);
    }
}
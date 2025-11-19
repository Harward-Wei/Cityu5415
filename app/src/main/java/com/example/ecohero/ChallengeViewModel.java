package com.example.ecohero;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import android.app.Application;
import android.os.AsyncTask;
import java.util.ArrayList;
import java.util.List;

public class ChallengeViewModel extends ViewModel {
    private MutableLiveData<List<Challenge>> challengeList;
    private MutableLiveData<User> currentUser;
    private AppDatabase database;
    private MutableLiveData<List<Achievement>> achievementList;
    public ChallengeViewModel() {
        challengeList = new MutableLiveData<>();
        currentUser = new MutableLiveData<>();
        achievementList = new MutableLiveData<>(); // 新增
        initializeChallenges();
        // 注意：这里不能直接获取Context，我们需要在Activity中初始化数据库
        initializeAchievements();
    }

    // 新增方法：设置数据库（从Activity调用）
    public void setDatabase(AppDatabase db) {
        this.database = db;
        loadUserFromDatabase();
    }

    private void loadUserFromDatabase() {
        if (database != null) {
            new AsyncTask<Void, Void, UserEntity>() {
                @Override
                protected UserEntity doInBackground(Void... voids) {
                    UserEntity userEntity = database.userDao().getUser();
                    if (userEntity == null) {
                        // 第一次使用，创建默认用户
                        userEntity = new UserEntity("Eco Hero", 0, 1, 0);
                        database.userDao().insertUser(userEntity);
                    }
                    return userEntity;
                }

                @Override
                protected void onPostExecute(UserEntity userEntity) {
                    User user = new User(userEntity.name);
                    user.setTotalPoints(userEntity.totalPoints);
                    user.setLevel(userEntity.level);
                    user.setChallengesCompleted(userEntity.challengesCompleted);
                    currentUser.setValue(user);
                }
            }.execute();
        } else {
            // 如果没有数据库，使用默认用户
            currentUser.setValue(new User("Eco Hero"));
        }
    }

    private void saveUserToDatabase(User user) {
        if (database != null) {
            new AsyncTask<Void, Void, Void>() {
                @Override
                protected Void doInBackground(Void... voids) {
                    UserEntity userEntity = new UserEntity(
                            user.getName(),
                            user.getTotalPoints(),
                            user.getLevel(),
                            user.getChallengesCompleted()
                    );
                    database.userDao().insertUser(userEntity);
                    return null;
                }
            }.execute();
        }
    }

    // 修改completeChallenge方法
    public void completeChallenge(Challenge challenge) {
        List<Challenge> currentChallenges = challengeList.getValue();
        if (currentChallenges != null) {
            for (Challenge c : currentChallenges) {
                if (c.getId().equals(challenge.getId())) {
                    c.setCompleted(true);
                    break;
                }
            }
            challengeList.setValue(currentChallenges);

            User user = currentUser.getValue();
            if (user != null) {
                user.addPoints(challenge.getPoints());
                currentUser.setValue(user);
                saveUserToDatabase(user); // 保存到数据库
                checkAchievements(user, currentChallenges);
            }
        }
    }

    // 其他方法保持不变...
    private void initializeChallenges() {
        List<Challenge> challenges = new ArrayList<>();

        // 交通类挑战
        challenges.add(new Challenge("1", "步行代替开车", "今天选择步行或骑自行车出行", 10, "交通"));
        challenges.add(new Challenge("8", "公共交通", "使用公交或地铁出行", 18, "交通"));
        challenges.add(new Challenge("9", "拼车出行", "与他人共享车辆减少碳排放", 15, "交通"));

        // 节水类挑战
        challenges.add(new Challenge("2", "节约用水", "缩短洗澡时间5分钟", 15, "节水"));
        challenges.add(new Challenge("10", "修复漏水", "检查并修复家中漏水的水龙头", 25, "节水"));
        challenges.add(new Challenge("11", "雨水收集", "收集雨水用于浇灌植物", 20, "节水"));

        // 回收类挑战
        challenges.add(new Challenge("3", "垃圾分类", "正确分类今天的垃圾", 20, "回收"));
        challenges.add(new Challenge("7", "修复代替丢弃", "修复物品而不是直接丢弃", 30, "回收"));
        challenges.add(new Challenge("12", "捐赠旧物", "将不再需要的物品捐赠给需要的人", 22, "回收"));

        // 节能类挑战
        challenges.add(new Challenge("4", "关闭电源", "离开房间时关闭所有电器", 12, "节能"));
        challenges.add(new Challenge("13", "使用LED灯", "将传统灯泡更换为LED节能灯", 18, "节能"));
        challenges.add(new Challenge("14", "调低恒温器", "将恒温器调低1度节约能源", 16, "节能"));

        // 饮食类挑战
        challenges.add(new Challenge("5", "素食一餐", "选择素食减少碳足迹", 25, "饮食"));
        challenges.add(new Challenge("15", "本地食材", "购买本地生产的食材减少运输排放", 20, "饮食"));
        challenges.add(new Challenge("16", "减少食物浪费", "合理规划餐食避免浪费", 28, "饮食"));

        // 购物类挑战
        challenges.add(new Challenge("6", "使用环保袋", "购物时使用可重复利用的袋子", 8, "购物"));
        challenges.add(new Challenge("17", "无包装购物", "选择无包装或简约包装的商品", 15, "购物"));
        challenges.add(new Challenge("18", "支持环保品牌", "购买环保认证的产品", 12, "购物"));

        challengeList.setValue(challenges);
    }

    public LiveData<List<Challenge>> getChallenges() {
        return challengeList;
    }

    public LiveData<User> getUser() {
        return currentUser;
    }
    // 新增的成就相关方法
    private void initializeAchievements() {
        List<Achievement> achievements = new ArrayList<>();
        achievements.add(new Achievement("1", "环保新手", "完成第一个挑战"));
        achievements.add(new Achievement("2", "坚持不懈", "完成10个挑战"));
        achievements.add(new Achievement("3", "环保达人", "获得100积分"));
        achievements.add(new Achievement("4", "绿色英雄", "达到5级"));
        achievements.add(new Achievement("5", "交通先锋", "完成所有交通类挑战"));
        achievements.add(new Achievement("6", "节水专家", "完成所有节水类挑战"));
        achievements.add(new Achievement("7", "回收大师", "完成所有回收类挑战"));

        achievementList.setValue(achievements);
    }

    public void checkAchievements(User user, List<Challenge> challenges) {
        List<Achievement> achievements = achievementList.getValue();
        if (achievements == null) return;

        for (Achievement achievement : achievements) {
            switch (achievement.getId()) {
                case "1":
                    achievement.setUnlocked(user.getChallengesCompleted() >= 1);
                    break;
                case "2":
                    achievement.setUnlocked(user.getChallengesCompleted() >= 10);
                    break;
                case "3":
                    achievement.setUnlocked(user.getTotalPoints() >= 100);
                    break;
                case "4":
                    achievement.setUnlocked(user.getLevel() >= 5);
                    break;
                case "5":
                    achievement.setUnlocked(hasCompletedAllInCategory(challenges, "交通"));
                    break;
                case "6":
                    achievement.setUnlocked(hasCompletedAllInCategory(challenges, "节水"));
                    break;
                case "7":
                    achievement.setUnlocked(hasCompletedAllInCategory(challenges, "回收"));
                    break;
            }
        }

        achievementList.setValue(achievements);
    }

    private boolean hasCompletedAllInCategory(List<Challenge> challenges, String category) {
        for (Challenge challenge : challenges) {
            if (challenge.getCategory().equals(category) && !challenge.isCompleted()) {
                return false;
            }
        }
        return true;
    }

    public LiveData<List<Achievement>> getAchievements() {
        return achievementList;
    }
}
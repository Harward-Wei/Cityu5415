package com.example.ecohero;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "users")
public class UserEntity {
    @PrimaryKey
    public int id = 1; // 固定ID，因为我们只有一个用户

    public String name;
    public int totalPoints;
    public int level;
    public int challengesCompleted;

    // 必须有无参构造函数
    public UserEntity() {}

    public UserEntity(String name, int totalPoints, int level, int challengesCompleted) {
        this.name = name;
        this.totalPoints = totalPoints;
        this.level = level;
        this.challengesCompleted = challengesCompleted;
    }

    // Getters
    public String getName() { return name; }
    public int getTotalPoints() { return totalPoints; }
    public int getLevel() { return level; }
    public int getChallengesCompleted() { return challengesCompleted; }
}

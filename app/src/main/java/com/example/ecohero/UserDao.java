package com.example.ecohero;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.OnConflictStrategy;

@Dao
public interface UserDao {
    // 插入用户，如果冲突则替换
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertUser(UserEntity user);

    // 根据ID获取用户
    @Query("SELECT * FROM users WHERE id = 1")
    UserEntity getUser();

    // 更新用户
    @Update
    void updateUser(UserEntity user);

    // 获取用户积分
    @Query("SELECT totalPoints FROM users WHERE id = 1")
    int getUserPoints();
}

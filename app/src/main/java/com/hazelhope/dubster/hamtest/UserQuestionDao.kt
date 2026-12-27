package com.hazelhope.dubster.hamtest

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface UserQuestionDao {
    @Query("SELECT * FROM question_info WHERE pool = :pool ORDER BY score ASC")
    fun getAll(pool: String): List<UserQuestionInfo>

    @Query("SELECT * FROM question_info WHERE pool = :pool AND score < 0")
    fun getAmountOfScoresLessThanZero(pool: String): List<UserQuestionInfo>

    @Query("SELECT * FROM question_info WHERE id IN (:ids) AND pool = :pool")
    fun loadAllByIds(ids: List<String>, pool: String): List<UserQuestionInfo>

    @Query("UPDATE question_info SET score = :score, firstTime = 0, lastSeenAt = :poolSize WHERE id = :id AND pool = :pool")
    fun updateScore(id: String, score: Int, poolSize: Int, pool: String)

    @Query("UPDATE question_info SET score = :score, firstTime = 0 WHERE id = :id AND pool = :pool")
    fun updateScoreWithoutPoolSize(id: String, score: Int, pool: String)

    @Insert
    fun insertAll(vararg questionInfo: UserQuestionInfo)

    @Upsert
    fun upsertQuestion(questionInfo: UserQuestionInfo)

    @Delete
    fun delete(questionInfo: UserQuestionInfo)
}
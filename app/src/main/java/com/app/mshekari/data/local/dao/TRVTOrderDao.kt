package com.app.mshekari.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.app.mshekari.data.local.entity.TRVTOrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY dateMillis DESC")
    fun getAllOrders(): Flow<List<TRVTOrderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertOrder(order: TRVTOrderEntity)

    @androidx.room.Delete suspend fun deleteOrder(order: TRVTOrderEntity)
}

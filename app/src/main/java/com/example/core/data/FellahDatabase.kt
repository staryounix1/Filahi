package com.example.core.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ProfileEntity::class,
        FarmerDetailsEntity::class,
        BuyerDetailsEntity::class,
        RegionEntity::class,
        CategoryEntity::class,
        ProductEntity::class,
        OfferEntity::class,
        BuyRequestEntity::class,
        DealEntity::class,
        DealStatusHistoryEntity::class,
        RatingEntity::class,
        NotificationEntity::class,
        SavedFilterEntity::class,
        ReferencePriceEntity::class,
        ProductProposalEntity::class,
        ReportEntity::class,
        AnalyticsEventEntity::class,
        SyncQueueEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class FellahDatabase : RoomDatabase() {
    abstract fun dao(): FellahDao

    companion object {
        @Volatile
        private var INSTANCE: FellahDatabase? = null

        fun getInstance(context: Context): FellahDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FellahDatabase::class.java,
                    "fellah_market_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}

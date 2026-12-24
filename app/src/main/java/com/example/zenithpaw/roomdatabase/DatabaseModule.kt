package com.example.zenithpaw.roomdatabase

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.zenithpaw.roomdatabase.pet.PetDao
import com.example.zenithpaw.roomdatabase.shop.Shop
import com.example.zenithpaw.roomdatabase.shop.ShopDao
import com.example.zenithpaw.roomdatabase.shopitem.ShopItem
import com.example.zenithpaw.roomdatabase.shopitem.ShopItemDao
import com.example.zenithpaw.roomdatabase.task.TaskDao
import com.example.zenithpaw.roomdatabase.user.UserDao
import com.example.zenithpaw.roomdatabase.userinventoryitem.UserInventoryItemDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    /**
     * Provides a singleton instance of ZenithPawDatabase.
     */
    @Provides
    @Singleton
    fun provideZenithPawDatabase(
        @ApplicationContext context: Context,
        shopDaoProvider: Provider<ShopDao>,
        shopItemDaoProvider: Provider<ShopItemDao>
        ): ZenithPawDatabase {
        return Room.databaseBuilder(
            context,
            ZenithPawDatabase::class.java,
            "zenith_paw_database"
        )
            .fallbackToDestructiveMigration() // Early development with schema migrations; remove in production (Look into AutoMigrations for production)
            .addCallback(object: RoomDatabase.Callback(){
                // Callback function to insert default shops and shop items with initial creation of db
                override fun onCreate(db: SupportSQLiteDatabase){
                    super.onCreate(db)
                    CoroutineScope(Dispatchers.IO).launch {
                        // Insert default shops and shop items
                        shopDaoProvider.get().upsertShops(getInitialShops())
                        shopItemDaoProvider.get().upsertShopItems(getInitialShopItems())
                    }
                }
            })
            .build()
    }

    // DAO providers

    @Provides
    fun provideUserDao(database: ZenithPawDatabase): UserDao {
        return database.userDao
    }

    @Provides
    fun providePetDao(database: ZenithPawDatabase): PetDao {
        return database.petDao
    }

    @Provides
    fun provideTaskDao(database: ZenithPawDatabase): TaskDao {
        return database.taskDao
    }

    @Provides
    fun provideShopDao(database: ZenithPawDatabase): ShopDao {
        return database.shopDao
    }

    @Provides
    fun provideShopItemDao(database: ZenithPawDatabase): ShopItemDao {
        return database.shopItemDao
    }

    @Provides
    fun provideUserInventoryItemDao(database: ZenithPawDatabase): UserInventoryItemDao {
        return database.userInventoryItemDao
    }

    /**
     * Returns a list of default shops.
     */
    private fun getInitialShops(): List<Shop>{
        return listOf(
            Shop("Food Shop", "shop_id_1"),
            Shop("Charm Shop", "shop_id_2")
        )
    }
    /**
     * Returns a list of default shop items.
     */
    private fun getInitialShopItems(): List<ShopItem>{
        return listOf(
            ShopItem(
                "carrot",
                "",
                10,
                "A carrot with vitamin c",
                20,
                "carrot",
                "shop_id_1"
            ),
            ShopItem(
                "broccoli",
                "",
                10,
                "A broccoli",
                20,
                "broccoli",
                "shop_id_1"
            ),
            ShopItem(
                "pink_charm",
                "",
                10,
                "A Pink Charm",
                20,
                "pink_charm",
                "shop_id_2"
            )
        )
    }

}

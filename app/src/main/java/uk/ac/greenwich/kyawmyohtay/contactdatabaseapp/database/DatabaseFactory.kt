package uk.ac.greenwich.kyawmyohtay.contactdatabaseapp.database

import android.content.Context
import androidx.room.Room

object DatabaseFactory {
    
    private var database: AppDatabase? = null
    
    fun getDatabase(context: Context): AppDatabase {
        return database ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "contact_database"
            )
            .fallbackToDestructiveMigration()
            .build()
            database = instance
            instance
        }
    }
    
    fun getContactRepository(context: Context): ContactRepository {
        val db = getDatabase(context)
        return ContactRepository(db.contactDao())
    }
    
    fun closeDatabase() {
        database?.close()
        database = null
    }
}

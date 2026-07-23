package com.example.controlmedidores.di

import android.content.Context
import androidx.room.Room
import com.example.controlmedidores.data.AppDatabase
import com.example.controlmedidores.repository.MedicionRepository

object DatabaseProvider {

    private lateinit var database: AppDatabase

    fun provideDatabase(context: Context): AppDatabase {

        if (!::database.isInitialized) {

            database = Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "mediciones_database"
            ).build()

        }

        return database
    }


    fun provideRepository(context: Context): MedicionRepository {

        val dao = provideDatabase(context)
            .medicionDao()

        return MedicionRepository(dao)
    }
}
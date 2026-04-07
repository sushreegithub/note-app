package com.demo.notes.di

import android.content.Context
import androidx.room.Room
import com.demo.notes.data.repo.NoteRepositoryImpl
import com.demo.notes.data.room.AppDatabase
import com.demo.notes.data.room.NoteDao
import com.demo.notes.domain.repo.NoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "notes_db"
        ).build()
    }
    @Provides
    fun provideNoteDao(database: AppDatabase): NoteDao {
        return database.noteDao()
    }
    @Provides
    @Singleton
    fun provideRepository(
        dao: NoteDao
    ): NoteRepository {
        return NoteRepositoryImpl(dao)
    }
}
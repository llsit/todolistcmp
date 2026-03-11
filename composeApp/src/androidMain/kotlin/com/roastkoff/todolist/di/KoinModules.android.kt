package com.roastkoff.todolist.di

import com.roastkoff.todolist.data.createDataStore
import com.roastkoff.todolist.data.dataStoreFileName
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformModule = module {
    single {
        createDataStore {
            androidContext().filesDir.resolve(dataStoreFileName).absolutePath
        }
    }
}

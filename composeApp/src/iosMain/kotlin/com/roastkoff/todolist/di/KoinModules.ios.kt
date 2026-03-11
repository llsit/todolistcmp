package com.roastkoff.todolist.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.roastkoff.todolist.data.createDataStore
import com.roastkoff.todolist.data.dataStoreFileName
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
actual val platformModule = module {
    single<DataStore<Preferences>> {
        val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
            directory = NSDocumentDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = false,
            error = null
        )
        createDataStore { "${documentDirectory?.path}/$dataStoreFileName" }
    }
}

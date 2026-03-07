package com.roastkoff.todolist.di

import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformModule = module {
    // Or use Compiler Plugin DSL / Annotations if no custom logic needed
//    single<IosPlatformHelper>() bind PlatformHelper::class
//    single<IosDatabaseDriver>() bind DatabaseDriver::class
}
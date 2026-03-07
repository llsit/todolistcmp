package com.roastkoff.todolist.di

import com.roastkoff.todolist.Navigator
import com.roastkoff.todolist.RouteLogin
import com.roastkoff.todolist.routesModule
import org.koin.core.module.Module
import org.koin.dsl.module

val commonModule = module {
//    single<UserRepository>()
//    single<ApiClient>()
//    factory<GetUserUseCase>()
    single<Navigator>() {
        Navigator(startDestination = RouteLogin)
    }

    includes(routesModule)
}

expect val platformModule: Module
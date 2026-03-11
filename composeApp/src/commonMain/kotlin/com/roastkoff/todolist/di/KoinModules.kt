package com.roastkoff.todolist.di

import com.roastkoff.todolist.Navigator
import com.roastkoff.todolist.RouteLogin
import com.roastkoff.todolist.data.DataStoreTaskRepository
import com.roastkoff.todolist.data.TaskRepository
import com.roastkoff.todolist.domain.AddTaskUseCase
import com.roastkoff.todolist.domain.GetTasksUseCase
import com.roastkoff.todolist.routesModule
import com.roastkoff.todolist.viewmodel.AddTaskViewModel
import com.roastkoff.todolist.viewmodel.HomeViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.compose.viewmodel.dsl.viewModelOf

val commonModule = module {
    single<Navigator> {
        Navigator(startDestination = RouteLogin)
    }

    singleOf(::DataStoreTaskRepository) bind TaskRepository::class
    factoryOf(::AddTaskUseCase)
    factoryOf(::GetTasksUseCase)
    viewModelOf(::AddTaskViewModel)
    viewModelOf(::HomeViewModel)

    includes(routesModule)
}

expect val platformModule: Module

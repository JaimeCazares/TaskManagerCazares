package com.example.taskmanager

import androidx.lifecycle.*
import kotlinx.coroutines.launch

class TaskViewModel(private val dao: TaskDao) : ViewModel() {

    val allTasks: LiveData<List<Task>> = liveData {
        emit(dao.getAllTasks())
    }

    fun insert(task: Task) {
        viewModelScope.launch {
            dao.insert(task)
        }
    }

    fun delete(task: Task) {
        viewModelScope.launch {
            dao.delete(task)
        }
    }
}


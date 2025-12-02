package com.example.taskmanager

import androidx.lifecycle.*
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _allTasks = MutableLiveData<List<Task>>()
    val allTasks: LiveData<List<Task>> get() = _allTasks

    fun loadTasks() {
        viewModelScope.launch {
            _allTasks.value = repository.getAllTasks()
        }
    }

    fun insert(task: Task) {
        viewModelScope.launch {
            repository.insert(task)
            loadTasks()
        }
    }

    fun delete(task: Task) {
        viewModelScope.launch {
            repository.delete(task)
            loadTasks()
        }
    }
}

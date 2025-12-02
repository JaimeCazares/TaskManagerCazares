package com.example.taskmanager

class TaskRepository(private val dao: TaskDao) {

    suspend fun getAllTasks(): List<Task> {
        return dao.getAllTasks()
    }

    suspend fun insert(task: Task) {
        dao.insert(task)
    }

    suspend fun delete(task: Task) {
        dao.delete(task)
    }
}

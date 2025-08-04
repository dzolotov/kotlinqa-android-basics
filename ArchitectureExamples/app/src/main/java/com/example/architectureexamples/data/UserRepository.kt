package com.example.architectureexamples.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val avatar: String? = null
)

interface UserRepository {
    suspend fun getUsers(): List<User>
    suspend fun getUserById(id: Int): User?
    suspend fun addUser(user: User)
    suspend fun updateUser(user: User)
    suspend fun deleteUser(id: Int)
    fun getUsersFlow(): Flow<List<User>>
}

@Singleton
class UserRepositoryImpl @Inject constructor() : UserRepository {
    
    private val users = mutableListOf(
        User(1, "John Doe", "john@example.com"),
        User(2, "Jane Smith", "jane@example.com"),
        User(3, "Bob Johnson", "bob@example.com")
    )
    
    override suspend fun getUsers(): List<User> {
        delay(500) // Имитация сетевой задержки
        return users.toList()
    }
    
    override suspend fun getUserById(id: Int): User? {
        delay(300)
        return users.find { it.id == id }
    }
    
    override suspend fun addUser(user: User) {
        delay(300)
        users.add(user)
    }
    
    override suspend fun updateUser(user: User) {
        delay(300)
        val index = users.indexOfFirst { it.id == user.id }
        if (index != -1) {
            users[index] = user
        }
    }
    
    override suspend fun deleteUser(id: Int) {
        delay(300)
        users.removeAll { it.id == id }
    }
    
    override fun getUsersFlow(): Flow<List<User>> = flow {
        while (true) {
            emit(users.toList())
            delay(1000) // Обновление каждую секунду
        }
    }
}
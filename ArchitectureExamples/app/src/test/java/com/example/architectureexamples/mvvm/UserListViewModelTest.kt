package com.example.architectureexamples.mvvm

import app.cash.turbine.test
import com.example.architectureexamples.data.User
import com.example.architectureexamples.data.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.MockitoJUnitRunner
import androidx.arch.core.executor.testing.InstantTaskExecutorRule

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(MockitoJUnitRunner::class)
class UserListViewModelTest {
    
    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()
    
    @Mock
    private lateinit var userRepository: UserRepository
    
    private lateinit var viewModel: UserListViewModel
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }
    
    @Test
    fun `init should load users automatically`() = runTest {
        // Given
        val users = listOf(
            User(1, "John", "john@test.com"),
            User(2, "Jane", "jane@test.com")
        )
        `when`(userRepository.getUsers()).thenReturn(users)
        
        // When
        viewModel = UserListViewModel(userRepository)
        advanceUntilIdle()
        
        // Then
        viewModel.uiState.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertEquals(users, state.users)
            assertNull(state.error)
        }
    }
    
    @Test
    fun `loadUsers should update state with loading and users`() = runTest {
        // Given
        val users = listOf(User(1, "John", "john@test.com"))
        `when`(userRepository.getUsers()).thenReturn(users)
        viewModel = UserListViewModel(userRepository)
        
        // When
        viewModel.loadUsers()
        
        // Advance time to let coroutines complete
        advanceUntilIdle()
        
        // Then - Check final state
        val finalState = viewModel.uiState.value
        assertFalse(finalState.isLoading)
        assertEquals(users, finalState.users)
        assertNull(finalState.error)
    }
    
    @Test
    fun `loadUsers should handle errors`() = runTest {
        // Given
        val errorMessage = "Network error"
        `when`(userRepository.getUsers()).thenThrow(RuntimeException(errorMessage))
        viewModel = UserListViewModel(userRepository)
        advanceUntilIdle()
        
        // Then
        viewModel.uiState.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertEquals(errorMessage, state.error)
            assertTrue(state.users.isEmpty())
        }
    }
    
    @Test
    fun `onUserClicked should emit navigation event`() = runTest {
        // Given
        viewModel = UserListViewModel(userRepository)
        val user = User(1, "John", "john@test.com")
        
        // When & Then
        viewModel.navigateToDetail.test {
            viewModel.onUserClicked(user)
            assertEquals(user.id, awaitItem())
        }
    }
    
    @Test
    fun `clearError should remove error from state`() = runTest {
        // Given
        `when`(userRepository.getUsers()).thenThrow(RuntimeException("Error"))
        viewModel = UserListViewModel(userRepository)
        advanceUntilIdle()
        
        // When
        viewModel.clearError()
        
        // Then
        viewModel.uiState.test {
            val state = awaitItem()
            assertNull(state.error)
        }
    }
    
    @Test
    fun `onRefresh should reload users`() = runTest {
        // Given
        val initialUsers = listOf(User(1, "John", "john@test.com"))
        val refreshedUsers = listOf(
            User(1, "John", "john@test.com"),
            User(2, "Jane", "jane@test.com")
        )
        `when`(userRepository.getUsers())
            .thenReturn(initialUsers)
            .thenReturn(refreshedUsers)
        
        viewModel = UserListViewModel(userRepository)
        advanceUntilIdle()
        
        // When
        viewModel.onRefresh()
        advanceUntilIdle()
        
        // Then
        viewModel.uiState.test {
            val state = awaitItem()
            assertEquals(refreshedUsers, state.users)
        }
    }
}
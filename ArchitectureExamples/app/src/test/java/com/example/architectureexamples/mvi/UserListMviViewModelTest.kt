package com.example.architectureexamples.mvi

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
class UserListMviViewModelTest {
    
    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()
    
    @Mock
    private lateinit var userRepository: UserRepository
    
    private lateinit var viewModel: UserListMviViewModel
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
        viewModel = UserListMviViewModel(userRepository)
        advanceUntilIdle()
        
        // Then
        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isLoading)
            assertEquals(users, state.users)
            assertNull(state.error)
        }
    }
    
    @Test
    fun `LoadUsers intent should update state correctly`() = runTest {
        // Given
        val users = listOf(User(1, "John", "john@test.com"))
        `when`(userRepository.getUsers()).thenReturn(users)
        viewModel = UserListMviViewModel(userRepository)
        advanceUntilIdle() // Let initial load complete
        
        // When
        viewModel.handleIntent(UserListIntent.LoadUsers)
        advanceUntilIdle()
        
        // Then - Check final state
        val finalState = viewModel.state.value
        assertFalse(finalState.isLoading)
        assertEquals(users, finalState.users)
    }
    
    @Test
    fun `RefreshUsers intent should set refreshing state`() = runTest {
        // Given
        val users = listOf(User(1, "John", "john@test.com"))
        `when`(userRepository.getUsers()).thenReturn(users)
        viewModel = UserListMviViewModel(userRepository)
        advanceUntilIdle()
        
        // When
        viewModel.handleIntent(UserListIntent.RefreshUsers)
        
        // Then
        viewModel.state.test {
            skipItems(1) // Skip current state
            
            // Refreshing state
            val refreshingState = awaitItem()
            assertTrue(refreshingState.isRefreshing)
            assertFalse(refreshingState.isLoading)
            
            advanceUntilIdle()
            
            // Success state
            val successState = awaitItem()
            assertFalse(successState.isRefreshing)
            assertEquals(users, successState.users)
        }
        
        // Check effect
        viewModel.effect.test {
            val effect = awaitItem()
            assertTrue(effect is UserListEffect.ShowToast)
            assertEquals("Users refreshed", (effect as UserListEffect.ShowToast).message)
        }
    }
    
    @Test
    fun `SelectUser intent should emit navigation effect`() = runTest {
        // Given
        viewModel = UserListMviViewModel(userRepository)
        val user = User(1, "John", "john@test.com")
        
        // When & Then
        viewModel.effect.test {
            viewModel.handleIntent(UserListIntent.SelectUser(user))
            
            val effect = awaitItem()
            assertTrue(effect is UserListEffect.NavigateToDetail)
            assertEquals(user.id, (effect as UserListEffect.NavigateToDetail).userId)
        }
    }
    
    @Test
    fun `ClearError intent should remove error from state`() = runTest {
        // Given
        `when`(userRepository.getUsers()).thenThrow(RuntimeException("Error"))
        viewModel = UserListMviViewModel(userRepository)
        advanceUntilIdle()
        
        // When
        viewModel.handleIntent(UserListIntent.ClearError)
        
        // Then
        viewModel.state.test {
            val state = awaitItem()
            assertNull(state.error)
        }
    }
    
    @Test
    fun `error during refresh should update state correctly`() = runTest {
        // Given
        val errorMessage = "Network error"
        `when`(userRepository.getUsers()).thenThrow(RuntimeException(errorMessage))
        viewModel = UserListMviViewModel(userRepository)
        advanceUntilIdle()
        
        // When
        viewModel.handleIntent(UserListIntent.RefreshUsers)
        advanceUntilIdle()
        
        // Then
        viewModel.state.test {
            val state = awaitItem()
            assertFalse(state.isRefreshing)
            assertEquals(errorMessage, state.error)
        }
    }
}
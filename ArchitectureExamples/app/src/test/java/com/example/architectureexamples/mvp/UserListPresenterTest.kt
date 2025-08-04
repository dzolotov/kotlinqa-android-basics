package com.example.architectureexamples.mvp

import com.example.architectureexamples.data.User
import com.example.architectureexamples.data.UserRepository
import kotlinx.coroutines.test.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.any
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(MockitoJUnitRunner.Silent::class)
class UserListPresenterTest {
    
    @Mock
    private lateinit var view: UserListContract.View
    
    @Mock
    private lateinit var userRepository: UserRepository
    
    private lateinit var presenter: UserListPresenter
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        presenter = UserListPresenter(userRepository)
        presenter.attachView(view)
    }
    
    @Test
    fun `loadUsers should show loading and then show users`() = runTest {
        // Given
        val users = listOf(
            User(1, "John", "john@test.com"),
            User(2, "Jane", "jane@test.com")
        )
        `when`(userRepository.getUsers()).thenReturn(users)
        
        // When
        presenter.loadUsers()
        advanceUntilIdle()
        
        // Then
        val inOrder = inOrder(view)
        inOrder.verify(view).showLoading()
        inOrder.verify(view).hideLoading()
        inOrder.verify(view).showUsers(users)
    }
    
    @Test
    fun `loadUsers should show empty state when no users`() = runTest {
        // Given
        `when`(userRepository.getUsers()).thenReturn(emptyList())
        
        // When
        presenter.loadUsers()
        advanceUntilIdle()
        
        // Then
        val inOrder = inOrder(view)
        inOrder.verify(view).showLoading()
        inOrder.verify(view).hideLoading()
        inOrder.verify(view).showEmptyState()
    }
    
    @Test
    fun `loadUsers should show error on exception`() = runTest {
        // Given
        val errorMessage = "Network error"
        `when`(userRepository.getUsers()).thenThrow(RuntimeException(errorMessage))
        
        // When
        presenter.loadUsers()
        advanceUntilIdle()
        
        // Then
        val inOrder = inOrder(view)
        inOrder.verify(view).showLoading()
        inOrder.verify(view).hideLoading()
        inOrder.verify(view).showError(errorMessage)
    }
    
    @Test
    fun `onUserClicked should navigate to detail`() {
        // Given
        val user = User(1, "John", "john@test.com")
        
        // When
        presenter.onUserClicked(user)
        
        // Then
        verify(view).navigateToUserDetail(user.id)
    }
    
    @Test
    fun `onRefresh should reload users`() = runTest {
        // Given
        val users = listOf(User(1, "John", "john@test.com"))
        `when`(userRepository.getUsers()).thenReturn(users)
        
        // First load
        presenter.loadUsers()
        advanceUntilIdle()
        
        // When - refresh
        presenter.onRefresh()
        advanceUntilIdle()
        
        // Then
        verify(view, times(2)).showLoading() // Once for initial load, once for refresh
        verify(view, times(2)).hideLoading()
        verify(view, times(2)).showUsers(users)
    }
    
    @Test
    fun `detachView should prevent view calls`() = runTest {
        // Given
        val users = listOf(User(1, "John", "john@test.com"))
        `when`(userRepository.getUsers()).thenReturn(users)
        
        // When
        presenter.loadUsers()
        presenter.detachView() // Detach view immediately after starting load
        advanceUntilIdle()
        
        // Then
        verify(view).showLoading() // Should be called before detach
        verify(view, never()).showUsers(any()) // Should not be called after detach
        verify(view, never()).hideLoading() // Should not be called after detach
    }
}
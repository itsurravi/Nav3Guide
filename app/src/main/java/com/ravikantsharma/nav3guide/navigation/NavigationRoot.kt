package com.ravikantsharma.nav3guide.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.ravikantsharma.nav3guide.screens.TodoDetailScreen
import com.ravikantsharma.nav3guide.screens.TodoListScreen

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(Route.TodoList)
    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider{
            entry<Route.TodoList> {
                TodoListScreen(onTodoClick = {
                    backStack.add(Route.TodoDetail(it))
                })
            }
            entry<Route.TodoDetail> {
                TodoDetailScreen(
                    todo = it.todo,
                )
            }
        }
    )
}
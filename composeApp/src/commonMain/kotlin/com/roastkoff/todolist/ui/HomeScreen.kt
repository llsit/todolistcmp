package com.roastkoff.todolist.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.EaseInOutCubic
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Grid3x3
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roastkoff.todolist.model.Task
import com.roastkoff.todolist.ui.component.RoundCheckbox
import com.roastkoff.todolist.ui.component.TopBar
import com.roastkoff.todolist.ui.theme.BackgroundColor
import com.roastkoff.todolist.ui.theme.DarkNavy
import com.roastkoff.todolist.ui.theme.OverdueRed
import com.roastkoff.todolist.ui.theme.SubtleGray
import com.roastkoff.todolist.ui.theme.SurfaceColor
import com.roastkoff.todolist.viewmodel.HomeViewModel
import org.koin.compose.viewmodel.koinViewModel

enum class ViewMode { GRID, LIST }

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onClickAddTask: () -> Unit,
    onClickProfile: () -> Unit
) {
    var viewMode by remember { mutableStateOf(ViewMode.GRID) }
    val tasks by viewModel.tasks.collectAsState()

    Scaffold(
        containerColor = BackgroundColor,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onClickAddTask() },
                shape = CircleShape,
                containerColor = DarkNavy,
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 6.dp,
                    pressedElevation = 10.dp
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add task",
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .safeDrawingPadding()
        ) {
            Spacer(Modifier.height(16.dp))

            TopBar(
                onToggleView = {
                    viewMode = if (viewMode == ViewMode.GRID) ViewMode.LIST else ViewMode.GRID
                },
                isGrid = true,
                onClickProfile = onClickProfile
            )

            Spacer(Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Due Tasks",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1A1A1A)
                )
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(DarkNavy)
                        .clickable {
                            viewMode =
                                if (viewMode == ViewMode.GRID) ViewMode.LIST else ViewMode.GRID
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (viewMode == ViewMode.GRID) Icons.Default.Grid3x3 else Icons.Default.Menu,
                        contentDescription = "Switch to list",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            AnimatedContent(
                targetState = viewMode,
                transitionSpec = {
                    if (targetState == ViewMode.LIST) {
                        slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(300, easing = EaseInOutCubic)
                        ) + fadeIn(tween(300)) togetherWith
                                slideOutHorizontally(
                                    targetOffsetX = { -it },
                                    animationSpec = tween(300, easing = EaseInOutCubic)
                                ) + fadeOut(tween(150))
                    } else {
                        slideInHorizontally(
                            initialOffsetX = { -it },
                            animationSpec = tween(300, easing = EaseInOutCubic)
                        ) + fadeIn(tween(300)) togetherWith
                                slideOutHorizontally(
                                    targetOffsetX = { it },
                                    animationSpec = tween(300, easing = EaseInOutCubic)
                                ) + fadeOut(tween(150))
                    }
                },
                modifier = Modifier.fillMaxSize(),
                label = "viewModeTransition"
            ) { mode ->
                when (mode) {
                    ViewMode.GRID -> LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(tasks) { task ->
                            GridTaskCard(task = task, onCheck = { viewModel.toggleTask(task.id) })
                        }
                    }

                    ViewMode.LIST -> LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(tasks) { task ->
                            ListTaskCard(task = task, onCheck = { viewModel.toggleTask(task.id) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GridTaskCard(task: Task, onCheck: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.9f),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(text = task.emoji, fontSize = 26.sp)
                    RoundCheckbox(checked = task.isChecked, onCheckedChange = { onCheck() })
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    text = task.title,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1A1A1A),
                    lineHeight = 18.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.alpha(if (task.isChecked) 0.4f else 1f)
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = task.dueLabel,
                    fontSize = 11.5.sp,
                    color = if (task.isOverdue) OverdueRed else SubtleGray,
                    fontWeight = if (task.isOverdue) FontWeight.Medium else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun ListTaskCard(task: Task, onCheck: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = task.emoji, fontSize = 24.sp)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1A1A1A),
                    lineHeight = 19.sp,
                    modifier = Modifier.alpha(if (task.isChecked) 0.4f else 1f)
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = task.dueLabel,
                    fontSize = 12.sp,
                    color = if (task.isOverdue) OverdueRed else SubtleGray,
                    fontWeight = if (task.isOverdue) FontWeight.Medium else FontWeight.Normal
                )
            }
            Spacer(Modifier.width(12.dp))
            RoundCheckbox(checked = task.isChecked, onCheckedChange = { onCheck() })
        }
    }
}

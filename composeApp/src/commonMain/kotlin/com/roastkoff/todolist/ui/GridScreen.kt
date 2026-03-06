package com.roastkoff.todolist.ui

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roastkoff.todolist.ui.component.BottomBar
import com.roastkoff.todolist.ui.component.RoundCheckbox
import com.roastkoff.todolist.ui.component.TopBar
import com.roastkoff.todolist.ui.theme.BackgroundColor
import com.roastkoff.todolist.ui.theme.DarkNavy
import com.roastkoff.todolist.ui.theme.OverdueRed
import com.roastkoff.todolist.ui.theme.SubtleGray
import com.roastkoff.todolist.ui.theme.SurfaceColor

data class Task(
    val id: Int,
    val title: String,
    val emoji: String,
    val dueLabel: String,
    val isOverdue: Boolean = false,
    var isChecked: Boolean = false
)

enum class ViewMode { GRID, LIST }

@Composable
fun GridScreen(
    tasks: List<Task>,
    onToggleView: () -> Unit,
    onCheckTask: (Int) -> Unit,
    onClickAddTask: () -> Unit,
    onClickProfile: () -> Unit
) {
    Scaffold(
        containerColor = BackgroundColor,
        bottomBar = {
            BottomBar(
                activeGrid = true,
                onToggleView = onToggleView,
                onClickAddTask = onClickAddTask
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            TopBar(onToggleView = onToggleView, isGrid = true, onClickProfile = onClickProfile)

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
                        .clickable { onToggleView() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Switch to list",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(tasks) { task ->
                    GridTaskCard(task = task, onCheck = { onCheckTask(task.id) })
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

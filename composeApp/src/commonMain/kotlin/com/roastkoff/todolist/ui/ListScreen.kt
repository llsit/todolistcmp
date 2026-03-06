package com.roastkoff.todolist.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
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

@Composable
fun ListScreen(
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
                activeGrid = false,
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

            TopBar(onToggleView = onToggleView, isGrid = false, onClickProfile = onClickProfile)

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
                        imageVector = Icons.Default.GridView,
                        contentDescription = "Switch to grid",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(tasks) { task ->
                    ListTaskCard(task = task, onCheck = { onCheckTask(task.id) })
                }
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
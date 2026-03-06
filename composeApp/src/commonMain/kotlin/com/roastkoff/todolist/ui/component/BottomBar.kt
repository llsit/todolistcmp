package com.roastkoff.todolist.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.roastkoff.todolist.ui.theme.DarkNavy
import com.roastkoff.todolist.ui.theme.SubtleGray
import com.roastkoff.todolist.ui.theme.SurfaceColor

@Composable
fun BottomBar(activeGrid: Boolean, onToggleView: () -> Unit, onClickAddTask: () -> Unit) {
    Surface(
        color = SurfaceColor,
        shadowElevation = 8.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(76.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { if (!activeGrid) onToggleView() }) {
                    Icon(
                        imageVector = Icons.Default.GridView,
                        contentDescription = "Grid",
                        tint = if (activeGrid) DarkNavy else SubtleGray,
                        modifier = Modifier.size(24.dp)
                    )
                }

                IconButton(onClick = { onClickAddTask() }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add task",
                        tint = if (activeGrid) DarkNavy else SubtleGray,
                        modifier = Modifier.size(24.dp)
                    )
                }

                IconButton(onClick = { if (activeGrid) onToggleView() }) {
                    Icon(
                        imageVector = Icons.Outlined.CalendarMonth,
                        contentDescription = "List / Calendar",
                        tint = if (!activeGrid) DarkNavy else SubtleGray,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}
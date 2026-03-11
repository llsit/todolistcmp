package com.roastkoff.todolist.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roastkoff.todolist.model.TaskCategory
import com.roastkoff.todolist.ui.theme.*
import com.roastkoff.todolist.viewmodel.AddTaskUiEvent
import com.roastkoff.todolist.viewmodel.AddTaskViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

val mockCategories = listOf(
    TaskCategory("✈️", "Travel"),
    TaskCategory("📚", "Reading"),
    TaskCategory("🛒", "Errands"),
    TaskCategory("💼", "Work"),
    TaskCategory("🏃", "Health"),
    TaskCategory("🎉", "Social"),
    TaskCategory("🏠", "Home"),
    TaskCategory("💰", "Finance"),
)

const val mockNewTaskSuggestion = "Plan Japan trip & book tickets"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    viewModel: AddTaskViewModel = koinViewModel(),
    onBack: () -> Unit = {}
) {
    var title by remember { mutableStateOf(mockNewTaskSuggestion) }
    var notes by remember { mutableStateOf("") }
    var selectedCat by remember { mutableStateOf(mockCategories[0]) }
    var dueDate by remember { mutableStateOf("Mar 10, 2026") }
    var priority by remember { mutableStateOf("Medium") }
    var titleError by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collectLatest { event ->
            when (event) {
                is AddTaskUiEvent.Success -> {
                    snackbarHostState.showSnackbar("Added Task Successfully")
                    onBack()
                }
                is AddTaskUiEvent.Error -> {
                    snackbarHostState.showSnackbar(event.message)
                }
            }
        }
    }

    val priorities = listOf("Low", "Medium", "High")
    val priorityColors = mapOf(
        "Low" to Green,
        "Medium" to Color(0xFFF5A623),
        "High" to Overdue
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "New Task",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    TextButton(onClick = {
                        if (title.isBlank()) {
                            titleError = true
                        } else {
                            viewModel.addTask(title, selectedCat.emoji, dueDate)
                        }
                    }) {
                        Text(
                            text = "Save",
                            color = Navy,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Surface
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .safeDrawingPadding(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            AddTaskCard(label = "Task Title") {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it; titleError = false },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            "What needs to be done?",
                            color = TextHint,
                            fontSize = 14.sp
                        )
                    },
                    isError = titleError,
                    singleLine = false,
                    maxLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = addFieldColors(),
                    textStyle = TextStyle(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextPrimary
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                AnimatedVisibility(visible = titleError) {
                    Text(
                        "Title can't be empty",
                        fontSize = 11.sp,
                        color = Overdue,
                        modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                    )
                }
            }

            AddTaskCard(label = "Category") {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(mockCategories) { cat ->
                        val selected = cat == selectedCat
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (selected) Navy else Background)
                                .border(
                                    1.dp,
                                    if (selected) Navy else DividerLine,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { selectedCat = cat }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(cat.emoji, fontSize = 16.sp)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = cat.label,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (selected) Color.White else TextPrimary
                                )
                            }
                        }
                    }
                }
            }

            AddTaskCard(label = "Priority") {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    priorities.forEach { p ->
                        val selected = p == priority
                        val pColor = priorityColors[p] ?: Navy
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (selected) pColor.copy(alpha = 0.12f) else Background)
                                .border(
                                    1.5.dp,
                                    if (selected) pColor else DividerLine,
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable { priority = p }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = p,
                                fontSize = 13.sp,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                color = if (selected) pColor else Subtle
                            )
                        }
                    }
                }
            }

            AddTaskCard(label = "Due Date") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Background)
                        .border(1.dp, DividerLine, RoundedCornerShape(12.dp))
                        .clickable { /* open date picker */ }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.CalendarMonth,
                        contentDescription = null,
                        tint = Navy,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = dueDate,
                        fontSize = 14.sp,
                        color = TextPrimary,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = Subtle,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            AddTaskCard(label = "Notes (optional)") {
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),
                    placeholder = {
                        Text(
                            "Add any extra details…",
                            color = TextHint,
                            fontSize = 14.sp
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = addFieldColors(),
                    textStyle = TextStyle(fontSize = 14.sp, color = TextPrimary),
                    maxLines = 5
                )
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    if (title.isBlank()) {
                        titleError = true
                    } else {
                        viewModel.addTask(title, selectedCat.emoji, dueDate)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Navy)
            ) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Add Task",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun AddTaskCard(label: String, content: @Composable ColumnScope.() -> Unit) {
    Column {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Subtle,
            letterSpacing = 0.6.sp,
            modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Surface),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) { content() }
        }
    }
}

@Composable
private fun addFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Navy,
    unfocusedBorderColor = DividerLine,
    focusedLabelColor = Navy,
    unfocusedLabelColor = Subtle,
    errorBorderColor = Overdue,
    cursorColor = Navy
)

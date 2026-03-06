package com.roastkoff.todolist.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roastkoff.todolist.ui.theme.Background
import com.roastkoff.todolist.ui.theme.DividerLine
import com.roastkoff.todolist.ui.theme.Navy
import com.roastkoff.todolist.ui.theme.NavyLight
import com.roastkoff.todolist.ui.theme.Overdue
import com.roastkoff.todolist.ui.theme.Subtle
import com.roastkoff.todolist.ui.theme.Surface
import com.roastkoff.todolist.ui.theme.TextHint
import com.roastkoff.todolist.ui.theme.TextPrimary


object MockAuth {
    const val email = "sarah@example.com"
    const val password = "secret123"
}

/** Profile mock user */
data class UserProfile(
    val name: String,
    val email: String,
    val avatarInitials: String,
    val joinDate: String,
    val totalTasks: Int,
    val completedTasks: Int,
    val overdueTasks: Int,
    val bio: String,
    val tags: List<String>
)

val mockUser = UserProfile(
    name = "Sarah Kim",
    email = "sarah@example.com",
    avatarInitials = "SK",
    joinDate = "Member since Jan 2024",
    totalTasks = 24,
    completedTasks = 17,
    overdueTasks = 3,
    bio = "Organising my chaotic life, one task at a time ✨",
    tags = listOf("Travel", "Books", "Work", "Health", "Shopping")
)

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPass by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passError by remember { mutableStateOf(false) }
    var shakeAnim by remember { mutableStateOf(false) }

    val shakeOffset by animateFloatAsState(
        targetValue = if (shakeAnim) 12f else 0f,
        animationSpec = spring(dampingRatio = 0.2f, stiffness = 800f),
        finishedListener = { shakeAnim = false },
        label = "shake"
    )

    fun tryLogin() {
        emailError = email.trim() != MockAuth.email
        passError = password != MockAuth.password
        if (emailError || passError) {
            shakeAnim = true
        } else {
            onLoginSuccess()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        // ── Decorative top blob ──
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .align(Alignment.TopCenter)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Navy, NavyLight, Background),
                    ),
                    shape = RoundedCornerShape(bottomStart = 48.dp, bottomEnd = 48.dp)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(72.dp))

            // App icon
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White.copy(alpha = 0.15f))
                    .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("✅", fontSize = 34.sp)
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = "DoIt",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                letterSpacing = 1.sp
            )
            Text(
                text = "Stay focused. Get things done.",
                fontSize = 13.sp,
                color = Color.White.copy(alpha = 0.7f)
            )

            Spacer(Modifier.height(48.dp))

            // ── Card ──
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(x = shakeOffset.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Surface),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {

                    Text(
                        text = "Welcome back 👋",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "Sign in to continue",
                        fontSize = 13.sp,
                        color = Subtle,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(Modifier.height(24.dp))

                    // Email field
                    StyledTextField(
                        value = email,
                        onValueChange = { email = it; emailError = false },
                        placeholder = "Email address",
                        leadingIcon = Icons.Outlined.Email,
                        isError = emailError,
                        errorMsg = "Wrong email — try ${MockAuth.email}",
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    )

                    Spacer(Modifier.height(14.dp))

                    // Password field
                    StyledTextField(
                        value = password,
                        onValueChange = { password = it; passError = false },
                        placeholder = "Password",
                        leadingIcon = Icons.Outlined.Lock,
                        isError = passError,
                        errorMsg = "Wrong password",
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done,
                        visualTransform = if (showPass) VisualTransformation.None
                        else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { showPass = !showPass }) {
                                Icon(
                                    imageVector = if (showPass) Icons.Outlined.Visibility
                                    else Icons.Outlined.VisibilityOff,
                                    contentDescription = null,
                                    tint = Subtle,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Forgot password?",
                        fontSize = 12.sp,
                        color = Navy,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .align(Alignment.End)
                            .clickable { }
                    )

                    Spacer(Modifier.height(24.dp))

                    // Sign in button
                    Button(
                        onClick = { tryLogin() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Navy)
                    ) {
                        Text(
                            text = "Sign In",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    // Divider
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Divider(modifier = Modifier.weight(1f), color = DividerLine)
                        Text("  or  ", fontSize = 12.sp, color = Subtle)
                        Divider(modifier = Modifier.weight(1f), color = DividerLine)
                    }

                    Spacer(Modifier.height(16.dp))

                    // Google sign in
                    OutlinedButton(
                        onClick = { onLoginSuccess() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, DividerLine)
                    ) {
                        Text("🌐", fontSize = 18.sp)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Continue with Google",
                            fontSize = 14.sp,
                            color = TextPrimary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Sign up link
            Row {
                Text("Don't have an account? ", fontSize = 13.sp, color = Subtle)
                Text(
                    text = "Sign up",
                    fontSize = 13.sp,
                    color = Navy,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable { }
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector,
    isError: Boolean = false,
    errorMsg: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    visualTransform: VisualTransformation = VisualTransformation.None,
    trailingIcon: (@Composable () -> Unit)? = null
) {
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            placeholder = { Text(placeholder, color = TextHint, fontSize = 14.sp) },
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = if (isError) Overdue else Subtle,
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = trailingIcon,
            isError = isError,
            singleLine = true,
            visualTransformation = visualTransform,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Navy,
                unfocusedBorderColor = DividerLine,
                errorBorderColor = Overdue,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = Navy,
            ),
            textStyle = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Normal)
        )
        AnimatedVisibility(visible = isError && errorMsg.isNotEmpty()) {
            Text(
                text = errorMsg,
                fontSize = 11.sp,
                color = Overdue,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }
    }
}
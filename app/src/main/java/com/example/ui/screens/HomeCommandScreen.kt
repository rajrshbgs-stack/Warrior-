package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.AwardSystem
import com.example.data.model.DailyTask
import com.example.data.model.Subject
import com.example.ui.components.AddTaskDialog
import com.example.ui.components.AwardsVaultDialog
import com.example.ui.components.CyberGlassCard
import com.example.ui.components.SubjectTagChip
import com.example.ui.components.signOutCommandCenter
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberPanel
import com.example.ui.theme.CyberPanelElevated
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.PlasmaBlue
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.CommandCenterViewModel
import com.example.ui.viewmodel.DataState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeCommandScreen(
    viewModel: CommandCenterViewModel,
    onNavigateToPlanner: () -> Unit,
    onNavigateToNotes: () -> Unit,
    onNavigateToTests: () -> Unit,
    onNavigateToAiLab: () -> Unit
) {
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val tasksState by viewModel.tasksState.collectAsStateWithLifecycle()
    val countdown by viewModel.countdown.collectAsStateWithLifecycle()
    val quote by viewModel.currentQuote.collectAsStateWithLifecycle()

    val profile = (profileState as? DataState.Success)?.data
    val allTasks = (tasksState as? DataState.Success)?.data ?: emptyList()

    var selectedSubjectFilter by remember { mutableStateOf<Subject?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showAwardsDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    val homePinnedTasks = remember(allTasks, selectedSubjectFilter) {
        allTasks.filter { task ->
            task.pinnedToHome && (selectedSubjectFilter == null || task.subject == selectedSubjectFilter?.name)
        }
    }

    val pulse by rememberInfiniteTransition(label = "hud_pulse").animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "alpha"
    )

    val xp = profile?.xp ?: 100
    val streak = profile?.streakDays ?: 1
    val rank = AwardSystem.rankForXp(xp)
    val rankProgress by animateFloatAsState(
        targetValue = ((xp - rank.minXp).toFloat() / (rank.nextXp - rank.minXp).coerceAtLeast(1)).coerceIn(0.05f, 1f),
        animationSpec = tween(600, easing = FastOutSlowInEasing),
        label = "xp_progress"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header HUD
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .border(1.dp, ElectricCyan.copy(alpha = 0.5f), RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_command_hero),
                    contentDescription = "Command Center Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .matchParentSize()
                        .alpha(0.38f)
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(CyberPanel.copy(alpha = 0.65f), DeepSpaceNavy.copy(alpha = 0.92f))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "COMMANDER • ${profile?.stream ?: "PCM"} STREAM",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricCyan
                            )
                            Text(
                                text = profile?.commanderName ?: "Ravish Yadav",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = { showAwardsDialog = true },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("awards_vault_button")
                            ) {
                                Icon(Icons.Filled.EmojiEvents, contentDescription = "Awards Vault", tint = AmberGold)
                            }
                            IconButton(
                                onClick = { signOutCommandCenter(credentialManager, scope) },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("sign_out_button")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Sign Out", tint = TextSecondary)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Stream selector pill row
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("PCM" to "Core PCM", "PCM_CS" to "PCM + CS", "PCM_PE" to "PCM + PE").forEach { (code, label) ->
                            val selected = (profile?.stream ?: "PCM") == code
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (selected) ElectricCyan.copy(alpha = 0.22f) else CyberPanel)
                                    .border(
                                        1.dp,
                                        if (selected) ElectricCyan else CyberBorder,
                                        RoundedCornerShape(10.dp)
                                    )
                                    .clickable { viewModel.updateStream(code) }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) ElectricCyan else TextSecondary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Live JEE 2028 Countdown Telemetry
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(DeepSpaceNavy.copy(alpha = 0.85f))
                            .border(1.dp, ElectricCyan.copy(alpha = pulse * 0.7f), RoundedCornerShape(16.dp))
                            .padding(14.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("JEE MAIN 2028 COUNTDOWN", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                                Text("ADV: ${countdown.daysToAdvanced} DAYS", style = MaterialTheme.typography.labelMedium, color = NeonViolet)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                CountdownUnit(countdown.daysToMains.toString(), "DAYS", ElectricCyan)
                                CountdownUnit(countdown.hours.toString().padStart(2, '0'), "HRS", PlasmaBlue)
                                CountdownUnit(countdown.minutes.toString().padStart(2, '0'), "MIN", PlasmaBlue)
                                CountdownUnit(countdown.seconds.toString().padStart(2, '0'), "SEC", AmberGold)
                            }
                        }
                    }
                }
            }
        }

        // XP, Rank & Streak Award Bar
        item {
            CyberGlassCard(glowColor = AmberGold, onClick = { showAwardsDialog = true }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${rank.callsign} • ${rank.title}", style = MaterialTheme.typography.titleMedium, color = AmberGold)
                        Text("$xp / ${rank.nextXp} XP  •  Tap to view badges", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                    }
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(AmberGold.copy(alpha = 0.16f))
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.LocalFireDepartment, contentDescription = "Streak", tint = AmberGold, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${streak}d Streak", style = MaterialTheme.typography.labelLarge, color = AmberGold)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { rankProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape),
                    color = AmberGold,
                    trackColor = DeepSpaceNavy
                )
            }
        }

        // Daily Motivational Quote Card
        item {
            CyberGlassCard(glowColor = NeonViolet) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.FormatQuote, contentDescription = null, tint = NeonViolet)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("DAILY MOTIVATION • ${quote.tag}", style = MaterialTheme.typography.labelMedium, color = NeonViolet)
                    }
                    IconButton(
                        onClick = { viewModel.nextQuote() },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = "Next quote", tint = ElectricCyan)
                    }
                }
                Text(
                    text = "\"${quote.text}\"",
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = quote.hinglishPunchline,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ElectricCyan
                )
            }
        }

        // Home-Pinned Daily PCM To-Do Section
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("HOME PCM TO-DO", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Text("Pinned Daily Missions", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                }
                Button(
                    onClick = { showAddDialog = true },
                    modifier = Modifier.testTag("home_add_task_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = DeepSpaceNavy)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Add To-Do", fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedSubjectFilter == null,
                    onClick = { selectedSubjectFilter = null },
                    label = { Text("All PCM") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = PlasmaBlue.copy(alpha = 0.25f),
                        selectedLabelColor = ElectricCyan
                    )
                )
                Subject.entries.forEach { subj ->
                    FilterChip(
                        selected = selectedSubjectFilter == subj,
                        onClick = { selectedSubjectFilter = if (selectedSubjectFilter == subj) null else subj },
                        label = { Text(subj.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = subjectAccentColor(subj).copy(alpha = 0.25f),
                            selectedLabelColor = subjectAccentColor(subj)
                        )
                    )
                }
            }
        }

        if (homePinnedTasks.isEmpty()) {
            item {
                CyberGlassCard(glowColor = CyberBorder) {
                    Text(
                        text = "No pinned tasks for this filter yet.",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tap '+ Add To-Do' or pin any mission from your Daily Planner to keep it front-and-center here.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }
        } else {
            items(homePinnedTasks, key = { it.id }) { task ->
                HomeTaskCard(
                    task = task,
                    onToggleComplete = { viewModel.toggleTaskCompleted(task) },
                    onTogglePin = { viewModel.togglePinToHome(task) }
                )
            }
        }

        // Quick Launch Command Modules
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text("COMMAND MODULES", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickModuleCard(
                    title = "Tests",
                    subtitle = "Board • Mains • Adv",
                    icon = Icons.Filled.Quiz,
                    accent = AmberGold,
                    onClick = onNavigateToTests,
                    modifier = Modifier.weight(1f)
                )
                QuickModuleCard(
                    title = "11+12 Notes",
                    subtitle = "Animated + Hinglish",
                    icon = Icons.Filled.MenuBook,
                    accent = EmeraldGlow,
                    onClick = onNavigateToNotes,
                    modifier = Modifier.weight(1f)
                )
                QuickModuleCard(
                    title = "AI Lab",
                    subtitle = "Photo + Deep Think",
                    icon = Icons.Filled.AutoAwesome,
                    accent = NeonViolet,
                    onClick = onNavigateToAiLab,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { title, subject, classLevel, chapter, priority, duration, pinned ->
                viewModel.addTask(title, subject, classLevel, chapter, priority, duration, pinned)
                showAddDialog = false
            }
        )
    }

    if (showAwardsDialog) {
        AwardsVaultDialog(
            xp = xp,
            streakDays = streak,
            unlockedBadgeIds = profile?.unlockedBadges ?: listOf("cadet_init"),
            onDismiss = { showAwardsDialog = false }
        )
    }
}

@Composable
private fun CountdownUnit(value: String, label: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(CyberPanel)
            .border(1.dp, color.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold
            ),
            color = color
        )
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}

@Composable
private fun HomeTaskCard(
    task: DailyTask,
    onToggleComplete: () -> Unit,
    onTogglePin: () -> Unit
) {
    val subj = Subject.fromRaw(task.subject)
    val accent = subjectAccentColor(subj)
    CyberGlassCard(glowColor = if (task.completed) EmeraldGlow else accent) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onToggleComplete,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("toggle_task_${task.id}")
            ) {
                Icon(
                    imageVector = if (task.completed) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                    contentDescription = if (task.completed) "Mark incomplete" else "Mark complete",
                    tint = if (task.completed) EmeraldGlow else accent
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SubjectTagChip(subj)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "+${task.xpReward} XP • ${task.durationMinutes}m",
                        style = MaterialTheme.typography.labelMedium,
                        color = AmberGold
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None
                    ),
                    color = if (task.completed) TextMuted else TextPrimary
                )
                if (task.chapterName.isNotBlank()) {
                    Text(task.chapterName, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }
            IconButton(
                onClick = onTogglePin,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.PushPin,
                    contentDescription = "Unpin from Home",
                    tint = ElectricCyan
                )
            }
        }
    }
}

@Composable
private fun QuickModuleCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(CyberPanel)
            .border(1.dp, accent.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        Text(subtitle, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}

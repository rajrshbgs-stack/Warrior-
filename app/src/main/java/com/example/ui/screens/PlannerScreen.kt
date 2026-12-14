package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ClassLevel
import com.example.data.model.DailyTask
import com.example.data.model.Subject
import com.example.ui.components.AddTaskDialog
import com.example.ui.components.CyberGlassCard
import com.example.ui.components.SubjectTagChip
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.CommandCenterViewModel
import com.example.ui.viewmodel.DataState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlannerScreen(viewModel: CommandCenterViewModel) {
    val tasksState by viewModel.tasksState.collectAsStateWithLifecycle()
    val isGeneratingAiPlan by viewModel.isGeneratingAiPlan.collectAsStateWithLifecycle()

    val tasks = (tasksState as? DataState.Success)?.data ?: emptyList()
    var subjectFilter by remember { mutableStateOf<Subject?>(null) }
    var classFilter by remember { mutableStateOf<ClassLevel?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    val filtered = remember(tasks, subjectFilter, classFilter) {
        tasks.filter { task ->
            (subjectFilter == null || task.subject == subjectFilter?.name) &&
                (classFilter == null || task.classLevel == classFilter?.name)
        }
    }
    val completedCount = tasks.count { it.completed }
    val completionRatio = if (tasks.isEmpty()) 0f else completedCount.toFloat() / tasks.size

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("DAILY TRACK PLANNER", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
            Text("Ravish's PCM Execution Grid", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(10.dp))

            CyberGlassCard(glowColor = ElectricCyan) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Today's Completion: $completedCount / ${tasks.size}",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = "${(completionRatio * 100).toInt()}%",
                        style = MaterialTheme.typography.titleMedium,
                        color = EmeraldGlow
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { completionRatio },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(CircleShape),
                    color = ElectricCyan,
                    trackColor = DeepSpaceNavy
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { showAddDialog = true },
                        modifier = Modifier.weight(1f).testTag("planner_add_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = DeepSpaceNavy)
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("New Mission", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = { viewModel.generateAiDailyPlan() },
                        enabled = !isGeneratingAiPlan,
                        modifier = Modifier.weight(1f).testTag("planner_ai_generate_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        if (isGeneratingAiPlan) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = NeonViolet)
                        } else {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = NeonViolet, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("AI Plan", color = TextPrimary)
                    }
                }
            }
        }

        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = subjectFilter == null,
                    onClick = { subjectFilter = null },
                    label = { Text("All PCM") }
                )
                Subject.entries.forEach { subj ->
                    FilterChip(
                        selected = subjectFilter == subj,
                        onClick = { subjectFilter = if (subjectFilter == subj) null else subj },
                        label = { Text(subj.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = subjectAccentColor(subj).copy(alpha = 0.25f),
                            selectedLabelColor = subjectAccentColor(subj)
                        )
                    )
                }
                listOf(ClassLevel.CLASS_11, ClassLevel.CLASS_12).forEach { cls ->
                    FilterChip(
                        selected = classFilter == cls,
                        onClick = { classFilter = if (classFilter == cls) null else cls },
                        label = { Text(cls.label) }
                    )
                }
            }
        }

        when (tasksState) {
            is DataState.Loading -> {
                item {
                    CyberGlassCard {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), color = ElectricCyan)
                            Spacer(modifier = Modifier.width(12.dp))
                            Text("Syncing your PCM planner...", color = TextSecondary)
                        }
                    }
                }
            }
            is DataState.Error -> {
                item {
                    CyberGlassCard(glowColor = CoralAlert) {
                        Text((tasksState as DataState.Error).message, color = CoralAlert)
                    }
                }
            }
            is DataState.Success -> {
                if (filtered.isEmpty()) {
                    item {
                        CyberGlassCard(glowColor = CyberBorder) {
                            Text("No missions match this filter.", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text("Add a task or tap 'AI Plan' to auto-generate a balanced Physics, Chemistry & Math schedule.", color = TextSecondary)
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { task ->
                        PlannerTaskRow(
                            task = task,
                            onToggleComplete = { viewModel.toggleTaskCompleted(task) },
                            onTogglePin = { viewModel.togglePinToHome(task) },
                            onDelete = { viewModel.deleteTask(task.id) }
                        )
                    }
                }
            }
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
}

@Composable
private fun PlannerTaskRow(
    task: DailyTask,
    onToggleComplete: () -> Unit,
    onTogglePin: () -> Unit,
    onDelete: () -> Unit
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
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = if (task.completed) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                    contentDescription = "Toggle task completion",
                    tint = if (task.completed) EmeraldGlow else accent
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SubjectTagChip(subj)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${ClassLevel.fromRaw(task.classLevel).label} • +${task.xpReward} XP",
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
                Text(
                    text = "${task.chapterName} • ${task.durationMinutes} min",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
            IconButton(
                onClick = onTogglePin,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = if (task.pinnedToHome) Icons.Filled.PushPin else Icons.Outlined.PushPin,
                    contentDescription = if (task.pinnedToHome) "Pinned to Home" else "Pin to Home",
                    tint = if (task.pinnedToHome) ElectricCyan else TextMuted
                )
            }
            IconButton(
                onClick = onDelete,
                modifier = Modifier.size(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "Delete task",
                    tint = CoralAlert.copy(alpha = 0.8f)
                )
            }
        }
    }
}

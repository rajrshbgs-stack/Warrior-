package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ClassLevel
import com.example.data.model.TestLevel
import com.example.data.model.TestSubjectFilter
import com.example.ui.components.CyberGlassCard
import com.example.ui.components.SubjectTagChip
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberPanel
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.PlasmaBlue
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.ActiveTestSession
import com.example.ui.viewmodel.CommandCenterViewModel
import com.example.ui.viewmodel.DataState

@Composable
fun TestArenaScreen(viewModel: CommandCenterViewModel) {
    val activeTest by viewModel.activeTest.collectAsStateWithLifecycle()
    val isGenerating by viewModel.isGeneratingAiTest.collectAsStateWithLifecycle()
    val attemptsState by viewModel.testAttemptsState.collectAsStateWithLifecycle()

    val session = activeTest
    if (session != null) {
        BackHandler { viewModel.closeActiveTest() }
        ActiveTestRunner(
            session = session,
            onSelectOption = { qIdx, oIdx -> viewModel.selectAnswer(qIdx, oIdx) },
            onJumpQuestion = { viewModel.jumpToQuestion(it) },
            onSubmit = { viewModel.submitActiveTest() },
            onExit = { viewModel.closeActiveTest() }
        )
    } else {
        TestLauncherView(
            isGenerating = isGenerating,
            attemptsState = attemptsState,
            onStartCurated = { lvl, subj, cls -> viewModel.startCuratedTest(lvl, subj, cls) },
            onStartAi = { lvl, subj, cls -> viewModel.startAiTest(lvl, subj, cls) }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TestLauncherView(
    isGenerating: Boolean,
    attemptsState: DataState<List<com.example.data.model.TestAttempt>>,
    onStartCurated: (TestLevel, TestSubjectFilter, ClassLevel) -> Unit,
    onStartAi: (TestLevel, TestSubjectFilter, ClassLevel) -> Unit
) {
    var selectedLevel by remember { mutableStateOf(TestLevel.MAINS) }
    var selectedSubject by remember { mutableStateOf(TestSubjectFilter.FULL_PCM) }
    var selectedClass by remember { mutableStateOf(ClassLevel.BOTH) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("TEST ARENA • BOARD / MAINS / ADVANCED", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
            Text("Ravish's Combat Simulator", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
        }

        // Level Cards
        item {
            CyberGlassCard(glowColor = AmberGold) {
                Text("1. SELECT EXAM DIFFICULTY", style = MaterialTheme.typography.labelMedium, color = AmberGold)
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    TestLevel.entries.forEach { lvl ->
                        val isSelected = selectedLevel == lvl
                        val lvlColor = when (lvl) {
                            TestLevel.BOARD -> EmeraldGlow
                            TestLevel.MAINS -> ElectricCyan
                            TestLevel.ADVANCED -> NeonViolet
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (isSelected) lvlColor.copy(alpha = 0.18f) else DeepSpaceNavy)
                                .border(1.dp, if (isSelected) lvlColor else CyberBorder, RoundedCornerShape(14.dp))
                                .clickable { selectedLevel = lvl }
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(lvl.label, style = MaterialTheme.typography.titleMedium, color = if (isSelected) lvlColor else TextPrimary)
                                Text(lvl.subtitle, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                            }
                            if (isSelected) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Selected", tint = lvlColor)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text("2. SUBJECT & CLASS FILTER", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TestSubjectFilter.entries.forEach { subj ->
                        FilterChip(
                            selected = selectedSubject == subj,
                            onClick = { selectedSubject = subj },
                            label = { Text(subj.label) }
                        )
                    }
                    ClassLevel.entries.forEach { cls ->
                        FilterChip(
                            selected = selectedClass == cls,
                            onClick = { selectedClass = cls },
                            label = { Text(cls.label) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onStartCurated(selectedLevel, selectedSubject, selectedClass) },
                        modifier = Modifier.weight(1f).testTag("start_curated_test_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = DeepSpaceNavy)
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Quick Mock", fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { onStartAi(selectedLevel, selectedSubject, selectedClass) },
                        enabled = !isGenerating,
                        modifier = Modifier.weight(1f).testTag("start_ai_test_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonViolet, contentColor = TextPrimary)
                    ) {
                        if (isGenerating) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = TextPrimary)
                        } else {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("AI Fresh Test", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Past Test History
        item {
            Text("RECENT TEST TELEMETRY", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
        }

        when (attemptsState) {
            is DataState.Loading -> {
                item { CyberGlassCard { Text("Loading test logs...", color = TextSecondary) } }
            }
            is DataState.Error -> {
                item { CyberGlassCard(glowColor = CoralAlert) { Text(attemptsState.message, color = CoralAlert) } }
            }
            is DataState.Success -> {
                if (attemptsState.data.isEmpty()) {
                    item {
                        CyberGlassCard {
                            Text("No tests attempted yet.", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text("Launch a Board, Mains, or Advanced test above to start earning Rank XP!", color = TextSecondary)
                        }
                    }
                } else {
                    items(attemptsState.data, key = { it.id }) { attempt ->
                        val lvl = TestLevel.fromRaw(attempt.level)
                        CyberGlassCard(glowColor = PlasmaBlue) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("${lvl.label} • ${attempt.subject}", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                    Text(
                                        text = "Correct: ${attempt.correctCount}/${attempt.totalQuestions} • Wrong: ${attempt.wrongCount}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = TextSecondary
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text(
                                        text = "${attempt.score}/${attempt.maxScore}",
                                        style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFontFamily),
                                        color = ElectricCyan
                                    )
                                    Text("+${attempt.xpEarned} XP", style = MaterialTheme.typography.labelMedium, color = AmberGold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ActiveTestRunner(
    session: ActiveTestSession,
    onSelectOption: (Int, Int) -> Unit,
    onJumpQuestion: (Int) -> Unit,
    onSubmit: () -> Unit,
    onExit: () -> Unit
) {
    val q = session.questions[session.currentIndex]
    val selectedOpt = session.selectedAnswers[session.currentIndex]

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onExit, modifier = Modifier.size(48.dp)) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit test", tint = ElectricCyan)
                    }
                    Column {
                        Text(session.level.label.uppercase(), style = MaterialTheme.typography.labelMedium, color = AmberGold)
                        Text("Q${session.currentIndex + 1} of ${session.questions.size}", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Timer, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("+${session.level.positiveMarks}/-${session.level.negativeMarks}", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                }
            }
        }

        if (session.isSubmitted) {
            item {
                CyberGlassCard(glowColor = EmeraldGlow) {
                    Text("TEST COMPLETE • MISSION REPORT", style = MaterialTheme.typography.labelMedium, color = EmeraldGlow)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Score: ${session.score} / ${session.maxScore}  (+${session.xpEarned} XP)",
                        style = MaterialTheme.typography.headlineMedium,
                        color = AmberGold
                    )
                    Text(
                        text = "Correct: ${session.correctCount}  •  Wrong: ${session.wrongCount}  •  Unattempted: ${session.questions.size - session.correctCount - session.wrongCount}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextPrimary
                    )
                }
            }
        }

        // Question Palette
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                session.questions.indices.forEach { idx ->
                    val answered = session.selectedAnswers.containsKey(idx)
                    val active = idx == session.currentIndex
                    val bg = when {
                        session.isSubmitted && session.selectedAnswers[idx] == session.questions[idx].correctIndex -> EmeraldGlow.copy(alpha = 0.25f)
                        session.isSubmitted && session.selectedAnswers[idx] != null -> CoralAlert.copy(alpha = 0.25f)
                        active -> ElectricCyan.copy(alpha = 0.28f)
                        answered -> PlasmaBlue.copy(alpha = 0.22f)
                        else -> CyberPanel
                    }
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(bg)
                            .border(1.dp, if (active) ElectricCyan else CyberBorder, RoundedCornerShape(10.dp))
                            .clickable { onJumpQuestion(idx) },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("${idx + 1}", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    }
                }
            }
        }

        // Question Card
        item {
            CyberGlassCard(glowColor = ElectricCyan) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SubjectTagChip(q.subject)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("${q.classLevel.label} • ${q.chapterTag}", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(q.questionText, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(14.dp))

                q.options.forEachIndexed { optIdx, optText ->
                    val isSelected = selectedOpt == optIdx
                    val isCorrectOpt = q.correctIndex == optIdx
                    val borderColor = when {
                        session.isSubmitted && isCorrectOpt -> EmeraldGlow
                        session.isSubmitted && isSelected && !isCorrectOpt -> CoralAlert
                        isSelected -> ElectricCyan
                        else -> CyberBorder
                    }
                    val bgColor = when {
                        session.isSubmitted && isCorrectOpt -> EmeraldGlow.copy(alpha = 0.16f)
                        session.isSubmitted && isSelected && !isCorrectOpt -> CoralAlert.copy(alpha = 0.16f)
                        isSelected -> ElectricCyan.copy(alpha = 0.16f)
                        else -> DeepSpaceNavy
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(bgColor)
                            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                            .clickable(enabled = !session.isSubmitted) { onSelectOption(session.currentIndex, optIdx) }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${'A' + optIdx}.",
                            style = MaterialTheme.typography.labelLarge,
                            color = borderColor
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(optText, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
                    }
                }
            }
        }

        if (session.isSubmitted) {
            item {
                CyberGlassCard(glowColor = NeonViolet) {
                    Text("HINGLISH EXPLANATION", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(q.hinglishExplanation, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("ENGLISH SOLUTION", style = MaterialTheme.typography.labelMedium, color = NeonViolet)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(q.englishSolution, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (session.currentIndex > 0) {
                    OutlinedButton(
                        onClick = { onJumpQuestion(session.currentIndex - 1) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Previous", color = TextPrimary)
                    }
                }
                if (session.currentIndex < session.questions.lastIndex) {
                    Button(
                        onClick = { onJumpQuestion(session.currentIndex + 1) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = PlasmaBlue, contentColor = TextPrimary)
                    ) {
                        Text("Next Question")
                    }
                } else if (!session.isSubmitted) {
                    Button(
                        onClick = onSubmit,
                        modifier = Modifier.weight(1f).testTag("submit_test_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGlow, contentColor = DeepSpaceNavy)
                    ) {
                        Text("Submit Test", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = onExit,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = DeepSpaceNavy)
                    ) {
                        Text("Finish Review", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

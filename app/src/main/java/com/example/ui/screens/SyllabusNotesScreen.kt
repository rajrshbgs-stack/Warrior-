package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.model.ChapterNote
import com.example.data.model.ChapterProgress
import com.example.data.model.ClassLevel
import com.example.data.model.Subject
import com.example.ui.components.CyberGlassCard
import com.example.ui.components.SubjectTagChip
import com.example.ui.components.TopicVisualizerCard
import com.example.ui.components.subjectAccentColor
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.CyberPanel
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.AiUiState
import com.example.ui.viewmodel.CommandCenterViewModel
import com.example.ui.viewmodel.DataState

@Composable
fun SyllabusNotesScreen(viewModel: CommandCenterViewModel) {
    val progressState by viewModel.chapterProgressState.collectAsStateWithLifecycle()
    val aiChapterState by viewModel.aiChapterState.collectAsStateWithLifecycle()
    val progressMap = (progressState as? DataState.Success)?.data ?: emptyMap()

    var selectedChapter by remember { mutableStateOf<ChapterNote?>(null) }

    AnimatedContent(targetState = selectedChapter, label = "chapter_nav") { chapter ->
        if (chapter != null) {
            BackHandler {
                viewModel.resetChapterAi()
                selectedChapter = null
            }
            ChapterDetailView(
                chapter = chapter,
                progress = progressMap[chapter.id],
                aiChapterState = aiChapterState,
                onBack = {
                    viewModel.resetChapterAi()
                    selectedChapter = null
                },
                onSaveProgress = { mastery, read, bookmarked ->
                    viewModel.markChapterStudied(chapter, mastery, read, bookmarked)
                },
                onAskAiExplain = { viewModel.explainChapterWithAi(chapter) }
            )
        } else {
            ChapterBrowserView(
                chapters = viewModel.allChapters,
                progressMap = progressMap,
                onSelectChapter = { selectedChapter = it }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChapterBrowserView(
    chapters: List<ChapterNote>,
    progressMap: Map<String, ChapterProgress>,
    onSelectChapter: (ChapterNote) -> Unit
) {
    var selectedSubject by remember { mutableStateOf(Subject.PHYSICS) }
    var selectedClass by remember { mutableStateOf<ClassLevel?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val filtered = remember(chapters, selectedSubject, selectedClass, searchQuery) {
        chapters.filter { ch ->
            ch.subject == selectedSubject &&
                (selectedClass == null || ch.classLevel == selectedClass) &&
                (searchQuery.isBlank() || ch.title.contains(searchQuery, ignoreCase = true))
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("COMPLETE CLASS 11 + 12 SYLLABUS", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
            Text("Animated Notes & Hinglish Lab", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = ElectricCyan) },
                placeholder = { Text("Search chapter (e.g., Rotational, GOC, Integrals)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ElectricCyan,
                    unfocusedBorderColor = CyberBorder,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                )
            )
            Spacer(modifier = Modifier.height(10.dp))

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Subject.entries.forEach { subj ->
                    FilterChip(
                        selected = selectedSubject == subj,
                        onClick = { selectedSubject = subj },
                        label = { Text(subj.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = subjectAccentColor(subj).copy(alpha = 0.25f),
                            selectedLabelColor = subjectAccentColor(subj)
                        )
                    )
                }
                FilterChip(
                    selected = selectedClass == null,
                    onClick = { selectedClass = null },
                    label = { Text("11 + 12") }
                )
                listOf(ClassLevel.CLASS_11, ClassLevel.CLASS_12).forEach { cls ->
                    FilterChip(
                        selected = selectedClass == cls,
                        onClick = { selectedClass = cls },
                        label = { Text(cls.label) }
                    )
                }
            }
        }

        items(filtered, key = { it.id }) { chapter ->
            val prog = progressMap[chapter.id]
            val accent = subjectAccentColor(chapter.subject)
            CyberGlassCard(
                glowColor = if (prog?.notesRead == true) EmeraldGlow else accent,
                onClick = { onSelectChapter(chapter) }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        SubjectTagChip(chapter.subject)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${chapter.classLevel.label} • Unit ${chapter.unitNumber}",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (prog?.bookmarked == true) {
                            Icon(Icons.Filled.Bookmark, contentDescription = "Bookmarked", tint = AmberGold, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(AmberGold.copy(alpha = 0.16f))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(chapter.jeeWeightage, style = MaterialTheme.typography.labelSmall, color = AmberGold)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(chapter.title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Animation: ${chapter.visualizerType.title}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ElectricCyan
                )
                if (prog != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Mastery: ${prog.masteryPercent}% ${if (prog.notesRead) "• Notes Read" else ""}",
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldGlow
                    )
                }
            }
        }
    }
}

@Composable
private fun ChapterDetailView(
    chapter: ChapterNote,
    progress: ChapterProgress?,
    aiChapterState: AiUiState,
    onBack: () -> Unit,
    onSaveProgress: (mastery: Int, read: Boolean, bookmarked: Boolean) -> Unit,
    onAskAiExplain: () -> Unit
) {
    val accent = subjectAccentColor(chapter.subject)
    var showHinglishFirst by remember { mutableStateOf(true) }
    var mastery by remember(chapter.id, progress) { mutableIntStateOf(progress?.masteryPercent ?: 50) }
    val isRead = progress?.notesRead == true
    val isBookmarked = progress?.bookmarked == true

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(48.dp).testTag("chapter_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to chapters", tint = ElectricCyan)
                    }
                    Column {
                        Text("${chapter.subject.label} • ${chapter.classLevel.label}", style = MaterialTheme.typography.labelMedium, color = accent)
                        Text(chapter.title, style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                    }
                }
                IconButton(
                    onClick = { onSaveProgress(mastery, isRead, !isBookmarked) },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark chapter",
                        tint = AmberGold
                    )
                }
            }
        }

        // Perfectly Labeled Interactive Animation
        item {
            TopicVisualizerCard(
                visualizerType = chapter.visualizerType,
                formulaLabel = chapter.visualizerFormulaLabel,
                accentColor = accent
            )
        }

        // Hinglish + English Switch
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = showHinglishFirst,
                    onClick = { showHinglishFirst = true },
                    label = { Text("Hinglish Intuition") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ElectricCyan.copy(alpha = 0.22f),
                        selectedLabelColor = ElectricCyan
                    )
                )
                FilterChip(
                    selected = !showHinglishFirst,
                    onClick = { showHinglishFirst = false },
                    label = { Text("English Exam Notes") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NeonViolet.copy(alpha = 0.22f),
                        selectedLabelColor = NeonViolet
                    )
                )
            }
        }

        item {
            if (showHinglishFirst) {
                CyberGlassCard(glowColor = ElectricCyan) {
                    Text("SAMJHO EASY HINGLISH MEIN", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(chapter.hinglishNotes, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
                }
                Spacer(modifier = Modifier.height(10.dp))
                CyberGlassCard(glowColor = CyberBorder) {
                    Text("ENGLISH CONCEPT NOTES", style = MaterialTheme.typography.labelMedium, color = NeonViolet)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(chapter.englishNotes, style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
                }
            } else {
                CyberGlassCard(glowColor = NeonViolet) {
                    Text("ENGLISH EXAM NOTES", style = MaterialTheme.typography.labelMedium, color = NeonViolet)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(chapter.englishNotes, style = MaterialTheme.typography.bodyLarge, color = TextPrimary)
                }
                Spacer(modifier = Modifier.height(10.dp))
                CyberGlassCard(glowColor = CyberBorder) {
                    Text("HINGLISH INTUITION", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(chapter.hinglishNotes, style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
                }
            }
        }

        // Key Formulas Box
        item {
            CyberGlassCard(glowColor = accent) {
                Text("FORMULA VAULT", style = MaterialTheme.typography.labelMedium, color = accent)
                Spacer(modifier = Modifier.height(8.dp))
                chapter.keyFormulas.forEach { formula ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(DeepSpaceNavy)
                            .border(1.dp, CyberBorder, RoundedCornerShape(10.dp))
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = formula,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            color = TextPrimary
                        )
                    }
                }
            }
        }

        // Mastery + Mark Read + AI Deep Example
        item {
            CyberGlassCard(glowColor = EmeraldGlow) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Chapter Mastery: $mastery%", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    if (isRead) {
                        Text("COMPLETED", style = MaterialTheme.typography.labelMedium, color = EmeraldGlow)
                    }
                }
                Slider(
                    value = mastery.toFloat(),
                    onValueChange = { mastery = it.toInt() },
                    valueRange = 0f..100f,
                    colors = SliderDefaults.colors(thumbColor = EmeraldGlow, activeTrackColor = EmeraldGlow)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onSaveProgress(mastery.coerceAtLeast(75), true, isBookmarked) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldGlow, contentColor = DeepSpaceNavy)
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isRead) "Update Mastery" else "Mark Read (+35 XP)", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onAskAiExplain,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = NeonViolet, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("AI Example", color = TextPrimary)
                    }
                }
            }
        }

        if (aiChapterState !is AiUiState.Idle) {
            item {
                CyberGlassCard(glowColor = NeonViolet) {
                    Text("GEMINI HINGLISH + SOLVED EXAMPLE", style = MaterialTheme.typography.labelMedium, color = NeonViolet)
                    Spacer(modifier = Modifier.height(8.dp))
                    when (aiChapterState) {
                        is AiUiState.Loading -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = NeonViolet)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text("Preparing Hinglish breakdown...", color = TextSecondary)
                            }
                        }
                        is AiUiState.Streaming -> Text(aiChapterState.text, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        is AiUiState.Success -> Text(aiChapterState.text, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                        is AiUiState.Error -> Text(aiChapterState.message, style = MaterialTheme.typography.bodyMedium, color = CoralAlert)
                        else -> Unit
                    }
                }
            }
        }
    }
}

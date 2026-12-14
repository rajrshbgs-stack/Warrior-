package com.example.ui.screens

import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.ui.components.CyberGlassCard
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.CyberBorder
import com.example.ui.theme.DeepSpaceNavy
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGlow
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.AiUiState
import com.example.ui.viewmodel.CommandCenterViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiLabScreen(viewModel: CommandCenterViewModel) {
    val doubtState by viewModel.aiDoubtState.collectAsStateWithLifecycle()
    val visionState by viewModel.aiVisionState.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Photo Scanner, 1 = Deep Thinking Mentor
    var pickedImageUri by remember { mutableStateOf<Uri?>(null) }
    var imagePrompt by remember { mutableStateOf("") }
    var textQuery by remember { mutableStateOf("") }
    var highThinkingEnabled by remember { mutableStateOf(true) }

    val context = LocalContext.current
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            pickedImageUri = uri
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceNavy),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("AI COMMAND LAB • HINGLISH + ENGLISH", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
            Text("Photo Doubt & Deep Thinking", style = MaterialTheme.typography.headlineMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilterChip(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    leadingIcon = { Icon(Icons.Filled.DocumentScanner, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    label = { Text("Photo Analyzer") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ElectricCyan.copy(alpha = 0.22f),
                        selectedLabelColor = ElectricCyan
                    ),
                    modifier = Modifier.testTag("ai_tab_photo")
                )
                FilterChip(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    leadingIcon = { Icon(Icons.Filled.Psychology, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    label = { Text("Deep Think Mentor") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NeonViolet.copy(alpha = 0.22f),
                        selectedLabelColor = NeonViolet
                    ),
                    modifier = Modifier.testTag("ai_tab_thinking")
                )
            }
        }

        if (selectedTab == 0) {
            // Photo Doubt Analyzer (gemini-4-neon)
            item {
                CyberGlassCard(glowColor = ElectricCyan) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.DocumentScanner, contentDescription = null, tint = ElectricCyan)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("PCM Photo Doubt Analyzer", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Upload any handwritten Physics numerical, Organic mechanism, or Calculus photo for instant Hinglish + English breakdown.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    if (pickedImageUri != null) {
                        AsyncImage(
                            model = pickedImageUri,
                            contentDescription = "Selected problem image",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .border(1.dp, ElectricCyan.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                                .background(DeepSpaceNavy)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(DeepSpaceNavy)
                                .border(1.dp, CyberBorder, RoundedCornerShape(14.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(34.dp))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("No problem photo selected yet", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    OutlinedTextField(
                        value = imagePrompt,
                        onValueChange = { imagePrompt = it },
                        label = { Text("Optional focus (e.g., Explain step 2 in Hinglish)") },
                        modifier = Modifier.fillMaxWidth().testTag("vision_prompt_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = ElectricCyan,
                            unfocusedBorderColor = CyberBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            },
                            modifier = Modifier.weight(1f).testTag("pick_photo_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Pick Photo", color = TextPrimary)
                        }
                        Button(
                            onClick = {
                                val uri = pickedImageUri ?: return@Button
                                val bmp = loadBitmapFromUri(context, uri)
                                if (bmp != null) {
                                    viewModel.analyzeDoubtImage(bmp, imagePrompt)
                                }
                            },
                            enabled = pickedImageUri != null && visionState !is AiUiState.Loading,
                            modifier = Modifier.weight(1f).testTag("analyze_photo_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = DeepSpaceNavy)
                        ) {
                            Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Analyze", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            if (visionState !is AiUiState.Idle) {
                item {
                    AiOutputCard(title = "GEMINI VISION SOLUTION", state = visionState, accent = ElectricCyan)
                }
            }
        } else {
            // High Thinking Mode JEE Mentor (gemini-4-carbon with ThinkingLevel.HIGH)
            item {
                CyberGlassCard(glowColor = NeonViolet) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("High Thinking Mode (JEE Advanced)", style = MaterialTheme.typography.titleMedium, color = AmberGold)
                            Text(
                                text = if (highThinkingEnabled) "Deep multi-step reasoning active (ThinkingLevel.HIGH)" else "Fast Hinglish tutor mode active",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                        Switch(
                            checked = highThinkingEnabled,
                            onCheckedChange = { highThinkingEnabled = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = DeepSpaceNavy, checkedTrackColor = AmberGold),
                            modifier = Modifier.testTag("high_thinking_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Quick Complex JEE Prompts:", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(
                            "Derive pure rolling condition on an incline in Hinglish + English",
                            "Solve ∫₀^(π/2) ln(sin x) dx with King's property",
                            "Compare SN1 vs SN2 vs E1 vs E2 with JEE Advanced exceptions"
                        ).forEach { sample ->
                            FilterChip(
                                selected = textQuery == sample,
                                onClick = { textQuery = sample },
                                label = { Text(sample.take(36) + "...") }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = textQuery,
                        onValueChange = { textQuery = it },
                        label = { Text("Ask any tough Physics, Chemistry or Math doubt...") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("ai_doubt_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NeonViolet,
                            unfocusedBorderColor = CyberBorder,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        )
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { viewModel.askDoubt(textQuery, highThinkingEnabled) },
                        enabled = textQuery.isNotBlank() && doubtState !is AiUiState.Loading,
                        modifier = Modifier.fillMaxWidth().height(50.dp).testTag("solve_doubt_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonViolet, contentColor = TextPrimary)
                    ) {
                        Icon(Icons.Filled.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (highThinkingEnabled) "Solve with High Thinking" else "Solve in Hinglish",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (doubtState !is AiUiState.Idle) {
                item {
                    AiOutputCard(
                        title = if (highThinkingEnabled) "HIGH-THINKING JEE ANALYSIS" else "HINGLISH TUTOR RESPONSE",
                        state = doubtState,
                        accent = NeonViolet
                    )
                }
            }
        }
    }
}

@Composable
private fun AiOutputCard(
    title: String,
    state: AiUiState,
    accent: androidx.compose.ui.graphics.Color
) {
    CyberGlassCard(glowColor = accent) {
        Text(title, style = MaterialTheme.typography.labelMedium, color = accent)
        Spacer(modifier = Modifier.height(8.dp))
        when (state) {
            is AiUiState.Loading -> {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = accent)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Processing reasoning telemetry...", color = TextSecondary)
                }
            }
            is AiUiState.Streaming -> Text(state.text, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
            is AiUiState.Success -> {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(EmeraldGlow.copy(alpha = 0.16f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text("COMPLETE", style = MaterialTheme.typography.labelSmall, color = EmeraldGlow)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(state.text, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
            }
            is AiUiState.Error -> Text(state.message, style = MaterialTheme.typography.bodyMedium, color = CoralAlert)
            else -> Unit
        }
    }
}

private fun loadBitmapFromUri(context: android.content.Context, uri: Uri): Bitmap? {
    return try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val src = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(src) { decoder, _, _ ->
                decoder.isMutableRequired = true
            }
        } else {
            @Suppress("DEPRECATION")
            MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        }
    } catch (_: Exception) {
        null
    }
}

package com.example.rakshakavach.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.data.model.RiskLevel
import com.example.rakshakavach.data.model.SafetyTask
import com.example.rakshakavach.ui.theme.CoalGray
import com.example.rakshakavach.ui.theme.Concrete
import com.example.rakshakavach.ui.theme.HazardBlack
import com.example.rakshakavach.ui.theme.RiskGreen
import com.example.rakshakavach.ui.theme.SafetyAmber
import com.example.rakshakavach.ui.theme.SafetyYellow
import com.example.rakshakavach.ui.theme.SteelGray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafetyScaffold(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = title,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    }
                },
                actions = actions,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
                    actionIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
        content = content
    )
}

@Composable
fun SafetyLogo(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val logoSize = if (compact) 56.dp else 92.dp
    Box(
        modifier = modifier
            .size(logoSize)
            .clip(RoundedCornerShape(if (compact) 14.dp else 22.dp))
            .background(SafetyYellow)
            .border(2.dp, HazardBlack, RoundedCornerShape(if (compact) 14.dp else 22.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val canvasSize = this.size
            val minDimension = minOf(canvasSize.width, canvasSize.height)
            val stripeWidth = minDimension / 7f
            for (i in -2..8) {
                drawLine(
                    color = HazardBlack.copy(alpha = 0.18f),
                    start = Offset(i * stripeWidth, canvasSize.height),
                    end = Offset((i + 3) * stripeWidth, 0f),
                    strokeWidth = stripeWidth * 0.7f
                )
            }
            val shield = Path().apply {
                moveTo(canvasSize.width * 0.5f, canvasSize.height * 0.18f)
                lineTo(canvasSize.width * 0.78f, canvasSize.height * 0.3f)
                lineTo(canvasSize.width * 0.72f, canvasSize.height * 0.68f)
                quadraticTo(
                    canvasSize.width * 0.5f,
                    canvasSize.height * 0.86f,
                    canvasSize.width * 0.28f,
                    canvasSize.height * 0.68f
                )
                lineTo(canvasSize.width * 0.22f, canvasSize.height * 0.3f)
                close()
            }
            drawPath(shield, HazardBlack)
            drawCircle(
                color = SafetyYellow,
                radius = minDimension * 0.14f,
                center = Offset(canvasSize.width * 0.5f, canvasSize.height * 0.47f)
            )
            drawLine(
                color = SafetyYellow,
                start = Offset(canvasSize.width * 0.5f, canvasSize.height * 0.6f),
                end = Offset(canvasSize.width * 0.5f, canvasSize.height * 0.72f),
                strokeWidth = minDimension * 0.06f
            )
        }
    }
}

@Composable
fun LargeSafetyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    filled: Boolean = true
) {
    val colors = if (filled) {
        ButtonDefaults.buttonColors(
            containerColor = HazardBlack,
            contentColor = SafetyYellow,
            disabledContainerColor = SteelGray,
            disabledContentColor = Concrete
        )
    } else {
        ButtonDefaults.buttonColors(
            containerColor = SafetyYellow,
            contentColor = HazardBlack,
            disabledContainerColor = SteelGray,
            disabledContentColor = Concrete
        )
    }
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = colors,
        shape = RoundedCornerShape(8.dp)
    ) {
        if (icon != null) {
            Icon(icon, contentDescription = null)
            Spacer(Modifier.width(10.dp))
        }
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun InfoCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.animateContentSize(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

@Composable
fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    icon: ImageVector = Icons.Default.CheckCircle,
    accent: Color = SafetyYellow
) {
    InfoCard(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = CircleShape,
                color = accent.copy(alpha = 0.18f),
                contentColor = if (accent == SafetyYellow) HazardBlack else accent
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.padding(10.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = label,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Composable
fun DashboardActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(116.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = SafetyYellow,
                contentColor = HazardBlack,
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.padding(12.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    subtitle,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun RiskMeter(
    percentage: Int,
    riskLevel: RiskLevel,
    modifier: Modifier = Modifier
) {
    val progress by animateFloatAsState(
        targetValue = (percentage.coerceIn(0, 100) / 100f),
        animationSpec = tween(durationMillis = 650),
        label = "riskProgress"
    )
    InfoCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Risk Meter", style = MaterialTheme.typography.titleMedium)
                Text(
                    riskLevel.shortGuidance,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = riskLevel.color.copy(alpha = 0.15f),
                contentColor = riskLevel.color
            ) {
                Text(
                    text = riskLevel.label,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(18.dp)
                .clip(RoundedCornerShape(50))
                .background(CoalGray.copy(alpha = 0.12f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .background(riskLevel.color)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("0%", color = SteelGray, style = MaterialTheme.typography.bodyLarge)
            Text("$percentage%", style = MaterialTheme.typography.titleMedium)
            Text("100%", color = SteelGray, style = MaterialTheme.typography.bodyLarge)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = null,
                tint = riskLevel.color
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Missing PPE can lead to serious injury.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun WorkerAvatarCard(
    task: SafetyTask,
    checkedItems: Set<String>,
    modifier: Modifier = Modifier
) {
    val completion = checkedItems.size.toFloat() / task.ppeItems.size.coerceAtLeast(1)
    InfoCard(modifier = modifier) {
        Text("PPE Avatar Scan", style = MaterialTheme.typography.titleMedium)
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(Color(task.accent).copy(alpha = 0.22f), HazardBlack.copy(alpha = 0.06f))
                    )
                )
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                drawRoundRect(
                    color = HazardBlack.copy(alpha = 0.10f),
                    topLeft = Offset(w * 0.22f, h * 0.82f),
                    size = Size(w * 0.56f, h * 0.08f)
                )
                drawCircle(
                    color = Color(task.accent).copy(alpha = 0.38f),
                    radius = w * 0.22f,
                    center = Offset(w * 0.5f, h * 0.42f)
                )
                drawCircle(
                    color = HazardBlack,
                    radius = w * 0.09f,
                    center = Offset(w * 0.5f, h * 0.28f)
                )
                drawRoundRect(
                    color = SafetyYellow,
                    topLeft = Offset(w * 0.39f, h * 0.18f),
                    size = Size(w * 0.22f, h * 0.08f)
                )
                drawRoundRect(
                    color = HazardBlack,
                    topLeft = Offset(w * 0.33f, h * 0.36f),
                    size = Size(w * 0.34f, h * 0.32f)
                )
                drawRoundRect(
                    color = SafetyYellow.copy(alpha = 0.85f),
                    topLeft = Offset(w * 0.42f, h * 0.39f),
                    size = Size(w * 0.16f, h * 0.27f)
                )
                drawLine(
                    color = Color(task.accent),
                    start = Offset(w * 0.36f, h * 0.48f),
                    end = Offset(w * 0.18f, h * 0.62f),
                    strokeWidth = 12f
                )
                drawLine(
                    color = Color(task.accent),
                    start = Offset(w * 0.64f, h * 0.48f),
                    end = Offset(w * 0.82f, h * 0.62f),
                    strokeWidth = 12f
                )
                drawLine(
                    color = HazardBlack,
                    start = Offset(w * 0.43f, h * 0.67f),
                    end = Offset(w * 0.36f, h * 0.86f),
                    strokeWidth = 14f
                )
                drawLine(
                    color = HazardBlack,
                    start = Offset(w * 0.57f, h * 0.67f),
                    end = Offset(w * 0.64f, h * 0.86f),
                    strokeWidth = 14f
                )
                drawArc(
                    color = if (completion >= 1f) RiskGreen else SafetyAmber,
                    startAngle = -90f,
                    sweepAngle = 360f * completion,
                    useCenter = false,
                    topLeft = Offset(w * 0.27f, h * 0.10f),
                    size = Size(w * 0.46f, w * 0.46f),
                    style = Stroke(width = 10f)
                )
            }
            Text(
                text = "${(completion * 100).toInt()}% PPE confirmed",
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 14.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(HazardBlack)
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                color = SafetyYellow,
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun ScoreProgress(
    score: Int,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Safety score progress", style = MaterialTheme.typography.titleMedium)
            Text("$score/100", style = MaterialTheme.typography.titleMedium)
        }
        LinearProgressIndicator(
            progress = { score.coerceIn(0, 100) / 100f },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(50)),
            color = when {
                score >= 80 -> RiskGreen
                score >= 55 -> SafetyAmber
                else -> MaterialTheme.colorScheme.error
            },
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}

@Composable
fun ScreenContent(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        content = content
    )
}

@Composable
fun MaxWidthBox(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 860.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            content = content
        )
    }
}

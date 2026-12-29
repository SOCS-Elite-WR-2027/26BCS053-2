package com.sportscoach.board.ui.tactics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.sportscoach.board.domain.model.FormationPreset
import kotlin.math.roundToInt

@Composable
fun TacticsScreen(
    uiState: TacticsUiState,
    onSelectFormation: (FormationPreset) -> Unit,
    onMoveToken: (String, Float, Float) -> Unit,
    onResetFormation: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Tactics Board",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Drag player tokens to adjust positioning",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            OutlinedButton(onClick = onResetFormation) {
                Text("Reset")
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FormationPreset.entries.forEach { preset ->
                FilterChip(
                    selected = uiState.formation == preset,
                    onClick = { onSelectFormation(preset) },
                    label = { Text(preset.label) }
                )
            }
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF1E7E4E))
        ) {
            val density = LocalDensity.current
            val widthPx = with(density) { maxWidth.toPx() }
            val heightPx = with(density) { maxHeight.toPx() }
            val tokenSize = 38.dp
            val tokenHalfPx = with(density) { (tokenSize / 2).toPx() }

            Canvas(modifier = Modifier.fillMaxSize()) {
                val lineColor = Color.White.copy(alpha = 0.72f)
                val stroke = Stroke(width = 4f)
                val pad = 20f
                drawRect(
                    color = lineColor,
                    topLeft = Offset(pad, pad),
                    size = Size(size.width - pad * 2, size.height - pad * 2),
                    style = stroke
                )
                drawLine(
                    color = lineColor,
                    start = Offset(pad, size.height / 2f),
                    end = Offset(size.width - pad, size.height / 2f),
                    strokeWidth = 4f
                )
                drawCircle(
                    color = lineColor,
                    radius = size.minDimension * 0.14f,
                    center = Offset(size.width / 2f, size.height / 2f),
                    style = stroke
                )
                val boxW = size.width * 0.46f
                val boxH = size.height * 0.14f
                drawRect(
                    color = lineColor,
                    topLeft = Offset((size.width - boxW) / 2f, pad),
                    size = Size(boxW, boxH),
                    style = stroke
                )
                drawRect(
                    color = lineColor,
                    topLeft = Offset((size.width - boxW) / 2f, size.height - pad - boxH),
                    size = Size(boxW, boxH),
                    style = stroke
                )
            }

            uiState.tokens.forEach { token ->
                val xPx = token.xFraction * widthPx - tokenHalfPx
                val yPx = token.yFraction * heightPx - tokenHalfPx
                Box(
                    modifier = Modifier
                        .offset { IntOffset(xPx.roundToInt(), yPx.roundToInt()) }
                        .size(tokenSize)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface)
                        .pointerInput(token.id, widthPx, heightPx) {
                            detectDragGestures { change, dragAmount ->
                                change.consume()
                                val nextX = (token.xFraction * widthPx + dragAmount.x) / widthPx
                                val nextY = (token.yFraction * heightPx + dragAmount.y) / heightPx
                                onMoveToken(token.id, nextX, nextY)
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = token.label,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

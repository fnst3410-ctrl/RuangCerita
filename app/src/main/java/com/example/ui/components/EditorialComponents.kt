package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChatMessageItem
import com.example.data.FontScale
import com.example.data.StoryParagraph
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.LocalEditorialColors
import com.example.ui.theme.MonoFontFamily
import com.example.ui.theme.SerifFontFamily

@Composable
fun proseTextStyle(fontScale: FontScale): TextStyle {
    return when (fontScale) {
        FontScale.SMALL -> TextStyle(
            fontFamily = SerifFontFamily,
            fontSize = 15.5.sp,
            lineHeight = 27.sp,
        )
        FontScale.MEDIUM -> TextStyle(
            fontFamily = SerifFontFamily,
            fontSize = 17.5.sp,
            lineHeight = 31.sp,
        )
        FontScale.LARGE -> TextStyle(
            fontFamily = SerifFontFamily,
            fontSize = 19.5.sp,
            lineHeight = 35.sp,
        )
    }
}

@Composable
fun EditorialImageCard(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    caption: String? = null,
    figureNumber: String? = null,
    aspectRatio: Float = 16f / 9f,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current

    Column(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(aspectRatio)
                .border(1.dp, colors.borderHairline)
                .background(colors.cardSurface)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize(),
            )
        }

        if (!caption.isNullOrBlank() || !figureNumber.isNullOrBlank()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = buildAnnotatedString {
                    if (!figureNumber.isNullOrBlank()) {
                        withStyle(
                            SpanStyle(
                                fontFamily = MonoFontFamily,
                                fontSize = 11.sp,
                                color = colors.inkBody,
                            )
                        ) {
                            append(figureNumber)
                        }
                        if (!caption.isNullOrBlank()) {
                            append(" — ")
                        }
                    }
                    if (!caption.isNullOrBlank()) {
                        withStyle(
                            SpanStyle(
                                fontFamily = SerifFontFamily,
                                fontStyle = FontStyle.Italic,
                                fontSize = 12.5.sp,
                                color = colors.inkMuted,
                            )
                        ) {
                            append(caption)
                        }
                    }
                },
                lineHeight = 19.sp,
            )
        }
    }
}

@Composable
fun <T> EditorialSegmentedTabs(
    options: List<Pair<T, String>>,
    selected: T,
    onSelect: (T) -> Unit,
    accentActiveFor: T? = null,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current

    Row(
        modifier = modifier
            .horizontalScroll(rememberScrollState())
            .border(1.dp, colors.borderStrong)
            .background(colors.paperBackground)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        options.forEach { (value, label) ->
            val isSelected = value == selected
            val useAccent = isSelected && accentActiveFor == value
            val bgColor = when {
                useAccent -> colors.accentPressed
                isSelected -> colors.inverseSurface
                else -> colors.paperBackground
            }
            val textColor = when {
                useAccent -> colors.accentOnAccent
                isSelected -> colors.onInverseSurface
                else -> colors.inkMuted
            }

            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .background(bgColor)
                    .clickable(role = Role.Tab) { onSelect(value) }
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                    ),
                    color = textColor,
                )
            }
        }
    }
}

@Composable
fun DropCapParagraph(
    text: String,
    textStyle: TextStyle,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current
    if (text.length < 2) {
        Text(text = text, style = textStyle, color = color, modifier = modifier)
        return
    }
    val annotated = buildAnnotatedString {
        withStyle(
            SpanStyle(
                fontFamily = DisplayFontFamily,
                fontSize = (textStyle.fontSize.value * 1.9f).sp,
                fontWeight = FontWeight.Medium,
                color = colors.accent,
            )
        ) {
            append(text.first())
        }
        append(text.substring(1))
    }
    Text(
        text = annotated,
        style = textStyle,
        color = color,
        modifier = modifier,
    )
}

@Composable
fun EditorialParagraphView(
    paragraph: StoryParagraph,
    isFirstInChapter: Boolean,
    fontScale: FontScale,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
) {
    val colors = LocalEditorialColors.current
    val bodyStyle = proseTextStyle(fontScale)

    if (paragraph.isPullQuote) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        ) {
            HorizontalDivider(color = colors.borderStrong, thickness = 1.dp)
            Spacer(modifier = Modifier.height(20.dp))
            val quoted = if (paragraph.text.startsWith("“")) paragraph.text else "“${paragraph.text}”"
            Text(
                text = quoted,
                style = TextStyle(
                    fontFamily = DisplayFontFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = when (fontScale) {
                        FontScale.SMALL -> 19.sp
                        FontScale.MEDIUM -> 21.sp
                        FontScale.LARGE -> 23.sp
                    },
                    lineHeight = when (fontScale) {
                        FontScale.SMALL -> 29.sp
                        FontScale.MEDIUM -> 32.sp
                        FontScale.LARGE -> 35.sp
                    },
                ),
                color = colors.inkPrimary,
            )
            if (paragraph.quotable) {
                Spacer(modifier = Modifier.height(10.dp))
                QuoteActionRow(
                    isSaved = isSaved,
                    savedLabel = stringResource(R.string.status_quote_saved),
                    unsavedLabel = stringResource(R.string.action_save_quote),
                    onClick = onToggleSave,
                    testTag = "save_quote_${paragraph.id}",
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = colors.borderStrong, thickness = 1.dp)
        }
    } else {
        Column(modifier = Modifier.fillMaxWidth()) {
            val textColor = if (paragraph.isDialogue) colors.inkPrimary else colors.inkBody
            if (isFirstInChapter) {
                DropCapParagraph(
                    text = paragraph.text,
                    textStyle = bodyStyle,
                    color = textColor,
                )
            } else {
                Text(
                    text = paragraph.text,
                    style = bodyStyle,
                    color = textColor,
                )
            }

            if (paragraph.quotable) {
                Spacer(modifier = Modifier.height(4.dp))
                QuoteActionRow(
                    isSaved = isSaved,
                    savedLabel = stringResource(R.string.status_sentence_saved),
                    unsavedLabel = stringResource(R.string.action_save_sentence),
                    onClick = onToggleSave,
                    testTag = "save_quote_${paragraph.id}",
                )
            }
        }
    }
}

@Composable
private fun QuoteActionRow(
    isSaved: Boolean,
    savedLabel: String,
    unsavedLabel: String,
    onClick: () -> Unit,
    testTag: String,
) {
    val colors = LocalEditorialColors.current
    val tint = if (isSaved) colors.accent else colors.inkSubtle

    Row(
        modifier = Modifier
            .testTag(testTag)
            .heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(end = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = stringResource(R.string.cd_bookmark_quote),
            tint = tint,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = if (isSaved) savedLabel else unsavedLabel,
            style = MaterialTheme.typography.labelLarge.copy(
                fontSize = 12.sp,
                fontWeight = if (isSaved) FontWeight.SemiBold else FontWeight.Normal,
            ),
            color = tint,
        )
    }
}

@Composable
fun EditorialArtifactContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val colors = LocalEditorialColors.current
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        color = colors.cardSurface,
        border = BorderStroke(1.dp, colors.borderHairline),
        shape = MaterialTheme.shapes.small,
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            content()
        }
    }
}

@Composable
fun ChatBubbleList(
    messages: List<ChatMessageItem>,
    rightAlignedSender: String,
    invertRightBubble: Boolean = false,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        messages.forEach { msg ->
            val isRight = msg.sender == rightAlignedSender
            val useDarkFill = if (invertRightBubble) isRight else !isRight
            val bgColor = if (useDarkFill) colors.inverseSurface else colors.paperBackground
            val fgColor = if (useDarkFill) colors.onInverseSurface else colors.inkPrimary
            val borderColor = if (useDarkFill) colors.inverseSurface else colors.borderStrong

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = if (isRight) Arrangement.End else Arrangement.Start,
            ) {
                Surface(
                    modifier = Modifier.widthIn(max = 300.dp),
                    color = bgColor,
                    border = BorderStroke(1.dp, borderColor),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = msg.sender,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = fgColor.copy(alpha = 0.85f),
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = msg.time,
                                style = MaterialTheme.typography.labelSmall,
                                color = fgColor.copy(alpha = 0.65f),
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = msg.text,
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 21.sp),
                            color = fgColor,
                        )
                    }
                }
            }
        }
    }
}

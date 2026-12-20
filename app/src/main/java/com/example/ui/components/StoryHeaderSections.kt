package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChapterData
import com.example.data.FontScale
import com.example.data.ReadingMode
import com.example.data.STORIES_CATALOG
import com.example.data.STORY_THREE_CAST
import com.example.data.STORY_TWO_BIO
import com.example.data.STORY_TWO_CAST
import com.example.data.StoryCatalogItem
import com.example.data.StoryCharacter
import com.example.data.StoryId
import com.example.data.StoryMeta
import com.example.ui.theme.LocalEditorialColors

@Composable
fun StoryCatalogSection(
    selectedStory: StoryId,
    onSelectStory: (StoryId) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.catalog_header),
                style = MaterialTheme.typography.labelMedium,
                color = colors.inkMuted,
                modifier = Modifier.weight(1f),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.catalog_count),
                style = MaterialTheme.typography.labelSmall,
                color = colors.inkSubtle,
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(STORIES_CATALOG, key = { it.id.name }) { story ->
                StoryCatalogCard(
                    story = story,
                    isSelected = selectedStory == story.id,
                    onClick = { onSelectStory(story.id) },
                )
            }
        }
    }
}

@Composable
private fun StoryCatalogCard(
    story: StoryCatalogItem,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val colors = LocalEditorialColors.current

    Surface(
        modifier = Modifier
            .width(264.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("story_card_${story.number}"),
        color = if (isSelected) colors.cardSurface else colors.paperBackground,
        border = BorderStroke(
            width = if (isSelected) 1.5.dp else 1.dp,
            color = if (isSelected) colors.inkPrimary else colors.borderHairline,
        ),
        shape = MaterialTheme.shapes.small,
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = "Cerita ${story.number}",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                        color = colors.accent,
                    )
                    Text("·", style = MaterialTheme.typography.labelSmall, color = colors.inkSubtle)
                    Text(
                        text = story.author,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = story.statusLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.inkSubtle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.inkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = story.teaser,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.inkMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = colors.borderHairline)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = story.meta,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.inkSubtle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    val actionText = when {
                        story.isComingSoon && isSelected -> "Dilihat"
                        story.isComingSoon -> "Pratinjau"
                        isSelected -> "Dibaca"
                        else -> "Buka"
                    }
                    Text(
                        text = actionText,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = colors.inkPrimary,
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = colors.inkPrimary,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun ComingSoonSection(
    onSwitchStory: (StoryId) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        color = colors.cardSurface,
        border = BorderStroke(1.dp, colors.borderHairline),
        shape = MaterialTheme.shapes.small,
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Cerita 04",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                    color = colors.accent,
                )
                Text("·", style = MaterialTheme.typography.labelMedium, color = colors.inkSubtle)
                Text("Oleh FRHN", style = MaterialTheme.typography.labelMedium, color = colors.inkMuted)
                Text("·", style = MaterialTheme.typography.labelMedium, color = colors.inkSubtle)
                Text("Coming Soon", style = MaterialTheme.typography.labelMedium, color = colors.inkMuted)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Cerita Baru Sedang Disiapkan",
                style = MaterialTheme.typography.headlineLarge,
                color = colors.inkPrimary,
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Setelah Pertanyaan di Ujung Sore, Luka dari Rumah, dan Aku dan Kamu, edisi keempat di Ruang Cerita By FRHN sedang dalam tahap penulisan.",
                style = MaterialTheme.typography.bodyLarge,
                color = colors.inkBody,
            )

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = colors.borderHairline)
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = colors.accent,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(18.dp),
                )
                Text(
                    text = "Nantikan karya terbaru lengkap dengan ilustrasi, catatan tepi, dan arsip interaktif berikutnya dari FRHN.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkMuted,
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Button(
                onClick = { onSwitchStory(StoryId.STORY_3) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("coming_soon_read_story_3"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.inverseSurface,
                    contentColor = colors.onInverseSurface,
                ),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Baca Cerita 03: Aku dan Kamu")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                OutlinedButton(
                    onClick = { onSwitchStory(StoryId.STORY_2) },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("coming_soon_read_story_2"),
                    border = BorderStroke(1.dp, colors.borderStrong),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Text("Cerita 02", color = colors.inkPrimary)
                }
                OutlinedButton(
                    onClick = { onSwitchStory(StoryId.STORY_1) },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("coming_soon_read_story_1"),
                    border = BorderStroke(1.dp, colors.borderStrong),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Text("Cerita 01", color = colors.inkPrimary)
                }
            }
        }
    }
}

@Composable
fun HeroCoverSection(
    meta: StoryMeta,
    storyId: StoryId,
    chapterCount: Int,
    onStartReading: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = meta.category,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                color = colors.accent,
            )
            Text("·", style = MaterialTheme.typography.labelMedium, color = colors.inkSubtle)
            Text("$chapterCount Bab", style = MaterialTheme.typography.labelMedium, color = colors.inkMuted)
            Text("·", style = MaterialTheme.typography.labelMedium, color = colors.inkSubtle)
            Text(meta.totalReadTime, style = MaterialTheme.typography.labelMedium, color = colors.inkMuted)
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = meta.title,
            style = MaterialTheme.typography.displayLarge,
            color = colors.inkPrimary,
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = meta.subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = colors.inkMuted,
        )

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(16.dp))

        val creditLine = if (storyId == StoryId.STORY_2) {
            "Bio dari ${meta.author} · ${meta.perspective}"
        } else {
            "Dibikin oleh ${meta.author} · ${meta.perspective}"
        }
        Text(
            text = creditLine,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = meta.yearSpan,
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onStartReading,
            modifier = Modifier
                .heightIn(min = 48.dp)
                .testTag("hero_start_reading_button"),
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.accentPressed,
                contentColor = colors.accentOnAccent,
            ),
            shape = MaterialTheme.shapes.small,
        ) {
            Text(stringResource(R.string.action_read_chapter_one))
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Filled.ArrowDownward,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        EditorialImageCard(
            imageRes = meta.heroImageRes,
            contentDescription = meta.heroImageAlt,
            caption = meta.heroCaption,
            aspectRatio = 4f / 3f,
        )
    }
}

@Composable
fun StoryTwoBioAndCastSection(modifier: Modifier = Modifier) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = colors.cardSurface,
            border = BorderStroke(1.dp, colors.borderHairline),
            shape = MaterialTheme.shapes.small,
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = STORY_TWO_BIO.kicker,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.accent,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = STORY_TWO_BIO.name,
                    style = MaterialTheme.typography.headlineMedium,
                    color = colors.inkPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = STORY_TWO_BIO.role,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.inkMuted,
                )
                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = colors.borderHairline)
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = STORY_TWO_BIO.statement,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkBody,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = STORY_TWO_BIO.note,
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = colors.inkMuted,
                )
            }
        }

        CastListBlock(
            header = "Tokoh Utama · 3 Bersaudara & Orang Tua",
            cast = STORY_TWO_CAST,
        )
    }
}

@Composable
fun StoryThreeCastSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        CastListBlock(
            header = "Tokoh Utama · SMA Arunika Bandung (2024–2027)",
            cast = STORY_THREE_CAST,
        )
    }
}

@Composable
private fun CastListBlock(
    header: String,
    cast: List<StoryCharacter>,
) {
    val colors = LocalEditorialColors.current

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = header,
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(cast, key = { it.name }) { person ->
                Surface(
                    modifier = Modifier.width(216.dp),
                    color = colors.paperBackground,
                    border = BorderStroke(1.dp, colors.borderHairline),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = person.role,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.accent,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = person.name,
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.inkPrimary,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = person.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkMuted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ReadingPreferencesSection(
    chapters: List<ChapterData>,
    readingMode: ReadingMode,
    activeChapterIdx: Int,
    fontScale: FontScale,
    darkMode: Boolean,
    onSelectChapter: (Int) -> Unit,
    onSelectReadingMode: (ReadingMode) -> Unit,
    onSelectFontScale: (FontScale) -> Unit,
    onToggleDarkMode: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(chapters.size) { idx ->
                val chapter = chapters[idx]
                val isActive = readingMode == ReadingMode.CHAPTER && activeChapterIdx == idx
                Box(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .border(
                            width = 1.dp,
                            color = if (isActive) colors.inverseSurface else colors.borderHairline,
                        )
                        .background(if (isActive) colors.inverseSurface else colors.paperBackground)
                        .clickable(role = Role.Button) { onSelectChapter(idx) }
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                        .testTag("chapter_chip_${chapter.number}"),
                    contentAlignment = Alignment.Center,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = chapter.number,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isActive) colors.onInverseSurface.copy(alpha = 0.7f) else colors.inkSubtle,
                        )
                        Text(
                            text = "Bab ${chapter.roman}",
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                            ),
                            color = if (isActive) colors.onInverseSurface else colors.inkBody,
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            EditorialSegmentedTabs(
                options = listOf(
                    ReadingMode.CONTINUOUS to stringResource(R.string.mode_all_chapters),
                    ReadingMode.CHAPTER to stringResource(R.string.mode_per_chapter),
                ),
                selected = readingMode,
                onSelect = onSelectReadingMode,
                modifier = Modifier.testTag("reading_mode_selector"),
            )

            EditorialSegmentedTabs(
                options = listOf(
                    FontScale.SMALL to "A-",
                    FontScale.MEDIUM to "A",
                    FontScale.LARGE to "A+",
                ),
                selected = fontScale,
                onSelect = onSelectFontScale,
                modifier = Modifier.testTag("font_scale_selector"),
            )

            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .border(1.dp, colors.borderStrong)
                    .background(colors.paperBackground)
                    .clickable(role = Role.Button, onClick = onToggleDarkMode)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                    .testTag("inline_theme_toggle"),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = if (darkMode) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                        contentDescription = stringResource(R.string.cd_toggle_theme),
                        tint = colors.inkBody,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = if (darkMode) {
                            stringResource(R.string.theme_paper_mode)
                        } else {
                            stringResource(R.string.theme_dusk_mode)
                        },
                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                        color = colors.inkBody,
                    )
                }
            }
        }
    }
}

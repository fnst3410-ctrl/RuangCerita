package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.data.ArtifactType
import com.example.data.ChapterData
import com.example.data.EndingData
import com.example.data.FontScale
import com.example.data.ReadingMode
import com.example.data.StoryId
import com.example.ui.components.AraaPhoneStarArtifact
import com.example.ui.components.ComingSoonSection
import com.example.ui.components.DagoAlertArtifact
import com.example.ui.components.DialogueSubtextArtifact
import com.example.ui.components.DropCapParagraph
import com.example.ui.components.EditorialImageCard
import com.example.ui.components.EditorialParagraphView
import com.example.ui.components.ElzanChoiceClimax
import com.example.ui.components.ElzanEvidenceFolderArtifact
import com.example.ui.components.ElzanMidnightChatArtifact
import com.example.ui.components.HeroCoverSection
import com.example.ui.components.InstagramDmArtifact
import com.example.ui.components.ReadingPreferencesSection
import com.example.ui.components.SavedQuotesSheet
import com.example.ui.components.SchoolGossipChatArtifact
import com.example.ui.components.SharedPlansLedger
import com.example.ui.components.StoryCatalogSection
import com.example.ui.components.StoryThreeCastSection
import com.example.ui.components.StoryTwoBioAndCastSection
import com.example.ui.components.ThreeYearsMemoriesArtifact
import com.example.ui.components.VickyDoubleFaceArtifact
import com.example.ui.components.WeddingEnvelopeArtifact
import com.example.ui.components.proseTextStyle
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.LocalEditorialColors
import kotlinx.coroutines.launch

@Composable
fun RuangCeritaScreen(
    uiState: ReaderUiState,
    onToggleDarkMode: () -> Unit,
    onSwitchStory: (StoryId) -> Unit,
    onSelectChapter: (Int) -> Unit,
    onSelectReadingMode: (ReadingMode) -> Unit,
    onSelectFontScale: (FontScale) -> Unit,
    onSetShowEndingReveal: (Boolean) -> Unit,
    onSetQuotesDrawerOpen: (Boolean) -> Unit,
    onToggleSaveQuote: (ChapterData, String, String) -> Unit,
    onRemoveQuote: (String) -> Unit,
) {
    val colors = LocalEditorialColors.current
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val savedQuoteIds = remember(uiState.savedQuotes) {
        uiState.savedQuotes.map { it.id }.toSet()
    }

    val readProgress by remember {
        derivedStateOf {
            val totalItems = listState.layoutInfo.totalItemsCount
            if (totalItems <= 1) {
                0f
            } else {
                val visible = listState.layoutInfo.visibleItemsInfo
                val lastVisibleIndex = visible.lastOrNull()?.index ?: 0
                (lastVisibleIndex.toFloat() / (totalItems - 1).coerceAtLeast(1)).coerceIn(0f, 1f)
            }
        }
    }

    // Index of the first chapter item in LazyColumn when not in Coming Soon mode
    val firstChapterListIndex = remember(uiState.selectedStory) {
        when (uiState.selectedStory) {
            StoryId.STORY_1 -> 3 // Catalog, Hero, Preferences -> Chapters start at 3
            StoryId.STORY_2, StoryId.STORY_3 -> 4 // Catalog, Hero, Bio/Cast, Preferences -> 4
            StoryId.STORY_4 -> 1
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = colors.paperBackground,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            EditorialTopBar(
                savedCount = uiState.savedQuotes.size,
                darkMode = uiState.darkMode,
                readProgress = readProgress,
                onBrandClick = { scope.launch { listState.animateScrollToItem(0) } },
                onToggleDarkMode = onToggleDarkMode,
                onOpenQuotes = { onSetQuotesDrawerOpen(true) },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 840.dp),
            ) {
                // 0. Catalog selector
                item(key = "catalog") {
                    StoryCatalogSection(
                        selectedStory = uiState.selectedStory,
                        onSelectStory = { storyId ->
                            onSwitchStory(storyId)
                            scope.launch { listState.animateScrollToItem(0) }
                        },
                    )
                    HorizontalDivider(color = colors.borderHairline)
                }

                if (uiState.isComingSoon) {
                    item(key = "coming_soon") {
                        ComingSoonSection(
                            onSwitchStory = { storyId ->
                                onSwitchStory(storyId)
                                scope.launch { listState.animateScrollToItem(0) }
                            },
                        )
                    }
                } else {
                    // 1. Hero Cover
                    item(key = "hero_${uiState.selectedStory.name}") {
                        HeroCoverSection(
                            meta = uiState.activeMeta,
                            storyId = uiState.selectedStory,
                            chapterCount = uiState.activeChapters.size,
                            onStartReading = {
                                if (uiState.readingMode == ReadingMode.CHAPTER) {
                                    onSelectChapter(0)
                                }
                                scope.launch { listState.animateScrollToItem(firstChapterListIndex) }
                            },
                        )
                        HorizontalDivider(color = colors.borderHairline)
                    }

                    // 2. Bio / Cast strip for Story 02 & Story 03
                    if (uiState.selectedStory == StoryId.STORY_2) {
                        item(key = "story2_bio_cast") {
                            StoryTwoBioAndCastSection()
                            HorizontalDivider(color = colors.borderHairline)
                        }
                    } else if (uiState.selectedStory == StoryId.STORY_3) {
                        item(key = "story3_cast") {
                            StoryThreeCastSection()
                            HorizontalDivider(color = colors.borderHairline)
                        }
                    }

                    // 3. Quiet Reading Preferences & Chapter Rail
                    item(key = "reading_preferences") {
                        ReadingPreferencesSection(
                            chapters = uiState.activeChapters,
                            readingMode = uiState.readingMode,
                            activeChapterIdx = uiState.safeChapterIdx,
                            fontScale = uiState.fontScale,
                            darkMode = uiState.darkMode,
                            onSelectChapter = { idx ->
                                onSelectChapter(idx)
                                val targetIndex = if (uiState.readingMode == ReadingMode.CONTINUOUS) {
                                    firstChapterListIndex + idx
                                } else {
                                    firstChapterListIndex
                                }
                                scope.launch { listState.animateScrollToItem(targetIndex) }
                            },
                            onSelectReadingMode = onSelectReadingMode,
                            onSelectFontScale = onSelectFontScale,
                            onToggleDarkMode = onToggleDarkMode,
                        )
                        HorizontalDivider(color = colors.borderHairline)
                    }

                    // 4. Chapters
                    items(
                        items = uiState.visibleChapters,
                        key = { it.id },
                    ) { chapter ->
                        ChapterArticleSection(
                            chapter = chapter,
                            fontScale = uiState.fontScale,
                            savedQuoteIds = savedQuoteIds,
                            onToggleSaveQuote = { paragraphId, text ->
                                onToggleSaveQuote(chapter, paragraphId, text)
                            },
                        )
                        HorizontalDivider(color = colors.borderHairline)
                    }

                    // 5. Per Bab Navigation
                    if (uiState.readingMode == ReadingMode.CHAPTER) {
                        item(key = "chapter_nav") {
                            ChapterPagerBar(
                                currentIndex = uiState.safeChapterIdx,
                                totalChapters = uiState.activeChapters.size,
                                onPrevious = {
                                    onSelectChapter(uiState.safeChapterIdx - 1)
                                    scope.launch { listState.animateScrollToItem(firstChapterListIndex) }
                                },
                                onNext = {
                                    onSelectChapter(uiState.safeChapterIdx + 1)
                                    scope.launch { listState.animateScrollToItem(firstChapterListIndex) }
                                },
                            )
                            HorizontalDivider(color = colors.borderHairline)
                        }
                    }

                    // 6. Ending Section
                    if (uiState.showEndingSection) {
                        item(key = "ending_${uiState.selectedStory.name}") {
                            Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 20.dp)) {
                                if (uiState.selectedStory == StoryId.STORY_3) {
                                    ElzanChoiceClimax(fontScale = uiState.fontScale)
                                } else {
                                    EndingRevealCard(
                                        ending = uiState.activeEnding,
                                        isRevealed = uiState.showEndingReveal,
                                        fontScale = uiState.fontScale,
                                        onRevealChange = onSetShowEndingReveal,
                                    )
                                }
                            }
                            HorizontalDivider(color = colors.borderHairline)
                        }
                    }

                    // 7. Next Story Callout
                    item(key = "next_story_${uiState.selectedStory.name}") {
                        NextStoryCallout(
                            currentStory = uiState.selectedStory,
                            onSwitchStory = { next ->
                                onSwitchStory(next)
                                scope.launch { listState.animateScrollToItem(0) }
                            },
                        )
                        HorizontalDivider(color = colors.borderHairline)
                    }
                }

                // 8. Quiet Editorial Footer
                item(key = "footer") {
                    EditorialFooter(
                        title = if (uiState.isComingSoon) {
                            stringResource(R.string.brand_title)
                        } else {
                            uiState.activeMeta.title
                        },
                        savedCount = uiState.savedQuotes.size,
                        onOpenQuotes = { onSetQuotesDrawerOpen(true) },
                        onScrollTop = { scope.launch { listState.animateScrollToItem(0) } },
                    )
                }
            }
        }
    }

    if (uiState.quotesDrawerOpen) {
        SavedQuotesSheet(
            quotes = uiState.savedQuotes,
            onDismiss = { onSetQuotesDrawerOpen(false) },
            onRemoveQuote = onRemoveQuote,
        )
    }
}

@Composable
private fun EditorialTopBar(
    savedCount: Int,
    darkMode: Boolean,
    readProgress: Float,
    onBrandClick: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenQuotes: () -> Unit,
) {
    val colors = LocalEditorialColors.current

    Surface(
        color = colors.paperBackground,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(R.string.brand_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.inkPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button, onClick = onBrandClick)
                        .padding(vertical = 12.dp)
                        .testTag("brand_title_button"),
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onToggleDarkMode,
                        modifier = Modifier.testTag("topbar_theme_toggle"),
                    ) {
                        Icon(
                            imageVector = if (darkMode) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                            contentDescription = stringResource(R.string.cd_toggle_theme),
                            tint = colors.inkBody,
                            modifier = Modifier.size(20.dp),
                        )
                    }

                    Row(
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clickable(role = Role.Button, onClick = onOpenQuotes)
                            .padding(horizontal = 10.dp)
                            .testTag("topbar_quotes_button"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkBorder,
                            contentDescription = stringResource(R.string.cd_open_quotes),
                            tint = colors.inkPrimary,
                            modifier = Modifier.size(19.dp),
                        )
                        Text(
                            text = "$savedCount",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                            color = colors.accent,
                        )
                    }
                }
            }

            // Hairline reading depth indicator
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(colors.borderHairline)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(readProgress.coerceIn(0f, 1f))
                        .height(2.dp)
                        .background(colors.accentPressed)
                )
            }
        }
    }
}

@Composable
private fun ChapterArticleSection(
    chapter: ChapterData,
    fontScale: FontScale,
    savedQuoteIds: Set<String>,
    onToggleSaveQuote: (String, String) -> Unit,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 28.dp)
    ) {
        if (!chapter.season.isNullOrBlank()) {
            Text(
                text = chapter.season,
                style = MaterialTheme.typography.labelSmall,
                color = colors.inkMuted,
            )
            Spacer(modifier = Modifier.height(6.dp))
        }

        Text(
            text = "Bab ${chapter.number} / ${chapter.timeline} · ${chapter.location} · ${chapter.readTime}",
            style = MaterialTheme.typography.labelMedium,
            color = colors.accent,
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = chapter.title,
            style = MaterialTheme.typography.headlineLarge,
            color = colors.inkPrimary,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = chapter.subtitle,
            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
            color = colors.inkMuted,
        )

        Spacer(modifier = Modifier.height(22.dp))

        chapter.figure?.let { fig ->
            EditorialImageCard(
                imageRes = fig.imageRes,
                contentDescription = fig.alt,
                caption = fig.caption,
                figureNumber = fig.figureNumber,
                aspectRatio = if (fig.isWide) 16f / 9f else 4f / 3f,
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            chapter.paragraphs.forEachIndexed { idx, paragraph ->
                EditorialParagraphView(
                    paragraph = paragraph,
                    isFirstInChapter = idx == 0,
                    fontScale = fontScale,
                    isSaved = paragraph.id in savedQuoteIds,
                    onToggleSave = { onToggleSaveQuote(paragraph.id, paragraph.text) },
                )
            }
        }

        chapter.artifactType?.let { type ->
            Spacer(modifier = Modifier.height(14.dp))
            when (type) {
                ArtifactType.DIALOGUE_SUBTEXT -> DialogueSubtextArtifact()
                ArtifactType.PLANS_LEDGER -> SharedPlansLedger()
                ArtifactType.WEDDING_ENVELOPE -> WeddingEnvelopeArtifact()
                ArtifactType.VICKY_TWO_FACES -> VickyDoubleFaceArtifact()
                ArtifactType.ELZAN_WHATSAPP -> ElzanMidnightChatArtifact()
                ArtifactType.ELZAN_EVIDENCE_FOLDER -> ElzanEvidenceFolderArtifact()
                ArtifactType.INSTAGRAM_DM -> InstagramDmArtifact()
                ArtifactType.THREE_YEAR_MEMORIES -> ThreeYearsMemoriesArtifact()
                ArtifactType.SCHOOL_GROUP_CHAT -> SchoolGossipChatArtifact()
                ArtifactType.DAGO_ALERT -> DagoAlertArtifact()
                ArtifactType.ARAA_PHONE_STAR -> AraaPhoneStarArtifact()
            }
        }

        if (chapter.marginNotes.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider(color = colors.borderHairline)
            Spacer(modifier = Modifier.height(18.dp))
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                chapter.marginNotes.forEach { note ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 12.dp)
                    ) {
                        Text(
                            text = note.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = colors.inkMuted,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = note.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.inkPrimary,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = note.body,
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp),
                            color = colors.inkMuted,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChapterPagerBar(
    currentIndex: Int,
    totalChapters: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Bab ${currentIndex + 1} dari $totalChapters",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedButton(
                onClick = onPrevious,
                enabled = currentIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("prev_chapter_button"),
                border = BorderStroke(1.dp, colors.borderStrong),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(stringResource(R.string.action_prev_chapter))
            }

            Button(
                onClick = onNext,
                enabled = currentIndex < totalChapters - 1,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("next_chapter_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.inverseSurface,
                    contentColor = colors.onInverseSurface,
                ),
                shape = MaterialTheme.shapes.small,
            ) {
                Text(stringResource(R.string.action_next_chapter))
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun EndingRevealCard(
    ending: EndingData,
    isRevealed: Boolean,
    fontScale: FontScale,
    onRevealChange: (Boolean) -> Unit,
) {
    val colors = LocalEditorialColors.current

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colors.cardSurface,
        border = BorderStroke(1.dp, colors.borderHairline),
        shape = MaterialTheme.shapes.small,
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Text(
                text = ending.kicker,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                color = colors.accent,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = ending.title,
                style = MaterialTheme.typography.headlineMedium,
                color = colors.inkPrimary,
            )
            Spacer(modifier = Modifier.height(14.dp))

            if (!isRevealed) {
                Text(
                    text = ending.teaserParagraph,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkMuted,
                )
                Spacer(modifier = Modifier.height(18.dp))
                Button(
                    onClick = { onRevealChange(true) },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("open_ending_reveal_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colors.accentPressed,
                        contentColor = colors.accentOnAccent,
                    ),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(ending.openButtonLabel)
                }
            } else {
                Text(
                    text = ending.date,
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.inkMuted,
                )
                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = colors.borderHairline)
                Spacer(modifier = Modifier.height(16.dp))

                val bodyStyle = proseTextStyle(fontScale)
                ending.paragraphs.forEachIndexed { idx, para ->
                    if (idx == 0) {
                        DropCapParagraph(
                            text = para,
                            textStyle = bodyStyle,
                            color = colors.inkBody,
                        )
                    } else {
                        Text(
                            text = para,
                            style = bodyStyle,
                            color = colors.inkBody,
                        )
                    }
                    if (idx < ending.paragraphs.lastIndex) {
                        Spacer(modifier = Modifier.height(14.dp))
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = colors.borderHairline)
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = ending.signature,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = DisplayFontFamily,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Normal,
                        ),
                        color = colors.inkMuted,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = ending.closeButtonLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = colors.inkMuted,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clickable(role = Role.Button) { onRevealChange(false) }
                            .padding(horizontal = 8.dp, vertical = 12.dp)
                            .testTag("close_ending_reveal_button"),
                    )
                }
            }
        }
    }
}

@Composable
private fun NextStoryCallout(
    currentStory: StoryId,
    onSwitchStory: (StoryId) -> Unit,
) {
    val colors = LocalEditorialColors.current

    val (kicker, title, description, buttonLabel, targetStory) = when (currentStory) {
        StoryId.STORY_1 -> Quintuple(
            "Cerita Selanjutnya · Cerita 02 · Cerita nyata dan direkayasa",
            "Luka dari Rumah — Bio dari Izza Akmal",
            "Ketika orang yang sudah bertobat tetap dianggap bersalah, sementara pelaku sebenarnya hidup di dalam rumah sendiri.",
            "Baca Cerita 02",
            StoryId.STORY_2,
        )
        StoryId.STORY_2 -> Quintuple(
            "Cerita Selanjutnya · Cerita 03 · Tersedia Sekarang",
            "Aku dan Kamu — Tiga Tahun Bersamamu",
            "Kisah cinta pertama di SMA Arunika Bandung, pengkhianatan, kesempatan kedua, dan pilihan akhir di tanganmu.",
            "Baca Cerita 03",
            StoryId.STORY_3,
        )
        else -> Quintuple(
            "Cerita Selanjutnya · Cerita 04 · Coming Soon",
            "Cerita Baru oleh FRHN — Segera Hadir",
            "Terima kasih sudah membaca Aku dan Kamu. Kisah keempat dari Ruang Cerita By FRHN sedang disiapkan.",
            "Lihat Info Cerita 04",
            StoryId.STORY_4,
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 24.dp),
        color = colors.cardSurface,
        border = BorderStroke(1.dp, colors.borderHairline),
        shape = MaterialTheme.shapes.small,
    ) {
        Column(modifier = Modifier.padding(22.dp)) {
            Text(
                text = kicker,
                style = MaterialTheme.typography.labelMedium,
                color = if (currentStory == StoryId.STORY_3) colors.inkMuted else colors.accent,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = colors.inkPrimary,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = colors.inkMuted,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { onSwitchStory(targetStory) },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("next_story_callout_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.inverseSurface,
                    contentColor = colors.onInverseSurface,
                ),
                shape = MaterialTheme.shapes.small,
            ) {
                Text(buttonLabel)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

private data class Quintuple<A, B, C, D, E>(
    val a: A,
    val b: B,
    val c: C,
    val d: D,
    val e: E,
)

@Composable
private fun EditorialFooter(
    title: String,
    savedCount: Int,
    onOpenQuotes: () -> Unit,
    onScrollTop: () -> Unit,
) {
    val colors = LocalEditorialColors.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.inkPrimary,
        )
        Text(
            text = stringResource(R.string.footer_caption),
            style = MaterialTheme.typography.bodySmall,
            color = colors.inkMuted,
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Lihat Kutipan Tersimpan ($savedCount)",
                style = MaterialTheme.typography.labelLarge,
                color = colors.inkBody,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clickable(role = Role.Button, onClick = onOpenQuotes)
                    .padding(vertical = 12.dp)
                    .testTag("footer_quotes_button"),
            )
            Row(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clickable(role = Role.Button, onClick = onScrollTop)
                    .padding(vertical = 12.dp)
                    .testTag("footer_scroll_top_button"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowUpward,
                    contentDescription = null,
                    tint = colors.inkBody,
                    modifier = Modifier.size(16.dp),
                )
                Text(
                    text = stringResource(R.string.action_back_to_top),
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.inkBody,
                )
            }
        }
    }
}

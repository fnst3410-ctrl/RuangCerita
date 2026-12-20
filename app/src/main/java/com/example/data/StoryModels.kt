package com.example.data

import androidx.annotation.DrawableRes
import kotlinx.serialization.Serializable

enum class StoryId {
    STORY_1,
    STORY_2,
    STORY_3,
    STORY_4,
}

enum class FontScale {
    SMALL,
    MEDIUM,
    LARGE,
}

enum class ReadingMode {
    CONTINUOUS,
    CHAPTER,
}

enum class ArtifactType {
    DIALOGUE_SUBTEXT,
    PLANS_LEDGER,
    WEDDING_ENVELOPE,
    VICKY_TWO_FACES,
    ELZAN_WHATSAPP,
    ELZAN_EVIDENCE_FOLDER,
    INSTAGRAM_DM,
    THREE_YEAR_MEMORIES,
    SCHOOL_GROUP_CHAT,
    DAGO_ALERT,
    ARAA_PHONE_STAR,
}

data class StoryCatalogItem(
    val id: StoryId,
    val number: String,
    val title: String,
    val author: String,
    val statusLabel: String,
    val isComingSoon: Boolean,
    val meta: String,
    val teaser: String,
)

data class StoryMeta(
    val title: String,
    val subtitle: String,
    val author: String,
    val perspective: String,
    val category: String,
    val totalReadTime: String,
    val yearSpan: String,
    @DrawableRes val heroImageRes: Int,
    val heroImageAlt: String,
    val heroCaption: String,
)

data class StoryBio(
    val kicker: String,
    val name: String,
    val role: String,
    val statement: String,
    val note: String,
)

data class StoryCharacter(
    val name: String,
    val role: String,
    val description: String,
)

data class ChapterFigure(
    @DrawableRes val imageRes: Int,
    val alt: String,
    val caption: String,
    val isWide: Boolean,
    val figureNumber: String,
)

data class StoryParagraph(
    val id: String,
    val text: String,
    val isDialogue: Boolean = false,
    val isPullQuote: Boolean = false,
    val quotable: Boolean = false,
)

data class MarginNote(
    val id: String,
    val label: String,
    val title: String,
    val body: String,
)

data class ChapterData(
    val id: String,
    val number: String,
    val roman: String,
    val season: String? = null,
    val title: String,
    val subtitle: String,
    val timeline: String,
    val location: String,
    val readTime: String,
    val figure: ChapterFigure? = null,
    val paragraphs: List<StoryParagraph>,
    val marginNotes: List<MarginNote>,
    val artifactType: ArtifactType? = null,
)

data class EndingData(
    val kicker: String,
    val title: String,
    val date: String,
    val teaserParagraph: String,
    val openButtonLabel: String,
    val signature: String,
    val closeButtonLabel: String,
    val paragraphs: List<String>,
)

@Serializable
data class SavedQuote(
    val id: String,
    val storyTitle: String,
    val chapterTitle: String,
    val chapterRoman: String,
    val text: String,
)

data class DialogueExchange(
    val id: String,
    val speaker: String,
    val time: String,
    val spoken: String,
    val unspoken: String,
)

data class WeddingPlanItem(
    val id: String,
    val detail: String,
    val whenTogether: String,
    val onHerWeddingDay: String,
    val cameTrue: Boolean,
)

data class ChatMessageItem(
    val id: String,
    val sender: String,
    val time: String,
    val text: String,
)

data class HabitMemoryItem(
    val id: String,
    val label: String,
    val whenHappy: String,
    val nowLater: String,
)

data class InteractiveChoiceEnding(
    val id: String,
    val dialogue: String,
    val toneLabel: String,
    val sceneTitle: String,
    val paragraphs: List<String>,
    val closingLine: String,
)

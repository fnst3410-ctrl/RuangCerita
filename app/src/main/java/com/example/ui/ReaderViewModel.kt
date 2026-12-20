package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.data.ChapterData
import com.example.data.EndingData
import com.example.data.FontScale
import com.example.data.LocalPreferencesRepository
import com.example.data.ReadingMode
import com.example.data.STORY_ONE_CHAPTERS
import com.example.data.STORY_ONE_ENDING
import com.example.data.STORY_ONE_META
import com.example.data.STORY_THREE_CHAPTERS
import com.example.data.STORY_THREE_META
import com.example.data.STORY_TWO_CHAPTERS
import com.example.data.STORY_TWO_ENDING
import com.example.data.STORY_TWO_META
import com.example.data.SavedQuote
import com.example.data.StoryId
import com.example.data.StoryMeta
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ReaderUiState(
    val darkMode: Boolean = false,
    val selectedStory: StoryId = StoryId.STORY_3,
    val fontScale: FontScale = FontScale.MEDIUM,
    val readingMode: ReadingMode = ReadingMode.CONTINUOUS,
    val activeChapterIdx: Int = 0,
    val showEndingReveal: Boolean = false,
    val quotesDrawerOpen: Boolean = false,
    val savedQuotes: List<SavedQuote> = emptyList(),
) {
    val isComingSoon: Boolean get() = selectedStory == StoryId.STORY_4

    val activeMeta: StoryMeta
        get() = when (selectedStory) {
            StoryId.STORY_1 -> STORY_ONE_META
            StoryId.STORY_2 -> STORY_TWO_META
            StoryId.STORY_3, StoryId.STORY_4 -> STORY_THREE_META
        }

    val activeChapters: List<ChapterData>
        get() = when (selectedStory) {
            StoryId.STORY_1 -> STORY_ONE_CHAPTERS
            StoryId.STORY_2 -> STORY_TWO_CHAPTERS
            StoryId.STORY_3, StoryId.STORY_4 -> STORY_THREE_CHAPTERS
        }

    val activeEnding: EndingData
        get() = when (selectedStory) {
            StoryId.STORY_1 -> STORY_ONE_ENDING
            else -> STORY_TWO_ENDING
        }

    val safeChapterIdx: Int
        get() = activeChapterIdx.coerceIn(0, (activeChapters.size - 1).coerceAtLeast(0))

    val visibleChapters: List<ChapterData>
        get() = if (readingMode == ReadingMode.CONTINUOUS) {
            activeChapters
        } else {
            listOf(activeChapters[safeChapterIdx])
        }

    val showEndingSection: Boolean
        get() = readingMode == ReadingMode.CONTINUOUS || safeChapterIdx == activeChapters.lastIndex
}

class ReaderViewModel(
    private val repository: LocalPreferencesRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ReaderUiState(
            darkMode = repository.loadDarkMode(),
            savedQuotes = repository.loadSavedQuotes(),
        )
    )
    val uiState: StateFlow<ReaderUiState> = _uiState.asStateFlow()

    fun toggleDarkMode() {
        _uiState.update { current ->
            val next = !current.darkMode
            repository.saveDarkMode(next)
            current.copy(darkMode = next)
        }
    }

    fun switchStory(storyId: StoryId) {
        _uiState.update {
            it.copy(
                selectedStory = storyId,
                activeChapterIdx = 0,
                showEndingReveal = false,
            )
        }
    }

    fun selectChapter(index: Int) {
        _uiState.update { current ->
            val clamped = index.coerceIn(0, (current.activeChapters.size - 1).coerceAtLeast(0))
            current.copy(activeChapterIdx = clamped)
        }
    }

    fun setReadingMode(mode: ReadingMode) {
        _uiState.update { it.copy(readingMode = mode) }
    }

    fun setFontScale(scale: FontScale) {
        _uiState.update { it.copy(fontScale = scale) }
    }

    fun setShowEndingReveal(show: Boolean) {
        _uiState.update { it.copy(showEndingReveal = show) }
    }

    fun setQuotesDrawerOpen(open: Boolean) {
        _uiState.update { it.copy(quotesDrawerOpen = open) }
    }

    fun toggleSaveQuote(chapter: ChapterData, paragraphId: stringOrString, text: String) {
        _uiState.update { current ->
            val exists = current.savedQuotes.any { it.id == paragraphId }
            val updated = if (exists) {
                current.savedQuotes.filterNot { it.id == paragraphId }
            } else {
                current.savedQuotes + SavedQuote(
                    id = paragraphId,
                    storyTitle = current.activeMeta.title,
                    chapterTitle = chapter.title,
                    chapterRoman = chapter.roman,
                    text = text,
                )
            }
            repository.saveQuotes(updated)
            current.copy(savedQuotes = updated)
        }
    }

    fun removeQuote(id: String) {
        _uiState.update { current ->
            val updated = current.savedQuotes.filterNot { it.id == id }
            repository.saveQuotes(updated)
            current.copy(savedQuotes = updated)
        }
    }

    class Factory(private val repository: LocalPreferencesRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ReaderViewModel(repository) as T
        }
    }
}

private typealias stringOrString = String

package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.LocalPreferencesRepository
import com.example.ui.ReaderViewModel
import com.example.ui.RuangCeritaScreen
import com.example.ui.theme.RuangCeritaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = LocalPreferencesRepository(applicationContext)

        setContent {
            val viewModel: ReaderViewModel = viewModel(
                factory = ReaderViewModel.Factory(repository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(uiState.darkMode) {
                if (uiState.darkMode) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                        navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                    )
                }
            }

            RuangCeritaTheme(darkTheme = uiState.darkMode) {
                RuangCeritaScreen(
                    uiState = uiState,
                    onToggleDarkMode = viewModel::toggleDarkMode,
                    onSwitchStory = viewModel::switchStory,
                    onSelectChapter = viewModel::selectChapter,
                    onSelectReadingMode = viewModel::setReadingMode,
                    onSelectFontScale = viewModel::setFontScale,
                    onSetShowEndingReveal = viewModel::setShowEndingReveal,
                    onSetQuotesDrawerOpen = viewModel::setQuotesDrawerOpen,
                    onToggleSaveQuote = viewModel::toggleSaveQuote,
                    onRemoveQuote = viewModel::removeQuote,
                )
            }
        }
    }
}

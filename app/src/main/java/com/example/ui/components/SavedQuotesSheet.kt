package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.SavedQuote
import com.example.ui.theme.LocalEditorialColors
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedQuotesSheet(
    quotes: List<SavedQuote>,
    onDismiss: () -> Unit,
    onRemoveQuote: (String) -> Unit,
) {
    val colors = LocalEditorialColors.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    @Suppress("DEPRECATION")
    val clipboardManager = LocalClipboardManager.current
    var copiedId by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(copiedId) {
        if (copiedId != null) {
            delay(1800)
            copiedId = null
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.paperBackground,
        contentColor = colors.inkPrimary,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Catatan Pembaca · ${quotes.size} tersimpan",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = stringResource(R.string.quotes_drawer_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = colors.inkPrimary,
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_quotes_sheet_button"),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.cd_close_quotes),
                        tint = colors.inkBody,
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = colors.borderHairline)
            Spacer(modifier = Modifier.height(12.dp))

            if (quotes.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 44.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.BookmarkBorder,
                        contentDescription = null,
                        tint = colors.inkSubtle,
                        modifier = Modifier.size(32.dp),
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = stringResource(R.string.quotes_empty_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.inkPrimary,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.quotes_empty_body),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.inkMuted,
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 460.dp),
                ) {
                    itemsIndexed(quotes, key = { _, item -> item.id }) { idx, quote ->
                        Column(modifier = Modifier.padding(vertical = 14.dp)) {
                            Text(
                                text = "${quote.storyTitle} · Bab ${quote.chapterRoman} · ${quote.chapterTitle}",
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.inkMuted,
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = quote.text,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 15.sp,
                                ),
                                color = colors.inkBody,
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clickable(role = Role.Button) {
                                            clipboardManager.setText(
                                                AnnotatedString("${quote.text} — ${quote.storyTitle} (Bab ${quote.chapterRoman})")
                                            )
                                            copiedId = quote.id
                                        }
                                        .padding(end = 8.dp)
                                        .testTag("copy_quote_${quote.id}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    val isCopied = copiedId == quote.id
                                    Icon(
                                        imageVector = if (isCopied) Icons.Filled.Check else Icons.Outlined.ContentCopy,
                                        contentDescription = stringResource(R.string.cd_copy_quote),
                                        tint = if (isCopied) colors.accent else colors.inkMuted,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Text(
                                        text = if (isCopied) {
                                            stringResource(R.string.status_copied)
                                        } else {
                                            stringResource(R.string.action_copy)
                                        },
                                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                                        color = if (isCopied) colors.accent else colors.inkMuted,
                                    )
                                }

                                Row(
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clickable(role = Role.Button) { onRemoveQuote(quote.id) }
                                        .padding(end = 8.dp)
                                        .testTag("delete_quote_${quote.id}"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.DeleteOutline,
                                        contentDescription = stringResource(R.string.cd_delete_quote),
                                        tint = colors.inkMuted,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Text(
                                        text = stringResource(R.string.action_delete),
                                        style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
                                        color = colors.inkMuted,
                                    )
                                }
                            }
                        }
                        if (idx < quotes.lastIndex) {
                            HorizontalDivider(color = colors.borderHairline)
                        }
                    }
                }
            }
        }
    }
}

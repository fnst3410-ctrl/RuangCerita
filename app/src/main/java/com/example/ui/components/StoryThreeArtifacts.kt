package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AraaPhoneStarData
import com.example.data.DagoAlertChatData
import com.example.data.ELZAN_PRESET_CHOICES
import com.example.data.FontScale
import com.example.data.InstagramDmArchiveData
import com.example.data.InteractiveChoiceEnding
import com.example.data.SchoolGroupChatData
import com.example.data.THREE_YEARS_HABITS
import com.example.data.buildCustomElzanEnding
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.LocalEditorialColors

@Composable
fun InstagramDmArtifact() {
    val colors = LocalEditorialColors.current

    EditorialArtifactContainer {
        Text(
            text = InstagramDmArchiveData.HEADER,
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Pesan Pertama Malam Itu",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(16.dp))

        ChatBubbleList(
            messages = InstagramDmArchiveData.MESSAGES,
            rightAlignedSender = "Elzan",
            invertRightBubble = true,
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = InstagramDmArchiveData.FOOTER_NOTE,
            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
            color = colors.inkMuted,
        )
    }
}

@Composable
fun ThreeYearsMemoriesArtifact() {
    val colors = LocalEditorialColors.current
    var period by rememberSaveable { mutableStateOf("happy") }

    EditorialArtifactContainer {
        Text(
            text = "Arsip Tiga Tahun · 2024 – 2026",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Kebiasaan yang Pernah Jadi Kita",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))

        EditorialSegmentedTabs(
            options = listOf(
                "happy" to "Saat Masih Hangat",
                "later" to "Dua Tahun Kemudian",
            ),
            selected = period,
            onSelect = { period = it },
            accentActiveFor = "later",
            modifier = Modifier.testTag("three_years_memories_tabs"),
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colors.borderHairline)

        THREE_YEARS_HABITS.forEachIndexed { idx, item ->
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "0${idx + 1}",
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.inkSubtle,
                    )
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.inkPrimary,
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (period == "happy") item.whenHappy else item.nowLater,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 14.sp,
                        fontStyle = if (period == "happy") FontStyle.Normal else FontStyle.Italic,
                    ),
                    color = if (period == "happy") colors.inkBody else colors.accent,
                )
            }
            if (idx < THREE_YEARS_HABITS.lastIndex) {
                HorizontalDivider(color = colors.borderHairline)
            }
        }
    }
}

@Composable
fun SchoolGossipChatArtifact() {
    val colors = LocalEditorialColors.current

    EditorialArtifactContainer {
        Text(
            text = SchoolGroupChatData.GROUP_NAME,
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Obrolan yang Tak Pernah Dibalas Elzan",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Text(
            text = SchoolGroupChatData.DATE_LABEL,
            style = MaterialTheme.typography.labelSmall,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(14.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SchoolGroupChatData.MESSAGES.forEach { msg ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.paperBackground,
                    border = BorderStroke(1.dp, colors.borderHairline),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = msg.sender,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                ),
                                color = if (msg.sender == "Dimas") colors.accent else colors.inkPrimary,
                            )
                            Text(
                                text = msg.time,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.inkSubtle,
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = msg.text,
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
                            color = colors.inkBody,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = SchoolGroupChatData.STATUS_NOTE,
            style = MaterialTheme.typography.labelSmall,
            color = colors.inkMuted,
        )
    }
}

@Composable
fun DagoAlertArtifact() {
    val colors = LocalEditorialColors.current
    var showPhotoNote by rememberSaveable { mutableStateOf(false) }

    EditorialArtifactContainer {
        Text(
            text = "WhatsApp · ${DagoAlertChatData.CONTACT}",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Kabar dari Dago Pukul 20.17",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Text(
            text = DagoAlertChatData.DATE_LABEL,
            style = MaterialTheme.typography.labelSmall,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(16.dp))

        ChatBubbleList(
            messages = DagoAlertChatData.MESSAGES,
            rightAlignedSender = "Elzan",
            invertRightBubble = false,
        )

        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier
                .heightIn(min = 48.dp)
                .clickable(role = Role.Button) { showPhotoNote = !showPhotoNote }
                .padding(end = 12.dp)
                .testTag("toggle_dago_photo_note"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Outlined.PhotoCamera,
                contentDescription = null,
                tint = colors.accent,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = if (showPhotoNote) {
                    "Tutup keterangan foto Dimas"
                } else {
                    "Lihat lampiran foto dari Dimas"
                },
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
                color = colors.accent,
            )
        }

        if (showPhotoNote) {
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.paperBackground,
                border = BorderStroke(1.dp, colors.borderHairline),
                shape = MaterialTheme.shapes.small,
            ) {
                Text(
                    text = DagoAlertChatData.PHOTO_CAPTION,
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = colors.inkMuted,
                    modifier = Modifier.padding(14.dp),
                )
            }
        }
    }
}

@Composable
fun AraaPhoneStarArtifact() {
    val colors = LocalEditorialColors.current
    var tab by rememberSaveable { mutableStateOf("notification") }

    EditorialArtifactContainer {
        Text(
            text = "19 Desember 2026 · Pukul 07.16 WIB",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Dua Hal di Tangan Araa Pagi Itu",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))

        EditorialSegmentedTabs(
            options = listOf(
                "notification" to "Layar Ponsel · 07.16",
                "keychain" to "Gantungan Bintang",
            ),
            selected = tab,
            onSelect = { tab = it },
            accentActiveFor = "notification",
            modifier = Modifier.testTag("araa_phone_star_tabs"),
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = colors.paperBackground,
            border = BorderStroke(1.dp, colors.borderStrong),
            shape = MaterialTheme.shapes.small,
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                if (tab == "notification") {
                    Text(
                        text = AraaPhoneStarData.NOTIF_LABEL,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                        color = colors.accent,
                    )
                    Text(
                        text = "Pesan masuk · ${AraaPhoneStarData.NOTIF_SENDER} (${AraaPhoneStarData.NOTIF_TIME})",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = colors.borderHairline)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = AraaPhoneStarData.NOTIF_MESSAGE,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = DisplayFontFamily,
                            fontStyle = FontStyle.Italic,
                        ),
                        color = colors.inkPrimary,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = AraaPhoneStarData.NOTIF_AFTERMATH,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.inkMuted,
                    )
                } else {
                    Text(
                        text = AraaPhoneStarData.KEYCHAIN_LABEL,
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.inkMuted,
                    )
                    Text(
                        text = AraaPhoneStarData.KEYCHAIN_ORIGIN,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = colors.borderHairline)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = AraaPhoneStarData.KEYCHAIN_TITLE,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.inkPrimary,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = AraaPhoneStarData.KEYCHAIN_QUOTE,
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = colors.inkBody,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = AraaPhoneStarData.KEYCHAIN_DETAIL,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.inkMuted,
                    )
                }
            }
        }
    }
}

@Composable
fun ElzanChoiceClimax(
    fontScale: FontScale,
    modifier: Modifier = Modifier,
) {
    val colors = LocalEditorialColors.current
    var selectedChoiceId by rememberSaveable { mutableStateOf<String?>(null) }
    var submittedCustomText by rememberSaveable { mutableStateOf<String?>(null) }
    var customDialogueInput by rememberSaveable { mutableStateOf("") }

    val selectedEnding: InteractiveChoiceEnding? = when {
        selectedChoiceId == "custom" && !submittedCustomText.isNullOrBlank() ->
            buildCustomElzanEnding(submittedCustomText!!)
        selectedChoiceId != null ->
            ELZAN_PRESET_CHOICES.firstOrNull { it.id == selectedChoiceId }
        else -> null
    }

    EditorialArtifactContainer(modifier = modifier) {
        Text(
            text = "Gantung · Pukul 07.19 WIB · Kamu Memegang Kendali Elzan",
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
            color = colors.accent,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "“Jadi… aku harus anggap ini jawaban terakhir kamu?”",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Bel masuk sudah berbunyi. Nadine berdiri beberapa langkah di belakang sambil membawa dua buku, Dimas memberi isyarat dari koridor, dan Araa masih menunggu jawaban terakhir Elzan. Pilih ucapan Elzan atau tulis dialog versimu sendiri.",
            style = MaterialTheme.typography.bodyMedium,
            color = colors.inkMuted,
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (selectedEnding == null) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ELZAN_PRESET_CHOICES.forEachIndexed { idx, option ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Button) { selectedChoiceId = option.id }
                            .testTag("elzan_choice_${idx + 1}"),
                        color = colors.paperBackground,
                        border = BorderStroke(1.dp, colors.borderStrong),
                        shape = MaterialTheme.shapes.small,
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Pilihan 0${idx + 1} · ${option.toneLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.inkMuted,
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = option.dialogue,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = colors.inkPrimary,
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null,
                                tint = colors.inkSubtle,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(color = colors.borderHairline)
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Atau tulis dialog Elzan sendiri",
                style = MaterialTheme.typography.labelMedium,
                color = colors.inkMuted,
            )
            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = customDialogueInput,
                onValueChange = { customDialogueInput = it },
                placeholder = {
                    Text(
                        text = "Ketik ucapan Elzan untuk Araa...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.inkSubtle,
                    )
                },
                singleLine = false,
                maxLines = 3,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = colors.inkPrimary,
                    unfocusedBorderColor = colors.borderStrong,
                    focusedContainerColor = colors.paperBackground,
                    unfocusedContainerColor = colors.paperBackground,
                    focusedTextColor = colors.inkPrimary,
                    unfocusedTextColor = colors.inkPrimary,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("custom_elzan_dialogue_input"),
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (customDialogueInput.isNotBlank()) {
                        submittedCustomText = customDialogueInput.trim()
                        selectedChoiceId = "custom"
                    }
                },
                enabled = customDialogueInput.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("submit_custom_dialogue_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.accentPressed,
                    contentColor = colors.accentOnAccent,
                ),
                shape = MaterialTheme.shapes.small,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Kirim Dialog Elzan")
            }
        } else {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.paperBackground,
                border = BorderStroke(1.dp, colors.borderStrong),
                shape = MaterialTheme.shapes.small,
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Ucapan Elzan · ${selectedEnding.toneLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.accent,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = selectedEnding.dialogue,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = DisplayFontFamily,
                            fontStyle = FontStyle.Italic,
                        ),
                        color = colors.inkPrimary,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = colors.borderHairline)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = selectedEnding.sceneTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.inkPrimary,
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    val bodyStyle = proseTextStyle(fontScale)
                    selectedEnding.paragraphs.forEachIndexed { idx, para ->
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
                        if (idx < selectedEnding.paragraphs.lastIndex) {
                            Spacer(modifier = Modifier.height(14.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    HorizontalDivider(color = colors.borderHairline)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = selectedEnding.closingLine,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = DisplayFontFamily,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Normal,
                        ),
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Tamat · Aku dan Kamu · Ruang Cerita By FRHN",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = {
                            selectedChoiceId = null
                            submittedCustomText = null
                            customDialogueInput = ""
                        },
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("reset_elzan_choice_button"),
                        border = BorderStroke(1.dp, colors.borderStrong),
                        shape = MaterialTheme.shapes.small,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            tint = colors.inkPrimary,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Coba Pilihan Dialog Lain",
                            color = colors.inkPrimary,
                        )
                    }
                }
            }
        }
    }
}

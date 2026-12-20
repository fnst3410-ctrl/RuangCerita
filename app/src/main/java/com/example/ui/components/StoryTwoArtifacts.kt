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
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AcaMidnightChatData
import com.example.data.EvidenceFolderData
import com.example.data.VickyDoubleFaceData
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.LocalEditorialColors

@Composable
fun VickyDoubleFaceArtifact() {
    val colors = LocalEditorialColors.current
    var scene by rememberSaveable { mutableStateOf("public") }

    EditorialArtifactContainer {
        Text(
            text = "Arsip Kejadian · Hari Hilangnya Emas Pertama",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Dua Wajah di Bawah Atap yang Sama",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))

        EditorialSegmentedTabs(
            options = listOf(
                "public" to "Di Depan Keluarga",
                "secret" to "Malam di Kamarnya",
            ),
            selected = scene,
            onSelect = { scene = it },
            accentActiveFor = "secret",
            modifier = Modifier.testTag("vicky_two_faces_tabs"),
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(14.dp))

        if (scene == "public") {
            Text(
                text = "${VickyDoubleFaceData.PUBLIC_LABEL} · ${VickyDoubleFaceData.PUBLIC_TIME}",
                style = MaterialTheme.typography.labelSmall,
                color = colors.inkMuted,
            )
            Spacer(modifier = Modifier.height(12.dp))
            VickyDoubleFaceData.PUBLIC_LINES.forEachIndexed { idx, (speaker, line) ->
                Text(
                    text = speaker,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = colors.inkPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = line,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.inkBody,
                )
                if (idx < VickyDoubleFaceData.PUBLIC_LINES.lastIndex) {
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = colors.borderHairline)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        } else {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.paperBackground,
                border = BorderStroke(1.dp, colors.borderStrong),
                shape = MaterialTheme.shapes.small,
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = VickyDoubleFaceData.SECRET_TIME,
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                        color = colors.accent,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = VickyDoubleFaceData.SECRET_RECIPIENT,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = colors.borderHairline)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = VickyDoubleFaceData.SECRET_MESSAGE,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = DisplayFontFamily,
                            fontStyle = FontStyle.Italic,
                        ),
                        color = colors.inkPrimary,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = VickyDoubleFaceData.SECRET_NOTE,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.inkMuted,
                    )
                }
            }
        }
    }
}

@Composable
fun ElzanMidnightChatArtifact() {
    val colors = LocalEditorialColors.current
    var showPhotoDetail by rememberSaveable { mutableStateOf(false) }

    EditorialArtifactContainer {
        Text(
            text = "WhatsApp · ${AcaMidnightChatData.CONTACT} → Elzan",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Pesan Tengah Malam dari Rumah",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = AcaMidnightChatData.DATE_LABEL,
            style = MaterialTheme.typography.labelSmall,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(16.dp))

        ChatBubbleList(
            messages = AcaMidnightChatData.MESSAGES,
            rightAlignedSender = "Elzan",
            invertRightBubble = false,
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colors.borderHairline)
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .heightIn(min = 48.dp)
                .clickable(role = Role.Button) { showPhotoDetail = !showPhotoDetail }
                .padding(end = 12.dp)
                .testTag("toggle_aca_photo_note"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Icon(
                imageVector = Icons.Outlined.Image,
                contentDescription = null,
                tint = colors.accent,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = if (showPhotoDetail) {
                    "Sembunyikan catatan foto temuan"
                } else {
                    "Lihat catatan foto temuan Aca"
                },
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.5.sp),
                color = colors.accent,
            )
        }

        if (showPhotoDetail) {
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.paperBackground,
                border = BorderStroke(1.dp, colors.borderHairline),
                shape = MaterialTheme.shapes.small,
            ) {
                Text(
                    text = AcaMidnightChatData.PHOTO_NOTE,
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = colors.inkMuted,
                    modifier = Modifier.padding(14.dp),
                )
            }
        }
    }
}

@Composable
fun ElzanEvidenceFolderArtifact() {
    val colors = LocalEditorialColors.current
    var opened by rememberSaveable { mutableStateOf(false) }
    var tab by rememberSaveable { mutableStateOf("receipt") }

    EditorialArtifactContainer {
        if (!opened) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Arsip Bukti · Disimpan oleh Aca",
                    style = MaterialTheme.typography.labelMedium,
                    color = colors.inkMuted,
                )
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.paperBackground,
                    border = BorderStroke(1.dp, colors.borderStrong),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 26.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "Amplop Cokelat dari Kamar Aca",
                            style = MaterialTheme.typography.headlineMedium,
                            color = colors.inkPrimary,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Berisi nota pegadaian, riwayat transfer kepada Rendi, dan satu tangkapan layar pesan lama yang membongkar semuanya.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkMuted,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        HorizontalDivider(color = colors.borderHairline)
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = { opened = true },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("open_evidence_folder_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.accentPressed,
                                contentColor = colors.accentOnAccent,
                            ),
                            shape = MaterialTheme.shapes.small,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderOpen,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Buka Amplop Bukti")
                        }
                    }
                }
            }
        } else {
            Column(modifier = Modifier.fillMaxWidth()) {
                EditorialSegmentedTabs(
                    options = listOf(
                        "receipt" to "Nota Pegadaian",
                        "transfer" to "Transfer ke Rendi",
                        "message" to "Pesan Lama Vicky",
                    ),
                    selected = tab,
                    onSelect = { tab = it },
                    accentActiveFor = "message",
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Tutup amplop",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.inkMuted,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button) { opened = false }
                        .padding(vertical = 12.dp),
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.paperBackground,
                    border = BorderStroke(1.dp, colors.borderStrong),
                    shape = MaterialTheme.shapes.small,
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        when (tab) {
                            "receipt" -> {
                                Text(
                                    text = EvidenceFolderData.RECEIPT_HEADING,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = colors.inkPrimary,
                                )
                                Text(
                                    text = EvidenceFolderData.RECEIPT_CODE,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.inkMuted,
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                HorizontalDivider(color = colors.borderHairline)
                                EvidenceFolderData.RECEIPT_ITEMS.forEachIndexed { idx, (label, value) ->
                                    Column(modifier = Modifier.padding(vertical = 10.dp)) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = colors.inkMuted,
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = value,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                            color = colors.inkPrimary,
                                        )
                                    }
                                    if (idx < EvidenceFolderData.RECEIPT_ITEMS.lastIndex) {
                                        HorizontalDivider(color = colors.borderHairline)
                                    }
                                }
                            }

                            "transfer" -> {
                                Text(
                                    text = EvidenceFolderData.TRANSFER_HEADING,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = colors.inkPrimary,
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = EvidenceFolderData.TRANSFER_SUMMARY,
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp),
                                    color = colors.inkBody,
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                HorizontalDivider(color = colors.borderHairline)
                                EvidenceFolderData.TRANSFER_ENTRIES.forEachIndexed { idx, (label, value) ->
                                    Column(modifier = Modifier.padding(vertical = 10.dp)) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = colors.inkMuted,
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = value,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = colors.inkPrimary,
                                        )
                                    }
                                    if (idx < EvidenceFolderData.TRANSFER_ENTRIES.lastIndex) {
                                        HorizontalDivider(color = colors.borderHairline)
                                    }
                                }
                            }

                            else -> {
                                Text(
                                    text = EvidenceFolderData.OLD_MSG_HEADING,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = colors.inkPrimary,
                                )
                                Text(
                                    text = EvidenceFolderData.OLD_MSG_NOTE,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.inkMuted,
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                HorizontalDivider(color = colors.borderHairline)
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = EvidenceFolderData.OLD_MSG_QUOTE,
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = DisplayFontFamily,
                                        fontStyle = FontStyle.Italic,
                                        fontSize = 20.sp,
                                        lineHeight = 29.sp,
                                    ),
                                    color = colors.accent,
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = EvidenceFolderData.OLD_MSG_AFTERMATH,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colors.inkMuted,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

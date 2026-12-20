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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Drafts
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
import com.example.data.DIALOGUE_SUBTEXT_EXCHANGES
import com.example.data.SHARED_PLANS_LEDGER
import com.example.data.WeddingInvitationData
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.LocalEditorialColors

@Composable
fun DialogueSubtextArtifact() {
    val colors = LocalEditorialColors.current
    var layer by rememberSaveable { mutableStateOf("spoken") }

    EditorialArtifactContainer {
        Text(
            text = "Arsip Percakapan · 14 Oktober 2022",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Antara yang Terucap dan yang Disimpan",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))

        EditorialSegmentedTabs(
            options = listOf(
                "spoken" to "Yang Terucap",
                "unspoken" to "Yang Disimpan di Hati",
            ),
            selected = layer,
            onSelect = { layer = it },
            accentActiveFor = "unspoken",
            modifier = Modifier.testTag("dialogue_subtext_tabs"),
        )

        Spacer(modifier = Modifier.height(18.dp))
        HorizontalDivider(color = colors.borderHairline)

        DIALOGUE_SUBTEXT_EXCHANGES.forEachIndexed { idx, item ->
            Column(modifier = Modifier.padding(vertical = 14.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = item.speaker,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                        color = colors.inkPrimary,
                    )
                    Text(
                        text = item.time,
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                if (layer == "spoken") {
                    Text(
                        text = item.spoken,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.inkBody,
                    )
                } else {
                    Text(
                        text = item.unspoken,
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = colors.accent,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Kalimat aslinya: ${item.spoken}",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.inkMuted,
                    )
                }
            }
            if (idx < DIALOGUE_SUBTEXT_EXCHANGES.lastIndex) {
                HorizontalDivider(color = colors.borderHairline)
            }
        }
    }
}

@Composable
fun SharedPlansLedger() {
    val colors = LocalEditorialColors.current
    var viewMode by rememberSaveable { mutableStateOf("compare") }

    EditorialArtifactContainer {
        Text(
            text = "Catatan Ponsel · Hal-Hal Kecil Sebelum Sah",
            style = MaterialTheme.typography.labelMedium,
            color = colors.inkMuted,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Tiga Hal yang Terwujud, Satu yang Berubah",
            style = MaterialTheme.typography.titleLarge,
            color = colors.inkPrimary,
        )
        Spacer(modifier = Modifier.height(14.dp))

        EditorialSegmentedTabs(
            options = listOf(
                "compare" to "Bandingkan",
                "together" to "Saat Masih Kita",
                "wedding" to "November 2025",
            ),
            selected = viewMode,
            onSelect = { viewMode = it },
            modifier = Modifier.testTag("shared_plans_tabs"),
        )

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(color = colors.borderHairline)

        SHARED_PLANS_LEDGER.forEachIndexed { idx, item ->
            Column(modifier = Modifier.padding(vertical = 14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text(
                            text = "0${idx + 1}",
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.inkSubtle,
                        )
                        Text(
                            text = item.detail,
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                            color = colors.inkPrimary,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Icon(
                            imageVector = if (item.cameTrue) Icons.Filled.Check else Icons.Filled.Close,
                            contentDescription = null,
                            tint = if (item.cameTrue) colors.inkMuted else colors.accent,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = if (item.cameTrue) "Sesuai rencana" else "Bukan namaku",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 11.5.sp),
                            color = if (item.cameTrue) colors.inkMuted else colors.accent,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (viewMode == "compare" || viewMode == "together") {
                    Text(
                        text = "Rencana Oktober 2022",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.whenTogether,
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 14.sp),
                        color = colors.inkBody,
                    )
                }

                if (viewMode == "compare") {
                    Spacer(modifier = Modifier.height(10.dp))
                }

                if (viewMode == "compare" || viewMode == "wedding") {
                    Text(
                        text = "Kenyataan November 2025",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.inkMuted,
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.onHerWeddingDay,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 14.sp,
                            fontWeight = if (item.cameTrue) FontWeight.Normal else FontWeight.Medium,
                        ),
                        color = if (item.cameTrue) colors.inkBody else colors.accent,
                    )
                }
            }
            if (idx < SHARED_PLANS_LEDGER.lastIndex) {
                HorizontalDivider(color = colors.borderHairline)
            }
        }
    }
}

@Composable
fun WeddingEnvelopeArtifact() {
    val colors = LocalEditorialColors.current
    var isOpened by rememberSaveable { mutableStateOf(false) }
    var activeTab by rememberSaveable { mutableStateOf("card") }

    EditorialArtifactContainer {
        if (!isOpened) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Kiriman Kurir · 26 Oktober 2025",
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
                            text = "Kepada Yth.",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.inkMuted,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = WeddingInvitationData.GUEST_NAME,
                            style = MaterialTheme.typography.headlineMedium,
                            color = colors.inkPrimary,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Di tempat",
                            style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                            color = colors.inkMuted,
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        HorizontalDivider(color = colors.borderHairline)
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = { isOpened = true },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("open_wedding_envelope_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colors.accentPressed,
                                contentColor = colors.accentOnAccent,
                            ),
                            shape = MaterialTheme.shapes.small,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Drafts,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Buka Amplop Undangan")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Segel lilin perunggu masih utuh. Sentuh untuk membaca isi undangan dan pesan terakhir Nadia.",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.inkMuted,
                    textAlign = TextAlign.Center,
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxWidth()) {
                EditorialSegmentedTabs(
                    options = listOf(
                        "card" to "Kartu Undangan",
                        "message" to "Pesan Terakhir Nadia",
                    ),
                    selected = activeTab,
                    onSelect = { activeTab = it },
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Lipat kembali",
                    style = MaterialTheme.typography.labelLarge,
                    color = colors.inkMuted,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button) { isOpened = false }
                        .padding(vertical = 12.dp),
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.paperBackground,
                    border = BorderStroke(1.dp, colors.borderStrong),
                    shape = MaterialTheme.shapes.small,
                ) {
                    if (activeTab == "card") {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = "UNDANGAN PERNIKAHAN",
                                style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.6.sp),
                                color = colors.inkMuted,
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = "Dengan memohon rahmat dan ridho Tuhan Yang Maha Esa, kami bermaksud menyelenggarakan akad nikah dan ramah tamah pernikahan:",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkMuted,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                text = WeddingInvitationData.COUPLE,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontFamily = DisplayFontFamily,
                                ),
                                color = colors.inkPrimary,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = WeddingInvitationData.PARENTS_BRIDE,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkMuted,
                                textAlign = TextAlign.Center,
                            )
                            Text(
                                text = WeddingInvitationData.PARENTS_GROOM,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkMuted,
                                textAlign = TextAlign.Center,
                            )
                            Spacer(modifier = Modifier.height(18.dp))
                            HorizontalDivider(
                                modifier = Modifier.width(88.dp),
                                color = colors.borderStrong,
                            )
                            Spacer(modifier = Modifier.height(18.dp))
                            Text(
                                text = WeddingInvitationData.DATE,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = colors.inkPrimary,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = WeddingInvitationData.AKAD_TIME,
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.inkMuted,
                            )
                            Text(
                                text = WeddingInvitationData.RECEPTION_TIME,
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.inkMuted,
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = WeddingInvitationData.VENUE,
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.inkMuted,
                                textAlign = TextAlign.Center,
                            )
                        }
                    } else {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(
                                    text = "Nadia Kirana",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                                    color = colors.inkPrimary,
                                )
                                Text(
                                    text = WeddingInvitationData.SENT_AT,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = colors.inkMuted,
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            HorizontalDivider(color = colors.borderHairline)
                            Spacer(modifier = Modifier.height(14.dp))
                            WeddingInvitationData.MESSAGE_LINES.forEach { line ->
                                Text(
                                    text = line,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = colors.inkBody,
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                            Text(
                                text = WeddingInvitationData.READ_RECEIPT,
                                style = MaterialTheme.typography.labelSmall,
                                color = colors.inkMuted,
                            )
                        }
                    }
                }
            }
        }
    }
}

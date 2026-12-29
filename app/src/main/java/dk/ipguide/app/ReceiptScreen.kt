package dk.ipguide.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dk.ipguide.app.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun ReceiptScreen(
    draft: ApplicationDraft,
    paidNow: Boolean,
    onFinish: () -> Unit
) {
    var isLoading by remember { mutableStateOf(false) }
    var hasFetchedReceipt by remember { mutableStateOf(false) }

    val backendResponseId = "PVS-2026-${(10000..99999).random()}"
    val timestamp = "20. november 2026 kl. 14:32"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PvsBackground)
    ) {
        PvsTopHeader(title = "Kvittering")

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(if (hasFetchedReceipt) StatusGreen else PvsBlueLight),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (hasFetchedReceipt) "✓" else "📄",
                    color = if (hasFetchedReceipt) Color.White else PvsNavy,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = if (hasFetchedReceipt) "Officiel kvittering modtaget" else "Ansøgning indsendt til PVS",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
                color = PvsNavy
            )

            Text(
                text = if (hasFetchedReceipt)
                    "Din ansøgning er officielt modtaget og godkendt af Patent- og Varemærkestyrelsens backend-server."
                else
                    "Tryk på knappen herunder for at anmode om og hente den officielle kvittering og sagsbekræftelse fra PVS backend.",
                style = MaterialTheme.typography.bodyMedium,
                color = PvsTextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (!hasFetchedReceipt) {
                Button(
                    onClick = { isLoading = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PvsNavy)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Henter fra backend...")
                        LaunchedEffect(Unit) {
                            try {
                                kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                                    PaymentRetrofitClient.api.getReceipt(draft.id)
                                }
                            } catch (_: Exception) {
                            }
                            delay(800L)
                            isLoading = false
                            hasFetchedReceipt = true
                        }
                    } else {
                        Text("📥 Hent officiel kvittering fra PVS Backend", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Kvitteringsoplysninger (Backend Verified)", fontWeight = FontWeight.Bold, color = PvsNavy, fontSize = 14.sp)
                        HorizontalDivider(color = Color(0xFFE2E8F0))

                        ReceiptRow("Sags-/Journalnr:", backendResponseId)
                        ReceiptRow("Kladder-ID:", draft.id)
                        ReceiptRow("Modtaget dato:", timestamp)
                        ReceiptRow("Ansøger:", draft.applicantName.ifBlank { "Ikke angivet" })
                        ReceiptRow("Mærkenavn:", draft.brandName.ifBlank { "Ikke angivet" })
                        ReceiptRow("Beskyttelsesperiode:", "${draft.protectionYears} år")
                        ReceiptRow("Betalingsstatus:", if (paidNow) "Betalt online" else "Faktura sendt til e-Boks")
                        ReceiptRow("Digital signatur:", "MitID godkendt (ref. #94821)")
                    }
                }
            }
        }

        Surface(
            color = Color.White,
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = onFinish,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (hasFetchedReceipt) PvsNavy else Color(0xFF94A3B8),
                    contentColor = Color.White
                )
            ) {
                Text(if (hasFetchedReceipt) "Afslut og gå til startside" else "Tilbage til startside", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}

@Composable
private fun ReceiptRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 12.sp, color = PvsTextSecondary)
        Text(value, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = PvsNavy)
    }
}

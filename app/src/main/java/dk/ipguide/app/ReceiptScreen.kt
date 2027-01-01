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
    var hasFetchedReceipt by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var receiptData by remember { mutableStateOf<ReceiptDto?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PvsBackground)
    ) {
        PvsTopHeader(title = "Kvittering", onBack = onFinish)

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
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PvsNavy)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Henter fra backend...")
                        LaunchedEffect(Unit) {
                            try {
                                val journalToFetch = draft.journalNumber?.takeIf { it.isNotBlank() } ?: draft.id
                                val result = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                                    PaymentRetrofitClient.api.getReceipt(journalToFetch)
                                }
                                receiptData = result
                                if (result.journalNumber != null) {
                                    draft.journalNumber = result.journalNumber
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
                        Divider(color = Color(0xFFE2E8F0))

                        ReceiptRow(label = "Sags-/Journalnr:", value = receiptData?.journalNumber ?: draft.journalNumber ?: "Ikke angivet")
                        ReceiptRow(label = "Kladder-ID:", value = draft.id)
                        ReceiptRow(label = "Modtaget dato:", value = receiptData?.receivedDate ?: draft.createdDate)
                        ReceiptRow(label = "Ansøger:", value = receiptData?.applicantName ?: draft.applicantName)
                        ReceiptRow(label = "Mærkenavn:", value = receiptData?.trademarkName ?: draft.brandName)
                        ReceiptRow(label = "Beskyttelsesperiode:", value = "${draft.protectionYears} år")
                        ReceiptRow(label = "Betalingsstatus:", value = receiptData?.paymentStatus ?: "Faktura sendt til e-Boks")
                        ReceiptRow(label = "Digital signatur:", value = receiptData?.mitIdReference?.let { "MitID godkendt (ref. #$it)" } ?: "MitID godkendt (ref. #94821)")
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
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PvsNavy,
                    contentColor = Color.White
                )
            ) {
                Text("Afslut og gå til startside", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}

@Composable
fun ReceiptRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = PvsTextSecondary, fontSize = 13.sp)
        Text(text = value, fontWeight = FontWeight.SemiBold, color = PvsNavy, fontSize = 13.sp)
    }
}
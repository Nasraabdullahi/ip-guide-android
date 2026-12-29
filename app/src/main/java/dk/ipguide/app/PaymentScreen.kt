package dk.ipguide.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dk.ipguide.app.ui.theme.*

@Composable
fun PaymentScreen(
    draft: ApplicationDraft,
    onBack: () -> Unit,
    onCompletePayment: (Boolean) -> Unit
) {
    var showMitIdDialog by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val feeAmount = when (draft.category) {
        IpCategory.VAREMAERKE -> "2.000 kr."
        IpCategory.PATENT -> "3.000 kr."
        IpCategory.DESIGN -> "1.500 kr."
    }

    if (showMitIdDialog) {
        AlertDialog(
            onDismissRequest = { if (!isLoading) showMitIdDialog = false },
            confirmButton = {
                Button(
                    onClick = {
                        isLoading = true
                        onCompletePayment(false)
                    },
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(containerColor = PvsNavy)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(color = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Indsender...")
                    } else {
                        Text("Godkend med MitID")
                    }
                }
            },
            dismissButton = {
                if (!isLoading) {
                    TextButton(onClick = { showMitIdDialog = false }) {
                        Text("Annuller")
                    }
                }
            },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(color = PvsNavy, shape = RoundedCornerShape(4.dp), modifier = Modifier.size(28.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("🔒", fontSize = 14.sp)
                        }
                    }
                    Text("MitID Godkendelse", fontWeight = FontWeight.Bold, color = PvsNavy)
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Sikker identifikation påkrævet for indsendelse til Patent- og Varemærkestyrelsen.")
                    Card(colors = CardDefaults.cardColors(containerColor = PvsBlueLight), shape = RoundedCornerShape(8.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("Ansøger: ${draft.applicantName.ifBlank { "Ikke angivet" }}", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsNavy)
                            Text("Gebyr: $feeAmount (Faktura fremsendes til e-Boks)", fontSize = 12.sp, color = PvsTextSecondary)
                            Text("Identitet: Godkendt via MitID Erhverv / Privat", fontSize = 11.sp, color = StatusGreen)
                        }
                    }
                }
            },
            shape = RoundedCornerShape(16.dp)
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PvsBackground)
    ) {
        PvsTopHeader(title = "Indsendelse ${draft.id}", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "📄 ", fontSize = 22.sp)
                Text(
                    text = "Gebyr & Betal senere",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = PvsNavy
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = PvsBlueLight),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Gebyr for ${draft.category.name.lowercase()}soprettelse", fontSize = 12.sp, color = PvsTextSecondary)
                    Text(feeAmount, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = PvsNavy)
                    Text("Inkl. ${draft.protectionYears} års beskyttelse", fontSize = 11.sp, color = PvsTextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(2.dp, PvsNavy)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = PvsNavy,
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(24.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("✓", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Column {
                        Text("Betal senere (Faktura / e-Boks)", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PvsNavy)
                        Text("Modtag faktura med 14 dages betalingsfrist via e-Boks. Ingen online betaling påkrævet.", fontSize = 12.sp, color = PvsTextSecondary)
                    }
                }
            }
        }

        Surface(
            color = Color.White,
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Tilbage", fontSize = 13.sp)
                }

                Button(
                    onClick = { showMitIdDialog = true },
                    modifier = Modifier.weight(1.5f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PvsNavy,
                        contentColor = Color.White
                    )
                ) {
                    Text("Godkend med MitID ➔", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}
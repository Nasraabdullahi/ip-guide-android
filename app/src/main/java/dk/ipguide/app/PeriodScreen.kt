package dk.ipguide.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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

data class PeriodTier(
    val years: Int,
    val title: String,
    val feeDescription: String,
    val totalPrice: String
)

@Composable
fun PeriodScreen(
    draft: ApplicationDraft,
    onBack: () -> Unit,
    onNext: () -> Unit
) {
    var selectedYears by remember { mutableStateOf(draft.protectionYears) }

    val titleText = "Beskyttelsesperiode (år)"

    val tiers = when (draft.category) {
        IpCategory.PATENT -> listOf(
            PeriodTier(1, "1 år", "0 kr. (hvis ansøgningen stadig behandles)", "3.600 kr."),
            PeriodTier(5, "5 år", "Årsgebyrer betalt i alt: 5.120 kr.", "11.395 kr."),
            PeriodTier(8, "8 år", "Årsgebyrer betalt i alt: 11.530 kr.", "17.805 kr."),
            PeriodTier(10, "10 år", "Årsgebyrer betalt i alt: 17.335 kr.", "23.610 kr."),
            PeriodTier(20, "20 år (Maksimum)", "Fuld patentperiode med alle årsgebyrer", "35.000 kr.")
        )
        IpCategory.DESIGN -> listOf(
            PeriodTier(5, "5 år (1. periode)", "Standard beskyttelsesperiode", "1.500 kr."),
            PeriodTier(10, "10 år (2. periode)", "Inkl. 1. fornyelse", "3.200 kr."),
            PeriodTier(15, "15 år (3. periode)", "Inkl. 2. fornyelse", "5.500 kr."),
            PeriodTier(20, "20 år (4. periode)", "Inkl. 3. fornyelse", "8.000 kr."),
            PeriodTier(25, "25 år (Maksimum)", "Maksimal beskyttelse for design", "11.000 kr.")
        )
        IpCategory.VAREMAERKE -> listOf(
            PeriodTier(1, "1 år", "Korttidsregistrering", "400 kr."),
            PeriodTier(3, "3 år", "Kortvarig beskyttelse", "900 kr."),
            PeriodTier(5, "5 år", "Halv periode", "1.300 kr."),
            PeriodTier(8, "8 år", "Udvidet periode", "1.700 kr."),
            PeriodTier(10, "10 år (Standard)", "Standard varemærkeperiode", "2.000 kr."),
            PeriodTier(20, "20 år (Dobbeltsperiode)", "Forudbetalt for 2 perioder", "4.000 kr.")
        )
    }

    fun updateDraft() {
        draft.protectionYears = selectedYears
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PvsBackground)
    ) {
        PvsTopHeader(title = "Beskyttelsesperiode ${draft.id}", onBack = onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "⏳ ", fontSize = 22.sp)
                Text(
                    text = titleText,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = PvsNavy
                )
            }

            Text(
                text = "Vælg hvor mange år din IP-rettighed skal beskyttes, før du går til betaling.",
                style = MaterialTheme.typography.bodyMedium,
                color = PvsTextSecondary
            )

            Spacer(modifier = Modifier.height(4.dp))

            tiers.forEach { tier ->
                val isSelected = selectedYears == tier.years

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedYears = tier.years },
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) PvsBlueLight else Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) PvsNavy else PvsCardBorder)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { selectedYears = tier.years },
                                colors = RadioButtonDefaults.colors(selectedColor = PvsNavy)
                            )
                            Column {
                                Text(tier.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = PvsNavy)
                                Text(tier.feeDescription, fontSize = 11.sp, color = PvsTextSecondary)
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text("Samlet pris", fontSize = 10.sp, color = PvsTextSecondary)
                            Text(tier.totalPrice, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = PvsNavy)
                        }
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
                    onClick = {
                        updateDraft()
                        onNext()
                    },
                    modifier = Modifier.weight(1.5f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PvsNavy,
                        contentColor = Color.White
                    )
                ) {
                    Text("Gå til betaling ➔", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

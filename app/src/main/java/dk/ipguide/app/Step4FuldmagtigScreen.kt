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

@Composable
fun Step4FuldmagtigScreen(
    draft: ApplicationDraft,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onSaveDraft: () -> Unit
) {
    var hasRepresentative by remember { mutableStateOf(draft.hasRepresentative) }
    var representativeName by remember { mutableStateOf(draft.representativeName) }
    var representativeEmail by remember { mutableStateOf(draft.representativeEmail) }
    var representativePhone by remember { mutableStateOf(draft.representativePhone) }

    var hasCorrespondence by remember { mutableStateOf(draft.hasCorrespondenceAddress) }
    var correspondenceName by remember { mutableStateOf(draft.correspondenceName) }
    var correspondenceAddress by remember { mutableStateOf(draft.correspondenceAddress) }
    var correspondenceEmail by remember { mutableStateOf(draft.correspondenceEmail) }

    fun updateDraftState() {
        draft.hasRepresentative = hasRepresentative
        draft.representativeName = representativeName
        draft.representativeEmail = representativeEmail
        draft.representativePhone = representativePhone

        draft.hasCorrespondenceAddress = hasCorrespondence
        draft.correspondenceName = correspondenceName
        draft.correspondenceAddress = correspondenceAddress
        draft.correspondenceEmail = correspondenceEmail
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PvsBackground)
    ) {
        PvsTopHeader(title = "Kladde ${draft.id}", onBack = onBack)

        PvsStepperBar(currentStep = 4)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "⚖️ ", fontSize = 20.sp)
                    Text(
                        text = "4. Fuldmægtig & Brevmodtager",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PvsNavy
                    )
                }
            }

            Text(
                text = "Vælg om ansøgningen håndteres af en fuldmægtig, eller om der skal angives en separat korrespondanceadresse (brevmodtager).",
                style = MaterialTheme.typography.bodyMedium,
                color = PvsTextSecondary
            )

            // --- Option 1: Fuldmægtig ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { hasRepresentative = !hasRepresentative },
                colors = CardDefaults.cardColors(
                    containerColor = if (hasRepresentative) PvsBlueLight else Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (hasRepresentative) PvsNavy else PvsCardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = hasRepresentative,
                        onCheckedChange = { hasRepresentative = it },
                        colors = CheckboxDefaults.colors(checkedColor = PvsNavy)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Brug fuldmægtig / agent",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = PvsNavy
                        )
                        Text(
                            text = "Advokat eller patentrådgiver som repræsenterer ansøger",
                            fontSize = 11.sp,
                            color = PvsTextSecondary
                        )
                    }
                }
            }

            if (hasRepresentative) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, end = 12.dp, bottom = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Fuldmægtigs navn / Virksomhed *", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsTextPrimary)
                    OutlinedTextField(
                        value = representativeName,
                        onValueChange = { representativeName = it },
                        placeholder = { Text("F.eks. Advokatfirmaet Jensen & Co.") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )

                    Text("Fuldmægtigs e-mail *", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsTextPrimary)
                    OutlinedTextField(
                        value = representativeEmail,
                        onValueChange = { representativeEmail = it },
                        placeholder = { Text("F.eks. raadgiver@advokat.dk") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )

                    Text("Fuldmægtigs telefon", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsTextPrimary)
                    OutlinedTextField(
                        value = representativePhone,
                        onValueChange = { representativePhone = it },
                        placeholder = { Text("F.eks. +45 12345678") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // --- Option 2: Brevmodtager / Korrespondanceadresse ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { hasCorrespondence = !hasCorrespondence },
                colors = CardDefaults.cardColors(
                    containerColor = if (hasCorrespondence) PvsBlueLight else Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (hasCorrespondence) PvsNavy else PvsCardBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = hasCorrespondence,
                        onCheckedChange = { hasCorrespondence = it },
                        colors = CheckboxDefaults.colors(checkedColor = PvsNavy)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "Brug separat brevmodtager (korrespondanceadresse)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = PvsNavy
                        )
                        Text(
                            text = "Modtag post og svar fra PVS på en anden adresse",
                            fontSize = 11.sp,
                            color = PvsTextSecondary
                        )
                    }
                }
            }

            if (hasCorrespondence) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 12.dp, end = 12.dp, bottom = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("Brevmodtager navn / Modtager *", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsTextPrimary)
                    OutlinedTextField(
                        value = correspondenceName,
                        onValueChange = { correspondenceName = it },
                        placeholder = { Text("F.eks. C/O Revisor Hansen") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )

                    Text("Korrespondanceadresse *", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsTextPrimary)
                    OutlinedTextField(
                        value = correspondenceAddress,
                        onValueChange = { correspondenceAddress = it },
                        placeholder = { Text("F.eks. Strandvejen 100, 2900 Hellerup") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )

                    Text("Korrespondance e-mail", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = PvsTextPrimary)
                    OutlinedTextField(
                        value = correspondenceEmail,
                        onValueChange = { correspondenceEmail = it },
                        placeholder = { Text("F.eks. post@revisor.dk") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
                    )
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
                    onClick = {
                        updateDraftState()
                        onBack()
                    },
                    modifier = Modifier.weight(0.8f).height(48.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Tilbage", fontSize = 13.sp)
                }

                OutlinedButton(
                    onClick = {
                        updateDraftState()
                        onSaveDraft()
                    },
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = PvsNavy)
                ) {
                    Text("Gem kladde", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                }

                Button(
                    onClick = {
                        updateDraftState()
                        onNext()
                    },
                    modifier = Modifier.weight(1.2f).height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PvsNavy,
                        contentColor = Color.White
                    )
                ) {
                    Text("Næste: Validering ➔", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }
        }
    }
}

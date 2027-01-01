package dk.ipguide.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dk.ipguide.app.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun Step3AnsogerScreen(
    draft: ApplicationDraft,
    onBack: () -> Unit,
    onNext: () -> Unit,
    onSaveDraft: () -> Unit
) {
    var applicantType by remember { mutableStateOf(draft.applicantType) }
    var name by remember { mutableStateOf(draft.applicantName) }
    var cvrNumber by remember { mutableStateOf(draft.cvrNumber) }
    var email by remember { mutableStateOf(draft.applicantEmail) }
    var hasRepresentative by remember { mutableStateOf(draft.hasRepresentative) }
    var representativeName by remember { mutableStateOf(draft.representativeName) }
    var representativeEmail by remember { mutableStateOf(draft.representativeEmail) }
    var representativePhone by remember { mutableStateOf(draft.representativePhone) }

    var cvrStatusMessage by remember { mutableStateOf<String?>(null) }
    var isCvrError by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()


    // Parse existing address
    var street by remember { mutableStateOf("") }
    var postalCode by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var isAutoCityFound by remember { mutableStateOf(false) }

    LaunchedEffect(draft.applicantAddress) {
        if (draft.applicantAddress.isNotBlank()) {
            val parts = draft.applicantAddress.split(", ")
            if (parts.size >= 2) {
                street = parts[0]
                val postParts = parts[1].split(" ")
                if (postParts.isNotEmpty()) {
                    postalCode = postParts[0]
                    city = postParts.drop(1).joinToString(" ")
                }
            } else {
                street = draft.applicantAddress
            }
        }
    }

    var showError by remember { mutableStateOf(false) }

    var helpTitle by remember { mutableStateOf<String?>(null) }
    var helpDesc by remember { mutableStateOf<String?>(null) }
    var helpExample by remember { mutableStateOf<String?>(null) }

    fun isEmailValid(emailStr: String): Boolean {
        val trimmed = emailStr.trim()
        if (trimmed.isBlank() || !trimmed.contains("@")) return false
        val parts = trimmed.split("@")
        if (parts.size != 2) return false
        val local = parts[0]
        val domain = parts[1]
        return local.isNotBlank() && domain.contains(".") && domain.substringAfterLast(".").length >= 2
    }

    fun updateDraftState() {
        draft.applicantType = applicantType
        draft.applicantName = name
        draft.cvrNumber = cvrNumber
        val fullAddress = if (street.isNotBlank() || postalCode.isNotBlank() || city.isNotBlank()) {
            "$street, $postalCode $city".trim().removePrefix(", ").removeSuffix(", ")
        } else {
            ""
        }
        draft.applicantAddress = fullAddress
        draft.applicantEmail = email
        draft.hasRepresentative = hasRepresentative
        draft.representativeName = representativeName
        draft.representativeEmail = representativeEmail
        draft.representativePhone = representativePhone
    }

    if (helpTitle != null && helpDesc != null) {
        HelpDialog(
            title = helpTitle!!,
            description = helpDesc!!,
            example = helpExample,
            onDismiss = {
                helpTitle = null
                helpDesc = null
                helpExample = null
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PvsBackground)
    ) {
        PvsTopHeader(title = "Kladde ${draft.id}", onBack = onBack)

        PvsStepperBar(currentStep = 4) // Note: Step 4 visually is Kontakt

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "👤 ", fontSize = 20.sp)
                    Text(
                        text = "3. Ansøgeroplysninger",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = PvsNavy
                    )
                }

                Text(
                    text = "ⓘ Hvem er ansøger?",
                    fontSize = 11.sp,
                    color = PvsNavy,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable {
                        helpTitle = "Ansøgeroplysninger"
                        helpDesc =
                            "Det navn, CVR og den adresse, som varemærket skal registreres på. For virksomheder slås navnet og adressen automatisk op i CVR-registeret."
                        helpExample =
                            "Privatperson: 'Maria Jensen'\nVirksomheder (f.eks. CVR 10150817): 'LEGO System A/S'"
                    }
                )
            }

            Text(
                text = "Vælg om ansøger er en privatperson eller en virksomhed.",
                style = MaterialTheme.typography.bodyMedium,
                color = PvsTextSecondary
            )

            // Applicant Type (Privatperson vs Virksomhed)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(
                            width = if (applicantType == ApplicantType.PRIVATPERSON) 2.dp else 1.dp,
                            color = if (applicantType == ApplicantType.PRIVATPERSON) PvsNavy else PvsCardBorder,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clickable {
                            applicantType = ApplicantType.PRIVATPERSON
                            cvrStatusMessage = null
                            isCvrError = false
                            showError = false
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (applicantType == ApplicantType.PRIVATPERSON) PvsBlueLight else Color.White
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "👤", fontSize = 18.sp)
                        Column {
                            Text(
                                text = "Privatperson",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = PvsNavy
                            )
                            Text("Personlig ejer", fontSize = 10.sp, color = PvsTextSecondary)
                        }
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .border(
                            width = if (applicantType == ApplicantType.VIRKSOMHED) 2.dp else 1.dp,
                            color = if (applicantType == ApplicantType.VIRKSOMHED) PvsNavy else PvsCardBorder,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clickable {
                            applicantType = ApplicantType.VIRKSOMHED
                            showError = false
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = if (applicantType == ApplicantType.VIRKSOMHED) PvsBlueLight else Color.White
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "🏢", fontSize = 18.sp)
                        Column {
                            Text(
                                text = "Virksomhed",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = PvsNavy
                            )
                            Text("Slås op i CVR", fontSize = 10.sp, color = PvsTextSecondary)
                        }
                    }
                }
            }

            if (showError) {
                Surface(
                    color = StatusRedBg,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "⚠️ Udfyld venligst alle obligatoriske felter med et gyldigt CVR-nummer og e-mail format.",
                        color = StatusRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            // FOR VIRKSOMHED: CVR-nummer
            if (applicantType == ApplicantType.VIRKSOMHED) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "CVR-nummer (8 cifre) *",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PvsTextPrimary
                )
                OutlinedTextField(
                    value = cvrNumber,
                    onValueChange = { input ->
                        if (input.length <= 8 && input.all { it.isDigit() }) {
                            cvrNumber = input
                            draft.cvrNumber = input
                            showError = false

                            if (input.length == 8) {
                                cvrStatusMessage = "⏳ Slår CVR op i backend..."
                                isCvrError = false
                                isLoading = true
                                coroutineScope.launch {
                                    try {
                                        val company = kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                                            RetrofitClient.api.getCompanyByCvr(input)
                                        }
                                        if (!company.name.isNullOrBlank()) {
                                            name = company.name
                                            draft.applicantName = company.name
                                            cvrStatusMessage = "⚡ Virksomhed fundet: ${company.name}"
                                            isCvrError = false
                                            if (!company.address.isNullOrBlank()) {
                                                street = company.address!!
                                            }
                                            company.postalCode?.let { postalCode = it.toString() }
                                            if (!company.city.isNullOrBlank()) {
                                                city = company.city!!
                                            }
                                        } else {
                                            cvrStatusMessage = "⚠️ CVR-nummer ikke fundet i registeret"
                                            isCvrError = true
                                        }
                                    } catch (e: Exception) {
                                        cvrStatusMessage = "⚠️ Kunne ikke slå CVR op: ${e.localizedMessage}"
                                        isCvrError = true
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            } else {
                                cvrStatusMessage = null
                                isCvrError = false
                            }
                        }
                    },
                    placeholder = { Text("F.eks. 10150817 (LEGO) eller 38268370 (PVS)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = isCvrError,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                if (cvrStatusMessage != null) {
                    Surface(
                        color = if (isCvrError) StatusRedBg else StatusGreenBg,
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = cvrStatusMessage!!,
                            color = if (isCvrError) StatusRed else StatusGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                } else {
                    Text(
                        text = "ⓘ Skriv 8-cifret CVR for automatisk at hente virksomhedens navn og adresse",
                        fontSize = 11.sp,
                        color = PvsTextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))


                Text(
                    text = "Virksomhedsnavn * (fra CVR)",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PvsTextPrimary
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        showError = false
                    },
                    placeholder = { Text("Indtast CVR ovenfor for automatisk udfyldelse") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
            } else {
                // FOR PRIVATPERSON: Fulde Navn
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Fulde Navn *",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PvsTextPrimary
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        showError = false
                    },
                    placeholder = { Text("F.eks. Maria Jensen") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
            }

            Spacer(modifier = Modifier.height(2.dp))

            // Vej og husnummer
            Text(
                text = "Vejnavn og nummer *",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = PvsTextPrimary
            )
            OutlinedTextField(
                value = street,
                onValueChange = {
                    street = it
                    showError = false
                },
                placeholder = { Text("F.eks. Hovedgaden 12, 1. th.") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            // Postnummer & By
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(0.4f)) {
                    Text(
                        text = "Postnr. *",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = PvsTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = postalCode,
                        onValueChange = { input ->
                            if (input.length <= 4 && input.all { it.isDigit() }) {
                                postalCode = input
                                showError = false
                                if (input.length == 4) {
                                    coroutineScope.launch {
                                        try {
                                            val res = RetrofitClient.api.getCityByPostalCode(input)
                                            if (res.city != null) {
                                                city = res.city
                                                isAutoCityFound = true
                                            }
                                        } catch (e: Exception) {
                                            e.printStackTrace()
                                        }
                                    }
                                } else {
                                    isAutoCityFound = false
                                }
                            }
                        },
                        placeholder = { Text("2100") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )
                }

                Column(modifier = Modifier.weight(0.6f)) {
                    Text(
                        text = "By *",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = PvsTextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = city,
                        onValueChange = {
                            city = it
                            showError = false
                        },
                        placeholder = { Text("København Ø") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        )
                    )
                }
            }

            if (isAutoCityFound && city.isNotBlank() && applicantType == ApplicantType.PRIVATPERSON) {
                Surface(
                    color = StatusGreenBg,
                    shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "⚡ By automatisk fundet: $city",
                        color = StatusGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            // E-mail
            Text(
                text = "E-mailadresse *",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = PvsTextPrimary
            )
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    showError = false
                },
                placeholder = { Text("F.eks. maria@eksempel.dk") },
                isError = email.isNotBlank() && !isEmailValid(email),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            if (email.isNotBlank() && !isEmailValid(email)) {
                Text(
                    text = "⚠️ Indtast et gyldigt e-mail format (f.eks. navn@domæne.dk)",
                    fontSize = 11.sp,
                    color = StatusRed,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Fuldmægtig Sektion
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { hasRepresentative = !hasRepresentative },
                colors = CardDefaults.cardColors(
                    containerColor = if (hasRepresentative) PvsBlueLight else Color.White
                ),
                shape = RoundedCornerShape(10.dp),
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
                            text = "Brug fuldmægtig / agent (valgfrit)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = PvsNavy
                        )
                        Text(
                            text = "Vælg hvis en advokat eller patentrådgiver håndterer sagen",
                            fontSize = 11.sp,
                            color = PvsTextSecondary
                        )
                    }
                }
            }

            if (hasRepresentative) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Fuldmægtigs navn / Virksomhed",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PvsTextPrimary
                )
                OutlinedTextField(
                    value = representativeName,
                    onValueChange = { representativeName = it },
                    placeholder = { Text("F.eks. Advokatfirmaet Jensen & Co.") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Text(
                    text = "Fuldmægtigs e-mail",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PvsTextPrimary
                )
                OutlinedTextField(
                    value = representativeEmail,
                    onValueChange = { representativeEmail = it },
                    placeholder = { Text("F.eks. raadgiver@advokat.dk") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Text(
                    text = "Fuldmægtigs telefon",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = PvsTextPrimary
                )
                OutlinedTextField(
                    value = representativePhone,
                    onValueChange = { representativePhone = it },
                    placeholder = { Text("F.eks. +45 12345678") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )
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
                        val isCvrOk =
                            applicantType == ApplicantType.PRIVATPERSON ||
                                    (cvrNumber.length == 8 && cvrNumber.all { it.isDigit() })

                        if (
                            name.isBlank() ||
                            street.isBlank() ||
                            postalCode.isBlank() ||
                            city.isBlank() ||
                            !isEmailValid(email) ||
                            !isCvrOk
                        ) {
                            showError = true
                        } else {
                            updateDraftState()
                            isLoading = true

                            coroutineScope.launch {
                                try {
                                    val payload = ApplicantDto(
                                        id = null,
                                        name = name.trim(),
                                        address = draft.applicantAddress,
                                        email = email.trim()
                                    )

                                    val createdApplicant =
                                        RetrofitClient.api.createApplicant(payload)

                                    val applicantId = createdApplicant.id

                                    if (applicantId == null || applicantId <= 0) {
                                        throw Exception("Ansøgerens ID blev ikke modtaget fra API'et.")
                                    }

                                    // Gem ansøgerens database-ID
                                    draft.applicantId = applicantId

                                    // Gå videre til næste skærm
                                    onNext()

                                } catch (e: Exception) {
                                    e.printStackTrace()
                                    showError = true
                                } finally {
                                    isLoading = false
                                }
                            }
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier
                        .weight(1.2f)
                        .height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PvsNavy,
                        contentColor = Color.White
                    )
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    } else {
                        Text(
                            "Validering ➔",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}


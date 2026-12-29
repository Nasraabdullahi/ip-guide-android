package dk.ipguide.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import dk.ipguide.app.ui.theme.IPGuideTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

enum class Screen {
    HOME,
    STEP_1_OPLYSNINGER,
    STEP_2_KLASSER,
    STEP_3_ANSOGER,
    STEP_4_FULDMAEGTIG,
    STEP_5_VALIDERING,
    STEP_6_OVERSIGT,
    STEP_7_BESKYTTELSEPERIODE,
    STEP_8_BETALING,
    STEP_9_KVITTERING,
    IP_RIGHTS
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            IPGuideTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IpGuideScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun IpGuideScreen(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    val savedDrafts = remember { mutableStateListOf<ApplicationDraft>() }
    var activeDraft by remember { mutableStateOf<ApplicationDraft?>(null) }
    var paidNow by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val backgroundScope = remember { CoroutineScope(Dispatchers.IO + SupervisorJob()) }

    fun saveActiveDraft() {
        activeDraft?.let { draft ->
            val index = savedDrafts.indexOfFirst { it.id == draft.id }
            if (index >= 0) {
                savedDrafts[index] = draft
            } else {
                savedDrafts.add(draft)
            }
            Toast.makeText(context, "Kladde ${draft.id} gemt lokalt", Toast.LENGTH_SHORT).show()
        }
    }

    Box(modifier = modifier) {
        when (currentScreen) {
            Screen.HOME -> HomeScreen(
                savedDrafts = savedDrafts,
                onStartNewApplication = { category ->
                    val newDraft = ApplicationDraft(
                        category = category,
                        status = DraftStatus.UNDER_UDARBEJDELSE
                    )
                    savedDrafts.add(newDraft)
                    activeDraft = newDraft
                    currentScreen = Screen.STEP_1_OPLYSNINGER
                },
                onOpenDraft = { draft ->
                    activeDraft = draft
                    currentScreen = Screen.STEP_6_OVERSIGT
                },
                onShowIpRights = { currentScreen = Screen.IP_RIGHTS }
            )

            Screen.STEP_1_OPLYSNINGER -> activeDraft?.let { draft ->
                Step1OplysningerScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.HOME },
                    onNext = { currentScreen = Screen.STEP_2_KLASSER },
                    onSaveDraft = {
                        saveActiveDraft()
                        currentScreen = Screen.HOME
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_2_KLASSER -> activeDraft?.let { draft ->
                Step2KlasserScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_1_OPLYSNINGER },
                    onNext = { currentScreen = Screen.STEP_3_ANSOGER },
                    onSaveDraft = {
                        saveActiveDraft()
                        currentScreen = Screen.HOME
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_3_ANSOGER -> activeDraft?.let { draft ->
                Step3AnsogerScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_2_KLASSER },
                    onNext = { currentScreen = Screen.STEP_4_FULDMAEGTIG },
                    onSaveDraft = {
                        saveActiveDraft()
                        currentScreen = Screen.HOME
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_4_FULDMAEGTIG -> activeDraft?.let { draft ->
                Step4FuldmagtigScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_3_ANSOGER },
                    onNext = { currentScreen = Screen.STEP_5_VALIDERING },
                    onSaveDraft = {
                        saveActiveDraft()
                        currentScreen = Screen.HOME
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_5_VALIDERING -> activeDraft?.let { draft ->
                ValideringScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_4_FULDMAEGTIG },
                    onGoToStep1 = { currentScreen = Screen.STEP_1_OPLYSNINGER },
                    onGoToStep2 = { currentScreen = Screen.STEP_2_KLASSER },
                    onGoToStep3 = { currentScreen = Screen.STEP_3_ANSOGER },
                    onNext = { currentScreen = Screen.STEP_6_OVERSIGT },
                    onSaveDraft = {
                        saveActiveDraft()
                        currentScreen = Screen.HOME
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_6_OVERSIGT -> activeDraft?.let { draft ->
                OversigtScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_5_VALIDERING },
                    onGoToStep1 = { currentScreen = Screen.STEP_1_OPLYSNINGER },
                    onGoToStep2 = { currentScreen = Screen.STEP_2_KLASSER },
                    onGoToStep3 = { currentScreen = Screen.STEP_3_ANSOGER },
                    onSaveDraft = {
                        saveActiveDraft()
                        currentScreen = Screen.HOME
                    },
                    onProceedToPayment = {
                        currentScreen = Screen.STEP_7_BESKYTTELSEPERIODE
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_7_BESKYTTELSEPERIODE -> activeDraft?.let { draft ->
                PeriodScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_6_OVERSIGT },
                    onNext = { currentScreen = Screen.STEP_8_BETALING }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_8_BETALING -> activeDraft?.let { draft ->
                PaymentScreen(
                    draft = draft,
                    onBack = { currentScreen = Screen.STEP_7_BESKYTTELSEPERIODE },
                    onCompletePayment = { isPaidNow ->
                        paidNow = isPaidNow
                        backgroundScope.launch {
                            try {
                                val applicantPayload = ApplicantDto(
                                    id = null,
                                    name = draft.applicantName.ifBlank { "Ukendt ansøger" },
                                    cvrNumber = draft.cvrNumber.ifBlank { null },
                                    address = draft.applicantAddress.ifBlank { "Uden adresse" },
                                    email = draft.applicantEmail.ifBlank { "ansoeger@ipguide.dk" }
                                )
                                val createdApplicant = RetrofitClient.api.createApplicant(applicantPayload)
                                val applicantId = createdApplicant.id 
                                    ?: throw IllegalStateException("Kunne ikke oprette ansøger (intet ID modtaget fra IP Guide API)")

                                val calendar = java.util.Calendar.getInstance()
                                calendar.add(java.util.Calendar.YEAR, draft.protectionYears)
                                val sdf = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                                val expiryDateStr = sdf.format(calendar.time)

                                val ipRightsObj = when (draft.category) {
                                    IpCategory.PATENT -> IpRightsDto(
                                        type = "Patent",
                                        name = draft.brandName.ifBlank { "Patent ansøgning" },
                                        description = draft.description,
                                        guideText = "Beskyttelse af teknisk opfindelse.",
                                        owner = draft.applicantName,
                                        patentNumber = "PAT-${(10000..99999).random()}",
                                        expiryDate = expiryDateStr
                                    )
                                    IpCategory.DESIGN -> IpRightsDto(
                                        type = "Design",
                                        name = draft.brandName.ifBlank { "Design ansøgning" },
                                        description = draft.description,
                                        guideText = "Beskyttelse af produkts udseende.",
                                        owner = draft.applicantName,
                                        designNumber = "DES-${(10000..99999).random()}",
                                        productType = "Produkt",
                                        expiryDate = expiryDateStr
                                    )
                                    IpCategory.VAREMAERKE -> IpRightsDto(
                                        type = "Trademark",
                                        name = draft.brandName.ifBlank { "Varemærke ansøgning" },
                                        description = draft.description,
                                        guideText = "Beskyttelse af varemærke og kendetegn.",
                                        owner = draft.applicantName,
                                        brandName = draft.brandName,
                                        registrationNumber = "TM-${(10000..99999).random()}"
                                    )
                                }

                                val shortTrademarkType = when {
                                    draft.category == IpCategory.PATENT -> "Patent"
                                    draft.category == IpCategory.DESIGN -> "Design"
                                    draft.brandType.contains("Figur", ignoreCase = true) -> "Figurmærke"
                                    draft.brandType.contains("Kombination", ignoreCase = true) -> "Kombinationsmærke"
                                    else -> "Ordmærke"
                                }

                                val dto = TrademarkApplicationDto(
                                    id = null,
                                    applicantId = applicantId,
                                    status = "Klar til eksport",
                                    trademarkName = draft.brandName.ifBlank { "Uden navn" },
                                    trademarkType = shortTrademarkType,
                                    imagePath = draft.logoFileName,
                                    applicant = createdApplicant.copy(id = 0),
                                    applicationClasses = emptyList(),
                                    ipRights = ipRightsObj
                                )
                                val createdApp = RetrofitClient.api.createTrademarkApplication(dto)
                                val applicationId = createdApp.id?.toString() 
                                    ?: throw IllegalStateException("Kunne ikke oprette ansøgning (intet ID modtaget fra IP Guide API)")

                                val paymentRequest = PaymentRequestDto(
                                    applicationId = applicationId,
                                    applicantName = draft.applicantName.ifBlank { "Ansøger" },
                                    amount = 0.0,
                                    category = draft.category.name,
                                    protectionYears = draft.protectionYears,
                                    isPaidNow = false
                                )
                                PaymentRetrofitClient.api.createInvoice(paymentRequest)

                                kotlinx.coroutines.withContext(Dispatchers.Main) {
                                    currentScreen = Screen.STEP_9_KVITTERING
                                }

                            } catch (e: Exception) {
                                e.printStackTrace()
                                kotlinx.coroutines.withContext(Dispatchers.Main) {
                                    Toast.makeText(context, "Fejl ved indsendelse: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.STEP_9_KVITTERING -> activeDraft?.let { draft ->
                ReceiptScreen(
                    draft = draft,
                    paidNow = paidNow,
                    onFinish = {
                        savedDrafts.remove(draft)
                        activeDraft = null
                        currentScreen = Screen.HOME
                    }
                )
            } ?: run { currentScreen = Screen.HOME }

            Screen.IP_RIGHTS -> IpRightsScreen(
                onBack = { currentScreen = Screen.HOME }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun IpGuidePreview() {
    IPGuideTheme {
        IpGuideScreen()
    }
}
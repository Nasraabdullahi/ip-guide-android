# IPGuide - Dybdegående Arkitektur- og Filoversigt

Dette dokument giver en dybdegående, teknisk gennemgang af samtlige kildefiler i **IPGuide**-applikationen til Android, udviklet med Jetpack Compose til Patent- og Varemærkestyrelsen (PVS).

---

## 1. Overordnet Arkitektur & Navigation

### [MainActivity.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/MainActivity.kt)
- **Ansvar:** Appens indgangspunkt (`ComponentActivity`) og centrale navigationsmotor.
- **Tekniske detaljer:**
  - Definerer `Screen`-enum, der styrer skærmtilstandene: `HOME`, `STEP_1_OPLYSNINGER`, `STEP_2_KLASSER`, `STEP_3_ANSOGER`, `STEP_4_FULDMAEGTIG`, `STEP_5_VALIDERING`, `STEP_6_OVERSIGT` og `IP_RIGHTS`.
  - `IpGuideScreen`-komposablen fungerer som central tilstandsholder (state container), der holder styr på aktive kladder (`ApplicationDraft`) samt en liste af gemte kladder (`savedDrafts`).
  - Håndterer Edge-to-Edge visning via `enableEdgeToEdge()` og app-tema (`IPGuideTheme`).

---

## 2. Brugerflade & Ansøgningsflow (Screens)

### [HomeScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/HomeScreen.kt)
- **Ansvar:** Startskærm med valg af IP-rettighedspakke (*Varemærke*, *Patent*, *Design*).
- **Tekniske detaljer:**
  - Håndterer lokal tilstand (`selectedCategory`, `showDraftsDialog`).
  - Viser interaktive pakke-kort med visuelle markeringer (*Mest populær* badge, radio-knapper).
  - Giver adgang til at genoptage eksisterende kladder via en modal `AlertDialog` samt åbning af IP-rettighedsguiden.

### [Step1OplysningerScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/Step1OplysningerScreen.kt)
- **Ansvar:** Trin 1 - Indtastning af varemærkeoplysninger.
- **Tekniske detaljer:** Håndterer varemærkenavn, mærketype (ordmærke, figurmærke, kombinationsmærke), logovedhæftning og detaljeret beskrivelse af mærket.

### [Step2KlasserScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/Step2KlasserScreen.kt)
- **Ansvar:** Trin 2 - Valg af vare- og tjenesteydelsesklasser (Nice-klasser).
- **Tekniske detaljer:**
  - Indeholder samtlige **45 officielle Nice-klasser** (Klasse 1 til 45).
  - Inkluderer et dynamisk søgefelt, der realtidsfiltrerer klasser baseret på klassenummer, titel eller nøgleord.
  - Håndterer validering af, at mindst én klasse er valgt før videre navigation.

### [Step3AnsogerScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/Step3AnsogerScreen.kt)
- **Ansvar:** Trin 3 - Ansøgeroplysninger.
- **Tekniske detaljer:**
  - Understøtter både privatperson og virksomhed (*Virksomhed*).
  - Integrerer automatisk **CVR-opslag** (via `CvrRegister`), som ved indtastning af 8 cifre automatisk henter virksomhedsnavn og adresse.
  - Automatisk bynavn-opslag baseret på det indtastede postnummer (via `DanishPostalCodes`).

### [Step4FuldmagtigScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/Step4FuldmagtigScreen.kt)
- **Ansvar:** Trin 4 - Fuldmægtig & Brevmodtager (Korrespondanceadresse).
- **Tekniske detaljer:**
  - Giver brugeren mulighed for enten at tilføje en fuldmægtig/agent (advokat/rådgiver med navn, e-mail og telefon) eller angive en separat korrespondanceadresse (brevmodtager).

### [ValideringScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/ValideringScreen.kt)
- **Ansvar:** Trin 5 - Automatisk validering af ansøgningskladden.
- **Tekniske detaljer:** Kalder `draft.validate()`, viser fejl og advarsler, og giver direkte links til de relevante trin for at rette eventuelle mangler.

### [OversigtScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/OversigtScreen.kt)
- **Ansvar:** Trin 6 - Samlet overblik over kladden før eksport.
- **Tekniske detaljer:** Samler alle oplysninger i overskuelige opsummeringskort, viser statusbanner og udløser PDF-eksport.

### [IpRightsScreen.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/IpRightsScreen.kt)
- **Ansvar:** PVS IP-guide overblik.
- **Tekniske detaljer:** Viser en pædagogisk sammenligning af de tre primære IP-rettigheder (Varemærke, Patent, Design).

---

## 3. Forretningslogik & Datamodeller

### [DraftModel.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/DraftModel.kt)
- **Ansvar:** Centrale datamodeller og valideringslogik.
- **Nøgleelementer:**
  - `ApplicationDraft`: Dataklasse, der indeholder al tilstand for en ansøgning (navn, klasser, ansøger, fuldmægtig, CVR m.m.).
  - `validate()`: Gennemfører forretningsregler og returnerer `DraftValidationResult` med fejl og advarsler.
  - `defaultNiceClasses`: Hardcoded database med alle 45 officielle Nice-klasser.

### [CvrRegister.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/CvrRegister.kt)
- **Ansvar:** Simuleret CVR-register og Modulo-11 validering.
- **Nøglefunktioner:**
  - `lookup(cvr)`: Slår CVR-numre op (f.eks. LEGO, PVS, Joe & The Juice) og returnerer `CvrCompanyInfo`.
  - `isValidCvrModulo11()`: Sikrer matematisk CVR-validering for genererede numre.

### [DanishPostalCodes.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/DanishPostalCodes.kt)
- **Ansvar:** Postnummer- og bynavn-database.
- **Nøglefunktioner:** `getCityName(postalCode)` slår 4-cifrede danske postnumre op og returnerer det korrekte bynavn eller landsdel.

### [PdfExporter.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/PdfExporter.kt)
- **Ansvar:** Generering af officielle A4-PDF-dokumenter af ansøgningskladder.
- **Nøglefunktioner:**
  - Bruger `android.graphics.pdf.PdfDocument` til at tegne overskrifter, vandmærker ("KLADDE - IKKE OFFICIEL INDSENDELSE"), ansøgerdata og fuldmægtig på en A4-side.
  - Opretter delings-intent via `FileProvider`.

---

## 4. UI-komponenter & Hjælpere

### [Components.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/Components.kt)
- **Ansvar:** Genbrugelige UI-byggeklodser.
- **Komponenter:** `PvsTopHeader` (standard PVS-toppanel med krone og info-ikon) og `PvsStepperBar` (trinindikator).

### [HelpDialog.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/HelpDialog.kt)
- **Ansvar:** Kontekstuelle hjælpe-dialoger (f.eks. forklaring af Nice-klasser og CVR).

### [GuideLayout.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/main/java/dk/ipguide/app/GuideLayout.kt)
- **Ansvar:** Standardiseret layoutramme for sekundære skærme.

---

## 5. Testning

### [IpGuideUnitTests.kt](file:///Users/nasraabdullahi/AndroidStudioProjects/IPGuide/app/src/test/java/dk/ipguide/app/IpGuideUnitTests.kt)
- **Ansvar:** Automatiseret enhedstest-suite.
- **Testdækning:** Tester CVR-opslag (både kendte CVR-numre og ugyldige formater) samt danske postnummer- og bynavnsopslag.

# IPGuide - Patent- og Varemærkestyrelsen (PVS) 🛡️

Velkommen til **IPGuide** – en moderne Android-applikation udviklet i **Jetpack Compose** (Material 3) til Patent- og Varemærkestyrelsen. Appen guider brugere trin for trin gennem oprettelse af IP-rettigheder (*Varemærke*, *Patent* og *Design*).

---

## 🚀 Nøglefunktioner

1. **Pakkevalg & Startskærm:**
   - Vælg mellem *Varemærke Pakke*, *Patent Pakke* og *Design Pakke*.
   - Mulighed for at gemme, genoptage og administrere ansøgningskladder.

2. **Trinvis Ansøgningsguide:**
   - **Trin 1: Oplysninger** – Navn, mærketype (ord-, figur- og kombinationsmærke) samt beskrivelse.
   - **Trin 2: Klasser** – Vare- og tjenesteydelsesklasser med **søgning på tværs af alle 45 officielle Nice-klasser**.
   - **Trin 3: Ansøger** – Valg mellem privatperson og virksomhed med **automatisk CVR-opslag** og bynavn-resolvring.
   - **Trin 4: Fuldmægtig & Brevmodtager** – Valgfri tilføjelse af fuldmægtig/agent eller separat korrespondanceadresse.
   - **Trin 5: Beskyttelsesperiode** – Vælg beskyttelsesvarighed (1, 3, 5, 8, 10, 20 eller 25 år) tilpasset den valgte IP-pakke med officielle 2026-gebyrsatser.
   - **Trin 6: Validering** – Automatisk kontrol af ansøgningsregler.
   - **Trin 7: Oversigt** – Samlet overblik og **PDF-eksport** af ansøgningskladden.
   - **Trin 8: Betaling & MitID** – Vælg online betaling eller faktura (e-Boks) samt **sikker MitID-godkendelse**.
   - **Trin 9: Kvittering** – Hent officiel sagsbekræftelse og journalnummer direkte fra PVS-backend.

3. **IP-rettighedsguide:**
   - Pædagogisk sammenligning af varemærker, patenter og design.

---

## 🛠️ Teknisk Stack

- **UI:** Jetpack Compose & Material 3 (Edge-to-Edge support)
- **Sprog:** Kotlin (Coroutines, Flow)
- **Arkitektur:** Modulær komponentstruktur & Repository-mønster
- **Test:** Enhedstester med JUnit (`CvrRegister` og `DanishPostalCodes`)
- **Dokumentation & Eksport:** Android `PdfDocument` til PDF-generering

---

## 📦 Sådan kommer du i gang

1. Klon repository'et:
   ```bash
   git clone https://github.com/Nasraabdullahi/ip-guide-android.git
   ```
2. Åbn projektet i **Android Studio** (anbefalet version: Ladybug / Jellyfish eller nyere).
3. Synkroniser projektet med Gradle.
4. Kør appen på en emulator eller en fysisk Android-enhed med USB-fejlretning aktiveret.

---

## 🧪 Enhedstester

Projektet indeholder automatiserede enhedstester for CVR-opslag og postnummer-validering. Kør dem via Gradle:
```bash
./gradlew testDebugUnitTest
```

---
*Udviklet som prototype for Patent- og Varemærkestyrelsen.*

package dk.ipguide.app

enum class DraftStatus(val label: String) {
    UNDER_UDARBEJDELSE("Under udarbejdelse"),
    KLAR_TIL_EKSPORT("Klar til eksport")
}

enum class ApplicantType(val label: String) {
    PRIVATPERSON("Privatperson"),
    VIRKSOMHED("Virksomhed")
}

data class NiceClass(
    val classNumber: Int,
    val title: String,
    val description: String
)

val defaultNiceClasses = listOf(
    NiceClass(1, "Klasse 1: Kemikalier", "Kemikalier til industri, forskning, landbrug, gødning, kunstharpiks."),
    NiceClass(2, "Klasse 2: Maling & Lak", "Maling, fernis, lak, beskyttelsesmidler mod rust og træødelæggelse, farvestoffer."),
    NiceClass(3, "Klasse 3: Kosmetik & Rengøring", "Blegemidler og andre midler til tøjvask; præparater til rengøring, polering og fedtfjernelse; sæbe, parfumeri, æteriske olier, kosmetik, hårvand, tandpasta."),
    NiceClass(4, "Klasse 4: Olier & Lys", "Industrielle olier og fedtstoffer; smøremidler; midler til absorbering, fugtning og binding af støv; brændstoffer og belysningsstoffer; lys og væger."),
    NiceClass(5, "Klasse 5: Farmaceutiske præparater", "Farmaceutiske og veterinærmedicinske præparater; sanitære præparater til medicinske formål; diætmad og -stoffer; diætetiske præparater til spædbørn og syge; plaster, bandager; materiale til tandplombering."),
    NiceClass(6, "Klasse 6: Uædle metaller", "Uædle metaller og deres legeringer; byggematerialer af metal; transportable bygninger af metal; materialer af metal til jernbanespor; kabler og tråd af metal (ikke til elektriske formål); kleinsmedearbejder; metalbeholdere; pengeskabe."),
    NiceClass(7, "Klasse 7: Maskiner & Værktøj", "Maskiner og værktøjsmaskiner; motorer (undtagen til befordringsmidler til lands); koblinger og transmissionsdele (undtagen til køretøjer til lands); landbrugsredskaber (ikke hånddrevne); rugemaskiner; salgsautomater."),
    NiceClass(8, "Klasse 8: Håndværktøj", "Håndværktøj og redskaber (hånddrevne); knivsmedearbejder, gafler og skeer; våben (hånd-); barberknive og -apparater."),
    NiceClass(9, "Klasse 9: IT, Software & Elektronik", "Applikationer, software, computere, elektroniske apparater, videnskabelige, nautiske, geodætiske, fotografiske, kinematografiske og optiske apparater og instrumenter."),
    NiceClass(10, "Klasse 10: Medicinske apparater", "Kirurgiske, medicinske, odontologiske og veterinære apparater og instrumenter; kunstige lemmer, øjne og tænder; ortopædiske artikler; sytråd til kirurgiske formål."),
    NiceClass(11, "Klasse 11: Belysning & Varme", "Apparateter til belysning, opvarmning, dampdannelse, kogning, køling, tørring, ventilation og vandforsyning samt sanitetsinstallationer."),
    NiceClass(12, "Klasse 12: Køretøjer", "Køretøjer; befordringsmidler til lands, til lufts eller til vands."),
    NiceClass(13, "Klasse 13: Skydevåben", "Skydevåben; ammunition og projektiler; sprængstoffer; fyrværkeri."),
    NiceClass(14, "Klasse 14: Ædle metaller & Smykker", "Ædle metaller og deres legeringer samt varer heraf eller inkorporeret heri (ikke indeholdt i andre klasser); juvelerarbejder, smykker, ædelstene; ure og kronometriske instrumenter."),
    NiceClass(15, "Klasse 15: Musikinstrumenter", "Musikinstrumenter."),
    NiceClass(16, "Klasse 16: Papirvarer & Kontorartikler", "Papir, pap, varer heraf (ikke indeholdt i andre klasser); tryksager; bogbinderiartikler; fotografier; papirhandel; klæbemidler til papirvarer og til husholdningsbrug; artikler til brug for kunstnere; pensler; skrivemaskiner og kontorartikler (undtagen møbler); instruktions- og undervisningsmateriale (undtagen apparater); plasticmateriale til emballering (ikke indeholdt i andre klasser); tryktyper; klichéer."),
    NiceClass(17, "Klasse 17: Gummi & Isolering", "Kautsjuk, gutta-percha, gummi, asbest, glimmer samt varer fremstillet af disse materialer (ikke indeholdt i andre klasser); plastic i form af halvfabrikata; tætnings-, paknings- og isoleringsmaterialer; slanger (ikke af metal)."),
    NiceClass(18, "Klasse 18: Læder & Tasker", "Læder og læderimitationer samt varer fremstillet af disse materialer (ikke indeholdt i andre klasser); skind og huder; kufferter og rejsetasker; paraplyer, parasoller og spadserestokke; piske og sadelmagervarer."),
    NiceClass(19, "Klasse 19: Byggematerialer (ikke af metal)", "Byggematerialer (ikke af metal); stive rør til bygningsbrug (ikke af metal); asfalt, beg, tjære og bitumen; transportable bygninger (ikke af metal); monumenter (ikke af metal)."),
    NiceClass(20, "Klasse 20: Møbler & Møblement", "Møbler, spejler, billedrammer; varer (ikke indeholdt i andre klasser) af træ, kork, rør, spanskrør, kurvearbejde, horn, ben, elfenben, hvalben, muslingeskal, rav, havskum, erstatningsstoffer for alle disse materialer eller af plastic."),
    NiceClass(21, "Klasse 21: Husholdningsartikler & Glas", "Husholdnings- og køkkenredskaber samt beholdere; kamme og svampe; børster (undtagen pensler); børstebinderiarbejder; genstande til rengøringsformål; ståluld; ubearbejdet eller halvforarbejdet glas (undtagen glas til bygningsbrug); glasvarer, porcelæn og keramik (ikke indeholdt i andre klasser)."),
    NiceClass(22, "Klasse 22: Reb, Sejl & Telt", "Reb, snore, liner, trosser, net, telte, markiser, presenninger, sejl, sække (ikke indeholdt i andre klasser); materiale til stopning og polstring (undtagen af gummi eller plastic); rå textile fibre og erstatningsstoffer herfor."),
    NiceClass(23, "Klasse 23: Garn & Tråd", "Garn og tråd til tekstilbrug."),
    NiceClass(24, "Klasse 24: Tekstiler & Sengelinned", "Tekstiler og tekstilvarer (ikke indeholdt i andre klasser); senge- og bordtæpper."),
    NiceClass(25, "Klasse 25: Beklædning", "Tøj, fodtøj og hovedbeklædning."),
    NiceClass(26, "Klasse 26: Kniplinger & Possement", "Kniplinger og broderier, bånd og possementarbejder; knapper, hægter og hg, knappenåle og synåle; kunstige blomster."),
    NiceClass(27, "Klasse 27: Tæpper & Gulvbelægning", "Tæpper, dymakser, måtter, linoleum og andet gulvbelægningsmateriale; vægbeklædningsmateriale (ikke af tekstil)."),
    NiceClass(28, "Klasse 28: Spil & Legetøj", "Spil og legetøj; gymnastik- og sportsartikler (ikke indeholdt i andre klasser); juletræspynt."),
    NiceClass(29, "Klasse 29: Kød, Fisk & Mejeriprodukter", "Kød, fisk, fjerkræ og vildt; kødekstrakt; konserverede, tørrede og kogte frugter og grøntsager; geléer, syltetøj, kompotter; æg, mælk og mejeriprodukter; spiselige olier og fedtstoffer."),
    NiceClass(30, "Klasse 30: Kaffe, Mel & Konfekture", "Kaffe, te, kakao og kaffeerstatning; ris, tapioka, sago, mel og næringsmidler af korn; brød, konditori- og konfekturevarer, spiseis; sukker, honning, sirup; gær, bagepulver; salt, sennep; eddike, sovs (krydrede sovser); krydderier; is (nedkølet vand)."),
    NiceClass(31, "Klasse 31: Landbrugsprodukter & Frø", "Landbrugs-, havebrugs- og skovbrugsprodukter samt korn (ikke indeholdt i andre klasser); levende dyr; friske frugter og grøntsager; frø og såsæd, naturlige planter og blomster; fodermidler til dyr, malt."),
    NiceClass(32, "Klasse 32: Drikkevarer & Øl", "Øl; mineralvand og kulsyreholdige vande og andre ikke-alkoholholdige drikkevarer; frugtdrikke og frugtsafter; saft og andre præparater til fremstilling af drikkevarer."),
    NiceClass(33, "Klasse 33: Alkoholiske drikkevarer", "Alkoholiske drikkevarer (undtagen øl)."),
    NiceClass(34, "Klasse 34: Tobak & Rygeartikler", "Tobak; artikler for rygere; tændstikker."),
    NiceClass(35, "Klasse 35: Annoncering & Business", "Markedsføring, forretningsledelse, forretningsadministration, kontorarbejde samt detail- og engroshandel."),
    NiceClass(36, "Klasse 36: Forsikring & Finans", "Forsikringsvirksomhed; finansiel virksomhed; monetær virksomhed; ejendomsmæglervirksomhed."),
    NiceClass(37, "Klasse 37: Bygge- & Reparationsvirksomhed", "Byggevirksomhed; reparationsvirksomhed; installationsvirksomhed."),
    NiceClass(38, "Klasse 38: Telekommunikation", "Telekommunikation."),
    NiceClass(39, "Klasse 39: Transport & Rejser", "Transportvirksomhed; pakning og opbevaring af varer; arrangement af rejser."),
    NiceClass(40, "Klasse 40: Behandling af materialer", "Forarbejdning og behandling af materialer og genstande."),
    NiceClass(41, "Klasse 41: Uddannelse & Underholdning", "Uddannelsesvirksomhed; oplæringsvirksomhed; underholdningsvirksomhed; sports- og kulturelle aktiviteter."),
    NiceClass(42, "Klasse 42: IT-tjenester & Forskning", "Videnskabelige og teknologiske tjenesteydelser samt forskning og design i forbindelse hermed; industriel analyse og forskning; design og udvikling af hardware og software."),
    NiceClass(43, "Klasse 43: Restaurationsvirksomhed & Hotel", "Tilvejebringelse af mad og drikke; midlertidig indkvartering."),
    NiceClass(44, "Klasse 44: Læge- & Skønhedspleje", "Lægevirksomhed, veterinærvirksomhed, sundheds- og skønhedspleje for mennesker eller dyr; landbrugs-, havebrugs- og skovbrugsvirksomhed."),
    NiceClass(45, "Klasse 45: Juridiske tjenester", "Juridiske tjenesteydelser; sikkerhedstjenester til beskyttelse af ejendom og mennesker; personlige og sociale tjenesteydelser ydet af andre for at dække individuelle behov.")
)

data class ApplicationDraft(
    val id: String = "VM-2026-${(100..999).random()}",
    var category: IpCategory = IpCategory.VAREMAERKE,
    var status: DraftStatus = DraftStatus.UNDER_UDARBEJDELSE,
    var brandName: String = "",
    var brandType: String = "Ordmærke (kun tekst)",
    var hasLogoImage: Boolean = false,
    var logoFileName: String? = null,
    var description: String = "",
    var selectedClasses: MutableList<Int> = mutableListOf(),
    var customGoodsServices: String = "",
    var applicantType: ApplicantType = ApplicantType.PRIVATPERSON,
    var applicantName: String = "",
    var cvrNumber: String = "",
    var applicantAddress: String = "",
    var applicantEmail: String = "",
    var hasRepresentative: Boolean = false,
    var representativeName: String = "",
    var representativeEmail: String = "",
    var representativePhone: String = "",
    var hasCorrespondenceAddress: Boolean = false,
    var correspondenceName: String = "",
    var correspondenceAddress: String = "",
    var correspondenceEmail: String = "",
    var protectionYears: Int = 5,
    var createdDate: String = "20. nov. 2026"
) {
    fun isEmailValid(): Boolean {
        val trimmed = applicantEmail.trim()
        if (trimmed.isBlank() || !trimmed.contains("@")) return false
        val parts = trimmed.split("@")
        if (parts.size != 2) return false
        val local = parts[0]
        val domain = parts[1]
        return local.isNotBlank() && domain.contains(".") && domain.substringAfterLast(".").length >= 2
    }

    fun isCvrValid(): Boolean {
        return CvrRegister.isValidCvr(cvrNumber)
    }

    fun validate(): DraftValidationResult {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()

        if (brandName.isBlank()) {
            errors.add("Varemærkenavn skal udfyldes")
        }
        if (description.isBlank() || description.length < 10) {
            errors.add("Beskrivelse skal indeholde mindst 10 tegn")
        }
        if (selectedClasses.isEmpty()) {
            errors.add("Der skal vælges mindst én vare- eller tjenesteydelsesklasse")
        }
        if (applicantName.isBlank()) {
            errors.add(if (applicantType == ApplicantType.VIRKSOMHED) "Virksomhedsnavn skal udfyldes" else "Ansøgers navn skal udfyldes")
        }
        if (applicantType == ApplicantType.VIRKSOMHED) {
            if (cvrNumber.isBlank()) {
                errors.add("CVR-nummer skal udfyldes for virksomheder")
            } else if (!isCvrValid()) {
                errors.add("CVR-nummeret blev ikke fundet i CVR-registeret (skal være et gyldigt 8-cifret CVR)")
            }
        }
        if (applicantAddress.isBlank()) {
            errors.add("Adresse skal udfyldes")
        }
        if (applicantEmail.isBlank()) {
            errors.add("Ansøgers e-mail skal udfyldes")
        } else if (!isEmailValid()) {
            errors.add("E-mailadressen har et ugyldigt format")
        }

        if (brandType.contains("Figur") && !hasLogoImage) {
            warnings.add("Et logo/billede bør uploades for figurmærker")
        }

        val isValid = errors.isEmpty()
        if (isValid) {
            status = DraftStatus.KLAR_TIL_EKSPORT
        } else {
            status = DraftStatus.UNDER_UDARBEJDELSE
        }

        return DraftValidationResult(
            isValid = isValid,
            errors = errors,
            warnings = warnings
        )
    }
}

data class DraftValidationResult(
    val isValid: Boolean,
    val errors: List<String>,
    val warnings: List<String>
)

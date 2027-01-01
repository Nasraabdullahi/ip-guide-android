package dk.ipguide.app

import com.google.gson.annotations.SerializedName
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
import com.google.gson.GsonBuilder

data class ApplicantDto(
    @SerializedName("id", alternate = ["Id"]) val id: Int?,
    @SerializedName("name", alternate = ["Name"]) val name: String?,
    @SerializedName("address", alternate = ["Address"]) val address: String?,
    @SerializedName("email", alternate = ["Email"]) val email: String?
)

data class ApplicationClassDto(
    @SerializedName("id", alternate = ["Id"]) val id: Int?,
    @SerializedName("classNumber", alternate = ["ClassNumber"]) val classNumber: Int?,
    @SerializedName("description", alternate = ["Description"]) val description: String?
)

data class IpRightDto(
    @SerializedName("type") val type: String,
    @SerializedName("id", alternate = ["Id"]) val id: Int?,
    @SerializedName("name", alternate = ["Name", "Title"]) val name: String?,
    @SerializedName("description", alternate = ["Description"]) val description: String?,
    @SerializedName("guideText", alternate = ["GuideText", "Subtitle"]) val guideText: String?

)

data class PostalCodeDto(
    @SerializedName("postalCode", alternate = ["PostalCode", "code"]) val postalCode: String?,
    @SerializedName("city", alternate = ["City", "cityName"]) val city: String?
)

data class CvrApiDto(
    @SerializedName("cvrNumber", alternate = ["CvrNumber", "cvr"]) val cvrNumber: String?,
    @SerializedName("name", alternate = ["Name"]) val name: String?,
    @SerializedName("address", alternate = ["Address"]) val address: String?,
    @SerializedName("postalCode", alternate = ["PostalCode"]) val postalCode: Int?,
    @SerializedName("city", alternate = ["City"]) val city: String?,
    @SerializedName("phone", alternate = ["Phone"]) val phone: String?,
    @SerializedName("email", alternate = ["Email"]) val email: String?
)

data class IpRightsDto(
    @SerializedName("type") val type: String, // "Patent", "Trademark", or "Design"
    @SerializedName("id") val id: Int? = null,
    @SerializedName("trademarkApplicationId") val trademarkApplicationId: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("guideText") val guideText: String? = null,
    @SerializedName("owner") val owner: String? = null,
    @SerializedName("patentNumber") val patentNumber: String? = null,
    @SerializedName("expiryDate") val expiryDate: String? = null,
    @SerializedName("brandName") val brandName: String? = null,
    @SerializedName("registrationNumber") val registrationNumber: String? = null,
    @SerializedName("designNumber") val designNumber: String? = null,
    @SerializedName("productType") val productType: String? = null
)

data class TrademarkApplicationDto(
    @SerializedName("id", alternate = ["Id"]) val id: Int? = null,
    @SerializedName("applicantId", alternate = ["ApplicantId"]) val applicantId: Int,
    @SerializedName("status", alternate = ["Status"]) val status: String? = null,
    @SerializedName("trademarkName", alternate = ["TrademarkName", "brandName"]) val trademarkName: String,
    @SerializedName("trademarkType", alternate = ["TrademarkType", "brandType"]) val trademarkType: String,
    @SerializedName("imagePath", alternate = ["ImagePath"]) val imagePath: String? = null,
    @SerializedName("applicant", alternate = ["Applicant"]) val applicant: ApplicantDto? = null,
    @SerializedName("applicationClasses", alternate = ["ApplicationClasses"]) val applicationClasses: List<ApplicationClassDto> = emptyList(),

    @SerializedName("ipRights", alternate = ["IpRights"])
    val ipRights: IpRightsDto? = null
)

data class PaymentRequestDto(
    @SerializedName("applicationId") val applicationId: String,
    @SerializedName("applicantName") val applicantName: String,
    @SerializedName("category") val category: String,
    @SerializedName("protectionYears") val protectionYears: Int,
    @SerializedName("isPaidNow") val isPaidNow: Boolean
)

data class InvoiceDto(
    @SerializedName("id") val id: Int?,
    @SerializedName("journalNumber") val journalNumber: String?,
    @SerializedName("amount") val amount: Double,
    @SerializedName("dueDate") val dueDate: String?,
    @SerializedName("status") val status: String?
)

data class ReceiptDto(
    @SerializedName("journalNumber") val journalNumber: String?,
    @SerializedName("receivedDate") val receivedDate: String?,
    @SerializedName("applicantName") val applicantName: String?,
    @SerializedName("trademarkName") val trademarkName: String?,
    @SerializedName("totalAmount") val totalAmount: Double,
    @SerializedName("paymentStatus") val paymentStatus: String?,
    @SerializedName("mitIdReference") val mitIdReference: String?
)

data class FeeResponseDto(
    @SerializedName("amount") val amount: Double
)

interface IpGuideApi {
    @GET("api/Applicants")
    suspend fun getApplicants(): List<ApplicantDto>

    @POST("api/Applicants")
    suspend fun createApplicant(@Body applicant: ApplicantDto): ApplicantDto

    @GET("api/Applicants/{id}")
    suspend fun getApplicantById(@Path("id") id: Int): ApplicantDto

    @GET("api/ApplicationClasses")
    suspend fun getApplicationClasses(): List<ApplicationClassDto>

    @GET("api/ApplicationClasses/number/{classNumber}")
    suspend fun getApplicationClassByNumber(@Path("classNumber") classNumber: Int): ApplicationClassDto

    @GET("api/IpRights")
    suspend fun getIpRights(): List<IpRightDto>

    @GET("api/PostalCodes/{code}")
    suspend fun getCityByPostalCode(@Path("code") code: String): PostalCodeDto

    @GET("api/Cvr/{cvr}")
    suspend fun getCompanyByCvr(@Path("cvr") cvr: String): CvrApiDto

    @GET("api/TrademarkApplications")
    suspend fun getTrademarkApplications(): List<TrademarkApplicationDto>

    @POST("api/TrademarkApplications")
    suspend fun createTrademarkApplication(
        @Body application: TrademarkApplicationDto
    ): retrofit2.Response<TrademarkApplicationDto>

    @GET("api/TrademarkApplications/{id}")
    suspend fun getTrademarkApplicationById(@Path("id") id: Int): TrademarkApplicationDto
}

interface PaymentApi {
    @POST("api/Payments/invoice")
    suspend fun createInvoice(@Body request: PaymentRequestDto): InvoiceDto

    @GET("api/Payments/receipt/{journalNumber}")
    suspend fun getReceipt(@Path("journalNumber") journalNumber: String): ReceiptDto

    @GET("api/Payments/fee")
    suspend fun getFee(@Query("category") category: String, @Query("years") years: Int): FeeResponseDto
}

object RetrofitClient {

    private const val BASE_URL =
        "https://ip-guide-api.runasp.net/"

    private val client = OkHttpClient.Builder()
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        )
        .build()

    // Gson skal oprettes uden for Retrofit.Builder
    private val gson = GsonBuilder()
        .registerTypeAdapter(
            IpRightsDto::class.java,
            IpRightsDtoAdapter()
        )
        .create()

    val api: IpGuideApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
            .create(IpGuideApi::class.java)
    }
}

object PaymentRetrofitClient {

    private const val BASE_URL =
        "https://payment-service.runasp.net/"

    private val client = OkHttpClient.Builder()
        .addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        )
        .build()

    val api: PaymentApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PaymentApi::class.java)
    }
}
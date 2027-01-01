
package dk.ipguide.app

import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonWriter

class IpRightsDtoAdapter : TypeAdapter<IpRightsDto>() {

    override fun write(out: JsonWriter, value: IpRightsDto?) {
        if (value == null) {
            out.nullValue()
            return
        }

        out.beginObject()

        // Discriminator skal stå først
        out.name("type").value(value.type)

        value.id?.let { out.name("id").value(it) }
        value.trademarkApplicationId?.let {
            out.name("trademarkApplicationId").value(it)
        }
        value.name?.let { out.name("name").value(it) }
        value.description?.let { out.name("description").value(it) }
        value.guideText?.let { out.name("guideText").value(it) }
        value.owner?.let { out.name("owner").value(it) }
        value.patentNumber?.let { out.name("patentNumber").value(it) }
        value.expiryDate?.let { out.name("expiryDate").value(it) }
        value.brandName?.let { out.name("brandName").value(it) }
        value.registrationNumber?.let {
            out.name("registrationNumber").value(it)
        }
        value.designNumber?.let { out.name("designNumber").value(it) }
        value.productType?.let { out.name("productType").value(it) }

        out.endObject()
    }

    override fun read(input: JsonReader): IpRightsDto? {
        if (input.peek() == com.google.gson.stream.JsonToken.NULL) {
            input.nextNull()
            return null
        }

        var type = ""
        var id: Int? = null
        var trademarkApplicationId: Int? = null
        var name: String? = null
        var description: String? = null
        var guideText: String? = null
        var owner: String? = null
        var patentNumber: String? = null
        var expiryDate: String? = null
        var brandName: String? = null
        var registrationNumber: String? = null
        var designNumber: String? = null
        var productType: String? = null

        input.beginObject()

        while (input.hasNext()) {
            when (input.nextName()) {
                "type" -> type = input.nextString()
                "id" -> id = if (input.peek() == com.google.gson.stream.JsonToken.NULL) {
                    input.nextNull()
                    null
                } else input.nextInt()

                "trademarkApplicationId" ->
                    trademarkApplicationId =
                        if (input.peek() == com.google.gson.stream.JsonToken.NULL) {
                            input.nextNull()
                            null
                        } else input.nextInt()

                "name" -> name = readNullableString(input)
                "description" -> description = readNullableString(input)
                "guideText" -> guideText = readNullableString(input)
                "owner" -> owner = readNullableString(input)
                "patentNumber" -> patentNumber = readNullableString(input)
                "expiryDate" -> expiryDate = readNullableString(input)
                "brandName" -> brandName = readNullableString(input)
                "registrationNumber" -> registrationNumber = readNullableString(input)
                "designNumber" -> designNumber = readNullableString(input)
                "productType" -> productType = readNullableString(input)
                else -> input.skipValue()
            }
        }

        input.endObject()

        return IpRightsDto(
            type = type,
            id = id,
            trademarkApplicationId = trademarkApplicationId,
            name = name,
            description = description,
            guideText = guideText,
            owner = owner,
            patentNumber = patentNumber,
            expiryDate = expiryDate,
            brandName = brandName,
            registrationNumber = registrationNumber,
            designNumber = designNumber,
            productType = productType
        )
    }

    private fun readNullableString(input: JsonReader): String? {
        return if (input.peek() == com.google.gson.stream.JsonToken.NULL) {
            input.nextNull()
            null
        } else {
            input.nextString()
        }
    }
}


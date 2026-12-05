package models.address

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure
import models.Name

data class Country(
    val name: Name,
    val isoCode: String,
    val prefix: String
) {
    init {
        ensure(isoCode.length == 2, CommonErrorCode.INVALID_COUNTRY_ISO_CODE) { "ISO Code must be 2 characters (ISO 3166-1 alpha-2)" }
        ensure(prefix.isNotEmpty() && prefix.length <= 4, CommonErrorCode.INVALID_COUNTRY_PREFIX) { "Invalid country calling code" }
        ensure(isoCode == isoCode.uppercase(), CommonErrorCode.INVALID_COUNTRY_ISO_CODE) { "ISO Code must be uppercase" }
    }

    fun getFullPrefix() = "+$prefix"
}

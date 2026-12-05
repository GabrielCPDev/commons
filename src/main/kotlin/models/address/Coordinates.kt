package models.address

import exceptions.CommonErrorCode
import exceptions.InvalidValueException.Companion.ensure

data class Coordinates(
    val latitude: Double,
    val longitude: Double
) {
    init {
        ensure(latitude in -90.0..90.0, CommonErrorCode.INVALID_LATITUDE) { "Invalid latitude: $latitude" }
        ensure(longitude in -180.0..180.0, CommonErrorCode.INVALID_LONGITUDE) { "Invalid longitude: $longitude" }
    }
}

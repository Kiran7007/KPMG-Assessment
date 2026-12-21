package com.kiran.banking.data.api.dto

import com.google.gson.annotations.SerializedName
import com.kiran.banking.domain.model.User

data class UserDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String?,
    @SerializedName("username") val username: String?,
    @SerializedName("email") val email: String?,
    @SerializedName("address") val address: AddressDto?,
    @SerializedName("phone") val phone: String?,
    @SerializedName("website") val website: String?,
    @SerializedName("company") val company: CompanyDto?
)

data class AddressDto(
    @SerializedName("street") val street: String?,
    @SerializedName("suite") val suite: String?,
    @SerializedName("city") val city: String?,
    @SerializedName("zipcode") val zipcode: String?
)

data class CompanyDto(
    @SerializedName("name") val name: String?,
    @SerializedName("catchPhrase") val catchPhrase: String?,
    @SerializedName("bs") val bs: String?
)

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = "Kiran Punwatkar",
        username = "kiran.punwatkar",
        email = "kiran.punwatkar@gmail.com",
        phone = "+91 8055717007",
        city = address?.city.orEmpty().ifEmpty { "Mumbai" },
        companyName = company?.name.orEmpty().ifEmpty { "KPMG" }
    )
}

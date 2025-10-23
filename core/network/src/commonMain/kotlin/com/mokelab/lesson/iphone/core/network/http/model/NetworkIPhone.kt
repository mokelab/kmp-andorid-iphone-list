package com.mokelab.lesson.iphone.core.network.http.model

import com.mokelab.lesson.iphone.core.model.IPhone
import com.mokelab.lesson.iphone.core.model.IPhoneId
import kotlinx.serialization.Serializable

@Serializable
internal data class NetworkIPhone(
    val id: String,
    val name: String,
    val date: String
) {
    fun asModel() = IPhone(
        id = IPhoneId(this.id),
        name = this.name,
        date = this.date
    )
}






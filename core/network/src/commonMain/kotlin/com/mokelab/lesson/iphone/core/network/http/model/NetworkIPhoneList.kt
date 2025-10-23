package com.mokelab.lesson.iphone.core.network.http.model

import kotlinx.serialization.Serializable

@Serializable
internal data class NetworkIPhoneList(
    val iphones: List<NetworkIPhone>
)

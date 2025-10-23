package com.mokelab.lesson.iphone.core.network.http

import com.mokelab.lesson.iphone.core.model.IPhone
import com.mokelab.lesson.iphone.core.model.IPhoneId
import com.mokelab.lesson.iphone.core.network.NetworkIPhoneDataSource
import com.mokelab.lesson.iphone.core.network.http.model.NetworkIPhoneList
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.call.body
import io.ktor.client.statement.bodyAsText
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

class HttpIPhoneDataSource(
    private val baseUrl: String,
    private val client: HttpClient,
    private val json: Json,
): NetworkIPhoneDataSource {
    override suspend fun fetch(): List<IPhone> {
        val url = "$baseUrl/list.json"
        val response: String = client.get(url).bodyAsText()
        val iphoneListJson = json.decodeFromString<NetworkIPhoneList>(response)
        return iphoneListJson.iphones.map { iPhone -> iPhone.asModel() }
    }
}

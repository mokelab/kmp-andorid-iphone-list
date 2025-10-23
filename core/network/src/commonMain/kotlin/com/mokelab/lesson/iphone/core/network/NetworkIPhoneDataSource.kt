package com.mokelab.lesson.iphone.core.network

import com.mokelab.lesson.iphone.core.model.IPhone

interface NetworkIPhoneDataSource {
    suspend fun fetch(): List<IPhone>
}
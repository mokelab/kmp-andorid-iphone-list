package com.mokelab.lesson.iphone.core.model

import kotlin.jvm.JvmInline

@JvmInline
value class IPhoneId(val value: String)

data class IPhone(
    val id: IPhoneId,
    val name: String,
    val date: String
)


package com.artspb.contactdetailscompose.model

import androidx.annotation.DrawableRes

/**
 * Модель данных контакта для отображения на экране детальной информации.
 *
 * Поля `surname`, `imageRes` и `email` сделаны nullable, чтобы экран корректно
 * подстраивался под контакты без отчества, фотографии или электронной почты.
 */
data class Contact(
    val name: String, // Имя
    val surname: String? = null, // Отчество
    val familyName: String, // Фамилия
    @param:DrawableRes val imageRes: Int? = null, // Ресурс фотографии
    val isFavorite: Boolean = false, // Признак избранного контакта
    val phone: String, // Телефон
    val address: String, // Адрес
    val email: String? = null, // E-mail
)

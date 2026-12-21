package com.artspb.contactdetailscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.artspb.contactdetailscompose.model.Contact
import com.artspb.contactdetailscompose.ui.ContactDetailsScreen
import com.artspb.contactdetailscompose.ui.theme.ContactDetailsComposeTheme

/**
 * Главная Activity приложения, отображающая экран детальной информации о контакте на Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactDetailsComposeTheme {
                ContactDetailsScreen(
                    contact = Contact(
                        name = "Евгений",
                        surname = "Андреевич",
                        familyName = "Лукашин",
                        imageRes = null,
                        isFavorite = true,
                        phone = "+7 495 495 95 95",
                        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                        email = "ELukashin@practicum.ru"
                    )
                )
            }
        }
    }
}

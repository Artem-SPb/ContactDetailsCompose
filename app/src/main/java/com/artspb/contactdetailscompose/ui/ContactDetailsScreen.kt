package com.artspb.contactdetailscompose.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.artspb.contactdetailscompose.R
import com.artspb.contactdetailscompose.model.Contact
import com.artspb.contactdetailscompose.ui.theme.ContactDetailsComposeTheme

/**
 * Экран детальной информации о контакте на Jetpack Compose.
 *
 * Почему я разбил вёрстку на отдельные Composable-функции:
 * 1. `ContactAvatar` отвечает только за отображение фотографии или серого круга (`circle.xml`) с инициалами.
 * 2. `InfoRow` переиспользуется для всех строк вида «Телефон: ...», «Адрес: ...», «E-mail: ...»
 *    с выравниванием по центру через одинаковые веса `Modifier.weight(1f)`.
 * 3. Все необязательные поля (`surname`, `imageRes`, `email`, `isFavorite`) проверяются, чтобы экран
 *    аккуратно подстраивался под любой набор данных контакта.
 */
@Composable
fun ContactDetails(
    contact: Contact,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        ContactAvatar(contact = contact)

        Spacer(modifier = Modifier.height(16.dp))

        val nameAndSurname = listOfNotNull(
            contact.name,
            contact.surname?.takeIf { it.isNotBlank() }
        ).joinToString(" ")

        Text(
            text = nameAndSurname,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = contact.familyName,
                fontSize = 22.sp,
                fontWeight = FontWeight.Normal
            )
            if (contact.isFavorite) {
                Image(
                    painter = painterResource(id = android.R.drawable.star_big_on),
                    contentDescription = stringResource(id = R.string.favorite_contact),
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        InfoRow(
            label = stringResource(id = R.string.phone),
            value = contact.phone
        )

        InfoRow(
            label = stringResource(id = R.string.address),
            value = contact.address
        )

        if (!contact.email.isNullOrBlank()) {
            InfoRow(
                label = stringResource(id = R.string.email),
                value = contact.email
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ContactAvatar(
    contact: Contact,
    modifier: Modifier = Modifier
) {
    if (contact.imageRes != null) {
        Image(
            painter = painterResource(id = contact.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .width(100.dp)
                .height(64.dp)
        )
    } else {
        Box(
            modifier = modifier.size(64.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null,
                tint = Color.LightGray,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                text = "${contact.name.take(1)}${contact.familyName.take(1)}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun InfoRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label:",
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End,
            fontStyle = FontStyle.Italic,
            fontSize = 14.sp
        )
        Text(
            text = value,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Start,
            fontSize = 14.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetailsScreen(contact: Contact) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(id = R.string.app_name)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        ContactDetails(
            contact = contact,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ProfileWithoutPhotoPreview() {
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

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ProfileWithPhotoPreview() {
    ContactDetailsComposeTheme {
        ContactDetailsScreen(
            contact = Contact(
                name = "Василий",
                surname = null,
                familyName = "Кузякин",
                imageRes = R.drawable.contact_photo,
                isFavorite = false,
                phone = "---",
                address = "Ивановская область, дер. Крутово, д. 4",
                email = null
            )
        )
    }
}

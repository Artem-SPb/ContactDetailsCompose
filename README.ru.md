<p align="center">
  <a href="README.md">🇬🇧 English</a> | <b>🇷🇺 Русский</b>
</p>

<h1 align="center">📇 Contact Details Compose</h1>

<p align="center">
  <b>Декларативный экран детальной информации о контакте на Jetpack Compose и Material 3: модульные Composable-функции, обработка опциональных полей и многовариантные Preview.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.02-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Material%203-Enabled-6750A4" alt="Material 3" />
  <img src="https://img.shields.io/badge/Min%20SDK-24%20(Android%207)-3DDC84?logo=android&logoColor=white" alt="Min SDK 24" />
</p>

<p align="center">
  <img src="docs/images/preview.png" alt="Превью Contact Details Compose" width="100%" />
</p>

---

## 📖 О проекте

**Contact Details Compose** — Android-проект на базе **Jetpack Compose** и **Material Design 3**, демонстрирующий декларативную вёрстку экрана карточки контакта. Компоненты спроектированы модульно и корректно обрабатывают любые комбинации опциональных данных (отчество, фотография, e-mail и признак избранного).

---

## ✨ Основные возможности

- 👤 **Адаптивный аватар (`ContactAvatar`)**
  - Отображает фотографию контакта из ресурсов, если она задана.
  - Если фото отсутствует (`imageRes == null`), рисует векторный круг (`circle.xml`), перекрашенный через `Icon`, с автоматически вычисленными инициалами (`name.take(1)` + `familyName.take(1)`).
- ⭐ **Гибкая работа с опциональными полями**
  - Корректно отображает контакт без отчества (`surname == null`), скрывает строку `E-mail`, если почта не указана, и показывает системную звёздочку (`android.R.drawable.star_big_on`) для избранных контактов.
- 📐 **Симметричные строки информации (`InfoRow`)**
  - Переиспользуемый компонент с `Row` и равными весами `Modifier.weight(1f)`: подписи курсивом выровнены по правому краю левой колонки, а значения — по левому краю правой колонки.
- 🖼️ **Два варианта `@Preview`**
  - `ProfileWithoutPhotoPreview`: избранный контакт с инициалами, отчеством и e-mail.
  - `ProfileWithPhotoPreview`: обычный контакт с фотографией, без отчества и без e-mail.

---

## 🛠️ Технологический стек

| Категория | Технологии |
| :--- | :--- |
| **Язык** | Kotlin `2.2.10` |
| **UI** | Jetpack Compose (BOM `2026.02.01`), Material 3 (`Scaffold`, `TopAppBar`, `Icon`, `Text`) |
| **Интеграция с Android** | `ComponentActivity`, `enableEdgeToEdge()`, строковые и графические ресурсы |
| **Инструменты** | Compose `@Preview`, Gradle Kotlin DSL, Version Catalog (`libs.versions.toml`) |

---

## 🚀 Как запустить проект

1. **Клонируйте репозиторий:**
   ```bash
   git clone https://github.com/Artem-SPb/ContactDetailsCompose.git
   cd ContactDetailsCompose
   ```
2. **Откройте проект в Android Studio** и дождитесь синхронизации Gradle.
3. Откройте `ContactDetailsScreen.kt` для просмотра обоих `@Preview` или запустите конфигурацию `app` на эмуляторе / устройстве (Android 7.0+ / API 24+).

---

## 👤 Автор

**Артём** — [@Artem-SPb](https://github.com/Artem-SPb)

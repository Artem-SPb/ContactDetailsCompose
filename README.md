<p align="center">
  <b>🇬🇧 English</b> | <a href="README.ru.md">🇷🇺 Русский</a>
</p>

<h1 align="center">📇 Contact Details Compose</h1>

<p align="center">
  <b>A declarative Android Contact Details screen built with Jetpack Compose & Material 3, showcasing modular composables, conditional UI rendering, and multi-variant Previews.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-BOM%202026.02-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Material%203-Enabled-6750A4" alt="Material 3" />
  <img src="https://img.shields.io/badge/Min%20SDK-24%20(Android%207)-3DDC84?logo=android&logoColor=white" alt="Min SDK 24" />
</p>

<p align="center">
  <img src="docs/images/preview.png" alt="Contact Details Compose Preview" width="100%" />
</p>

---

## 📖 Overview

**Contact Details Compose** is an Android UI showcase built with **Jetpack Compose** and **Material Design 3**. It demonstrates how to design a clean, reusable, and state-driven contact profile screen that gracefully handles optional fields (middle name, profile photo, email address, and favorite badge) using composable building blocks.

---

## ✨ Key Features

- 👤 **Smart Avatar Fallback (`ContactAvatar`)**
  - Displays a contact photo from drawable resources when available.
  - Automatically falls back to a tinted circular vector badge (`circle.xml` via `Icon`) with dynamically extracted initials (`name.take(1)` + `familyName.take(1)`).
- ⭐ **Optional & Conditional UI Fields**
  - Seamlessly hides missing middle name (`surname`), optional `email`, and favorite star indicator (`android.R.drawable.star_big_on`) without leaving empty gaps.
- 📐 **Balanced Two-Column Info Layout (`InfoRow`)**
  - Reusable row composable using symmetric `Modifier.weight(1f)` columns with right-aligned italic labels and left-aligned values.
- 🖼️ **Multiple Interactive `@Preview` Variants**
  - `ProfileWithoutPhotoPreview`: favorite contact with initials avatar, middle name, and email.
  - `ProfileWithPhotoPreview`: non-favorite contact with photo, no middle name, and no email.

---

## 🛠️ Tech Stack

| Category | Technologies |
| :--- | :--- |
| **Language** | Kotlin `2.2.10` |
| **UI Toolkit** | Jetpack Compose (BOM `2026.02.01`), Material 3 (`Scaffold`, `TopAppBar`, `Icon`, `Text`) |
| **Android Integration** | `ComponentActivity`, `enableEdgeToEdge()`, Android String & Drawable Resources |
| **Tooling** | Compose `@Preview`, Gradle Kotlin DSL, Version Catalog (`libs.versions.toml`) |

---

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Artem-SPb/ContactDetailsCompose.git
   cd ContactDetailsCompose
   ```
2. **Open in Android Studio** and let Gradle sync.
3. Inspect both `@Preview` variants in `ContactDetailsScreen.kt` or run the `app` configuration on an emulator / physical device (Android 7.0+ / API 24+).

---

## 👤 Author

**Artem** — [@Artem-SPb](https://github.com/Artem-SPb)

## Android CustomDialog Library
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)

A lightweight and modern **Custom Dialog Library for Android (Kotlin)**  
with support for:

- Rounded Material UI  
- Custom Colors  
- Custom Fonts  
- Custom Icons  
- Simple One-Line Usage  

---

### Preview

Here are some example dialogs you can create using this library:

<img src="assets/img.png" height="320" />

---

### Features

✔️ Beautiful Rounded Material Dialog  
✔️ Custom Title & Message  
✔️ Optional Icon Support  
✔️ Custom Background Color  
✔️ Custom Fonts Support  
✔️ Positive & Negative Button Actions  
✔️ Lightweight and Easy Integration  

---

## Installation (JitPack)

### 1️⃣ Add JitPack to your **root `settings.gradle` or `build.gradle`**

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```
### Add Dependency
```
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_CustomAppBar:1.0.0'
	}
```

---

### Basic Usage

Show a simple dialog in just one line:
```kotlin
CustomDialog.show(
    context = this,
    title = "Logout",
    message = "Are you sure you want to logout?"
)
```

Custom Background Color
```kotlin
CustomDialog.show(
    context = this,
    title = "Dark Mode Dialog",
    message = "This dialog has a custom background!",
    dialogBackgroundColor = Color.DKGRAY
)
```

Custom Icon Dialog
```kotlin
CustomDialog.show(
    context = this,
    title = "Warning!",
    message = "Are you sure you want to delete this file?",
    icon = android.R.drawable.ic_dialog_alert
)
```

Custom Fonts Support
```kotlin
CustomDialog.show(
    context = this,
    title = "Custom Font Dialog",
    message = "This dialog supports custom fonts!",
    titleFont = R.font.poppins_bold,
    messageFont = R.font.poppins_regular
)
```

**Full Custom Dialog Example**
```kotlin
CustomDialog.show(
    context = this,
    title = "Delete Item",
    message = "This action cannot be undone.",

    icon = android.R.drawable.ic_dialog_alert,

    dialogBackgroundColor = Color.WHITE,

    titleFont = R.font.poppins_bold,
    messageFont = R.font.poppins_regular,

    positiveText = "Delete",
    negativeText = "Cancel",

    onPositiveClick = {
        Toast.makeText(this, "Deleted!", Toast.LENGTH_SHORT).show()
    },

    onNegativeClick = {
        Toast.makeText(this, "Cancelled", Toast.LENGTH_SHORT).show()
    }
)
```

---

### Parameters

| Parameter              | Description                     |
|------------------------|---------------------------------|
| `title`                | Dialog title text               |
| `message`              | Dialog message text             |
| `icon`                 | Optional drawable icon          |
| `positiveText`         | Positive button label           |
| `negativeText`         | Negative button label           |
| `dialogBackgroundColor`| Dialog background color         |
| `titleFont`            | Custom font for title           |
| `messageFont`          | Custom font for message         |
| `onPositiveClick`      | Positive button callback        |
| `onNegativeClick`      | Negative button callback        |

---

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```


# Retail Banking Android Application

## Developer Information
- **Name:** Kiran Punwatkar
- **Username:** kiran.punwatkar
- **Email:** kiran.punwatkar@gmail.com
- **Mobile:** +91 8055717007

---

## Overview
A simple and clean Retail Banking Android application built as a coding assessment. It features a Splash Screen, Login Screen with mock authentication, Account Summary Screen fetching live user data from the public JSONPlaceholder API (`https://jsonplaceholder.typicode.com/users`), Bottom Navigation across multiple tabs (Home, Payments, Cards, Profile), and robust unit tests.

---

## Architecture & Structure
The project follows **Clean Architecture** with an **MVI (Model-View-Intent)** presentation pattern:

```
com.kiran.banking
├── core/result              // Shared Result<out T> sealed interface
├── data                     // Data Layer (API, DTOs, Repositories, Hilt Modules)
├── domain                   // Domain Layer (Models, Repositories, UseCases)
└── presentation             // Presentation Layer (MVI Contracts, ViewModels, Compose UI)
```

- **Domain Layer:** Pure business logic, models ([User](class://com.kiran.banking.domain.model.User), [BankAccount](class://com.kiran.banking.domain.model.BankAccount)), and use cases.
- **Data Layer:** Retrofit API integration ([UserApi](class://com.kiran.banking.data.api.UserApi)) and repository implementations.
- **Presentation Layer:** ViewModels managing UI state via `StateFlow` and Compose screens with Material 3.

---

## Tech Stack & Libraries
- **Language:** Kotlin
- **UI:** Jetpack Compose & Material 3
- **Architecture:** Clean Architecture + MVI
- **Dependency Injection:** Hilt
- **Networking:** Retrofit & Gson
- **Testing:** JUnit & MockK

---

## Build & Run Steps
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run unit tests via terminal or Android Studio:
   ```bash
   ./gradlew testDebugUnitTest
   ```
4. Run the app on an emulator or physical device.

---

## Demo Credentials
- **Username:** `testuser`
- **Password:** `Password123`

---

## App Screenshots

### 1. Splash Screen
<img src="screenshots/splash_screen.png" width="220" alt="Splash Screen">

### 2. Login Screen
<img src="screenshots/login_screen.png" width="220" alt="Login Screen">

### 3. Account Summary (Home Screen)
<img src="screenshots/home_screen.png" width="220" alt="Account Summary">

### 4. Payments & Transfers Screen
<img src="screenshots/payments_screen.png" width="220" alt="Payments & Transfers Screen">

### 5. Cards Management Screen
<img src="screenshots/cards_screen.png" width="220" alt="Cards Management Screen">

### 6. Customer Profile Screen
<img src="screenshots/profile_screen.png" width="220" alt="Customer Profile Screen">

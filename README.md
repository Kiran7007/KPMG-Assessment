# Retail Banking Android Application

## Developer Information
- **Name:** Kiran Punwatkar
- **Username:** kiran.punwatkar
- **Email:** kiran.punwatkar@gmail.com
- **Mobile:** +91 8055717007

---

## Overview
This is a simplified Retail Banking Android application developed as a coding assessment. It demonstrates a complete user flow including a Splash Screen, Login Screen with input validation and mock authentication, a Home Screen displaying Account Summary with REST API integration (JSONPlaceholder), Bottom Navigation with multi-tab state persistence, Account Details modal, and robust unit test coverage.

---

## Architecture

The project strictly follows **Clean Architecture** combined with the **MVI (Model-View-Intent)** architectural pattern in Presentation:

```
com.kiran.banking
├── core/result              // Shared Result<out T> sealed interface
├── data                     // Data Layer (API, DTOs, Repositories, Hilt DI Modules)
├── domain                   // Domain Layer (Models, Repository Interfaces, UseCases)
└── presentation             // Presentation Layer (MVI Contracts, ViewModels, Compose UI)
```

### Architectural Layers:
1. **Domain Layer (Pure Kotlin)**: Contains business models ([User](class://com.kiran.banking.domain.model.User), [BankAccount](class://com.kiran.banking.domain.model.BankAccount), [CustomerSummary](class://com.kiran.banking.domain.model.CustomerSummary)), repository interfaces, and use cases ([LoginUseCase](class://com.kiran.banking.domain.usecase.LoginUseCase), [GetCustomerSummaryUseCase](class://com.kiran.banking.domain.usecase.GetCustomerSummaryUseCase), [LogoutUseCase](class://com.kiran.banking.domain.usecase.LogoutUseCase)). Completely independent of Android frameworks and UI.
2. **Data Layer**: Implements repositories ([UserRepositoryImpl](class://com.kiran.banking.data.repository.UserRepositoryImpl), [AccountRepositoryImpl](class://com.kiran.banking.data.repository.AccountRepositoryImpl), [AuthRepositoryImpl](class://com.kiran.banking.data.repository.AuthRepositoryImpl)), Retrofit API service ([UserApi](class://com.kiran.banking.data.api.UserApi)), and DTO mapping.
3. **Presentation Layer (Jetpack Compose + MVI)**: ViewModels ([LoginViewModel](class://com.kiran.banking.presentation.login.LoginViewModel), [HomeViewModel](class://com.kiran.banking.presentation.home.HomeViewModel)) expose immutable `StateFlow` and handle `Intent` actions and side-effects. Compose screens render declarative UI.

---

## Technical Stack & Libraries

- **Language:** Kotlin 2.0.21
- **UI Toolkit:** Jetpack Compose (Material 3)
- **Architecture:** Clean Architecture + MVI
- **Dependency Injection:** Hilt 2.56 (with KSP)
- **Networking:** Retrofit 2.11.0 + Gson Converter + OkHttp Logging Interceptor
- **Asynchronous & State:** Kotlin Coroutines & `StateFlow`, `SharedFlow`, `Channel`
- **Navigation:** Jetpack Navigation Compose 2.8.5
- **Testing:** JUnit 4, MockK 1.13.13, kotlinx-coroutines-test 1.9.0

---

## Technical Decisions

1. **Why Clean Architecture?**
   Separates concerns into distinct layers, ensuring high testability, maintainability, and independence from UI frameworks or data sources.
2. **Why MVI (Model-View-Intent)?**
   Provides a unidirectional data flow (UDF) where state changes are predictable and traceable. User actions are sent as intents, processed by ViewModels, and rendered atomically by UI states.
3. **Result Sealed Interface:**
   Robust error handling without throwing exceptions across layers.
   ```kotlin
   sealed interface Result<out T> {
       data class Success<T>(val data: T) : Result<T>
       data class Error(val code: Int, val message: String) : Result<Nothing>
   }
   ```
4. **Hilt DI:**
   Industry standard dependency injection for Android, reducing boilerplate and ensuring compile-time safety.

---

## Build & Run Steps

1. **Prerequisites:**
   - Android Studio (Narwhal / Koala or newer recommended)
   - JDK 17 or 21
   - Android SDK (Compile SDK 36, Min SDK 24)
2. **Clone & Open Project:**
   ```bash
   git clone git@github.com:Kiran7007/KPMG-Assessment.git
   cd kpmg
   ```
   Open the project folder in Android Studio.
3. **Sync Gradle:**
   Allow Android Studio to sync Gradle dependencies automatically or click **Sync Project with Gradle Files**.
4. **Run Unit Tests:**
   Run unit tests from Android Studio or via terminal:
   ```bash
   ./gradlew testDebugUnitTest
   ```
5. **Run App on Emulator/Device:**
   Select an Android emulator or connected device and click **Run** (`Shift + F10`) or run:
   ```bash
   ./gradlew installDebug
   ```

---

## Demo Credentials
- **Username:** `kiran.punwatkar` (or `testuser`)
- **Password:** `Password123`
- *(A convenient "Fill Demo Credentials" button is also provided on the Login screen).*

---

## Known Limitations & Future Enhancements
- **Mock Session Persistence:** Authentication session state is stored in-memory using `MutableStateFlow` in [AuthRepositoryImpl](class://com.kiran.banking.data.repository.AuthRepositoryImpl). In production, this would be backed by EncryptedSharedPreferences or Jetpack DataStore.
- **Offline Caching:** Currently, API requests rely on live network connection with retry handling. Room database caching could be added for offline-first support.

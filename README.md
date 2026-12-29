# ManagementTrackServer (Atypical KMP Desktop)

Commercial **Kotlin Multiplatform (KMP) & Compose Multiplatform** desktop console — the first KMP desktop system shipped and sold into production as part of the **Wholesale Stock & Order Suite** alongside the Android app [AtypicalTracker](https://github.com/aletorres73/AtypicalTracker).

## Key Features
- **Bulk Excel Inventory Imports:** Parse factory spreadsheets with **Apache POI** (`ExcelDataSource`, `ReadExcelUseCase`) to update catalog articles and size-run stock in bulk.
- **Real-Time Order & Stock Console:** Paginated orders dashboard (`OrdersScreen`, `OrderDetailCard`), live stock grid with search and remote image loading (Coil), and status management synced via Cloud Firestore.
- **Clean Architecture & Material 3:** Layered `domain` / `data` / `ui` architecture, Koin dependency injection, custom Material 3 theme, and 10 desktop test suites.

## Tech Stack
- **Platform & UI:** Kotlin Multiplatform (KMP), Compose Multiplatform (Desktop JVM), Material 3
- **Architecture & Libraries:** Koin (DI), Coroutines, Kotlinx Serialization, Ktor, Coil, Apache POI (Excel)
- **Cloud:** Firebase Cloud Firestore (`gitlive` / Firebase Kotlin SDK)
- **Testing:** Desktop unit & service tests (10 test files)

## Local Setup
1. Set your Firebase Web API key as an environment variable before running locally:
   ```powershell
   $env:FIREBASE_API_KEY = "your-firebase-api-key"
   ```
2. Run the desktop application:
   ```bash
   ./gradlew :composeApp:run
   ```

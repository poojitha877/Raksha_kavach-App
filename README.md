# Raksha-Kavach

Raksha-Kavach is an offline-first Worker Safety Auditor Android app for construction and factory workers. It helps workers choose their daily task, verify required PPE, understand the current risk level, log near-miss incidents, take a daily safety quiz, review safety history, and receive start-of-day PPE reminders.

Tagline: **Your Daily Safety Shield**

## Project Status

- Complete Jetpack Compose Android app
- Builds successfully with Gradle
- Works offline with local Room storage
- Minimum SDK: 26
- Target SDK: 36
- Compile SDK: Android 16 / API 36.1
- Kotlin/JVM target: 17

## Important Package Notes

The source namespace is:

```text
com.example.rakshakavach
```

The installed application id is currently:

```text
com.example.kabaddi_arena
```

This is intentional in the current project state because Android Studio was still launching the app with the older package id from cached run configuration metadata. The manifest explicitly declares:

```text
com.example.rakshakavach.MainActivity
```

The verified launch component is:

```text
com.example.kabaddi_arena/com.example.rakshakavach.MainActivity
```

## Features

### Splash Screen

- High-visibility safety logo
- App name and tagline
- Auto navigation to landing screen

### Landing Screen

- Safety-themed hero section
- App purpose summary
- Login, Register, and Continue as Guest actions

### Register

- Name
- Worker ID
- Role selection: Worker or Supervisor
- Password
- Local Room database persistence

### Login

- Worker ID and password validation
- Room-backed offline authentication

### Guest Mode

- Allows full app usage without registration
- Stores temporary local records under a guest user id

### Dashboard

- Welcome message
- Safety score
- Safe streak days
- Completed checks, incidents, and quiz average summary
- Quick actions for daily check, incident log, quiz, and history

### Task Selector

Supported tasks:

- Welding
- Height Work
- Digging Trench
- Machine Operation
- Electrical Work
- Chemical Handling
- Road Construction

Each task has a specific PPE checklist and injury warning.

### Safety Checklist

- Selected task display
- Simulated PPE avatar scan illustration
- PPE checkboxes
- Safety completion percentage
- Reusable risk meter component
- Missing PPE injury warning
- Room-backed checklist history
- Safety score improves for complete checks

Risk levels:

- 0-40%: High Risk
- 41-75%: Medium Risk
- 76-100%: Low Risk

### Incident / Near-Miss Log

- Task selection
- Incident type selection
- Description
- Automatic date/time
- Severity: Low, Medium, High
- Room-backed incident list
- Delete incident support

### Daily Safety Quiz

- 10 multiple-choice safety questions
- One-question-at-a-time flow
- Score result screen
- Bonus points contribute to safety score
- Quiz results saved in Room

### Safety History

Shows:

- Completed safety checks
- Incident logs
- Quiz scores
- Safety score progress
- Safe streak summary

### Reminder Feature

- Android notification channel
- Android 13+ runtime notification permission handling
- WorkManager periodic daily reminder
- Reminder message:

```text
Raksha-Kavach Reminder: Complete your PPE safety check before starting work.
```

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- MVVM architecture
- Room Database
- KSP for Room code generation
- Navigation Compose
- WorkManager
- NotificationManager / notification channels
- AndroidX Lifecycle ViewModel
- Gradle Kotlin DSL

## Architecture

The app follows a practical MVVM structure:

```text
com.example.rakshakavach
|
|-- MainActivity.kt
|-- navigation
|   |-- AppNavigation.kt
|-- data
|   |-- local
|   |   |-- AppDatabase.kt
|   |   |-- dao
|   |   |-- entity
|   |-- model
|   |-- repository
|-- ui
|   |-- components
|   |-- screens
|   |-- theme
|-- utils
|-- viewmodel
|-- worker
```

### Data Layer

Room stores all offline data:

- Users
- Safety checks
- Near-miss incidents
- Quiz results

### Repository Layer

`SafetyRepository` centralizes database access for:

- Registration
- Login
- Saving safety checks
- Saving and deleting incidents
- Saving quiz results
- Observing history flows

### ViewModel Layer

ViewModels expose UI state and coordinate repository calls:

- `AuthViewModel`
- `SafetyViewModel`
- `IncidentViewModel`
- `QuizViewModel`

### UI Layer

All UI is written in Jetpack Compose. There are no XML layouts.

Reusable UI components include:

- `SafetyScaffold`
- `SafetyLogo`
- `LargeSafetyButton`
- `InfoCard`
- `StatCard`
- `DashboardActionCard`
- `RiskMeter`
- `WorkerAvatarCard`
- `ScoreProgress`

## Database Schema

### UserEntity

```text
id: Long
name: String
workerId: String
role: String
password: String
```

### SafetyCheckEntity

```text
id: Long
userId: Long
taskName: String
completedItems: Int
totalItems: Int
safetyPercentage: Int
riskLevel: String
dateTime: Long
```

### IncidentEntity

```text
id: Long
userId: Long
taskName: String
incidentType: String
description: String
severity: String
dateTime: Long
```

### QuizResultEntity

```text
id: Long
userId: Long
score: Int
totalQuestions: Int
dateTime: Long
```

## PPE Mapping

### Welding

- Helmet
- Welding goggles
- Gloves
- Safety boots
- Face shield

### Height Work

- Helmet
- Safety harness
- Non-slip boots
- Gloves

### Digging Trench

- Helmet
- Gloves
- Safety boots
- Reflective vest

### Machine Operation

- Helmet
- Ear protection
- Gloves
- Safety boots
- Goggles

### Electrical Work

- Insulated gloves
- Safety boots
- Helmet
- Face shield

### Chemical Handling

- Mask
- Gloves
- Goggles
- Safety boots
- Apron

### Road Construction

- Helmet
- Reflective vest
- Safety boots
- Gloves
- Mask

## Safety Score Logic

The dashboard score is calculated locally from Room data:

- Base score starts at 60
- Perfect safety checks add points
- Quiz results add bonus points
- Incidents subtract points based on severity
- Final score is clamped from 0 to 100

Safe streak counts consecutive days with a 100% completed safety check.

## Setup

### Requirements

- Android Studio
- Android SDK with API 36 installed
- JDK 17, or Android Studio bundled JBR
- Emulator or Android device running Android 8.0 / API 26 or newer

### Open in Android Studio

1. Open Android Studio.
2. Select **Open**.
3. Choose this project folder:

```text
C:\Users\BHARATH.H\AndroidStudioProjects\KabaddiArena
```

4. Let Gradle sync complete.
5. Select the `app` run configuration.
6. Run on an emulator or connected device.

## Build Commands

From the project root:

```powershell
.\gradlew.bat :app:assembleDebug
```

Run unit tests:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

Install the debug APK manually:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Launch manually:

```powershell
adb shell am start -n com.example.kabaddi_arena/com.example.rakshakavach.MainActivity
```

## Verified Build

The debug build has been verified successfully with:

```powershell
.\gradlew.bat :app:assembleDebug
```

The generated APK is located at:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## Troubleshooting

### Activity class does not exist

If Android Studio shows:

```text
Activity class {com.example.kabaddi_arena/com.example.rakshakavach.MainActivity} does not exist
```

Try:

1. Sync Gradle: **File > Sync Project with Gradle Files**
2. Rebuild: **Build > Rebuild Project**
3. Uninstall the old app from the emulator/device
4. Run again

Manual cleanup:

```powershell
adb uninstall com.example.kabaddi_arena
.\gradlew.bat :app:assembleDebug
adb install -r app\build\outputs\apk\debug\app-debug.apk
adb shell am start -n com.example.kabaddi_arena/com.example.rakshakavach.MainActivity
```

### Notification permission

On Android 13 and newer, allow notification permission when prompted. If denied, the app still works, but daily reminder notifications will not appear.

### WorkManager reminder timing

The daily reminder is scheduled around the start of the work day. Android may delay background work depending on device battery optimization and system scheduling rules.

## Design Direction

Raksha-Kavach uses an industrial high-visibility visual style:

- Yellow and black primary palette
- Large touch targets
- Readable cards
- Clear risk colors
- Material 3 components
- Responsive Compose layouts
- Lightweight animations

## Future Improvements

Possible next steps:

- Supervisor dashboard
- Export history report as PDF
- Password hashing
- Cloud sync
- Multi-language support
- Camera-based PPE detection
- Real 3D worker avatar
- Configurable reminder time


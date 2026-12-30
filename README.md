<div align="center">
  <img src="assets/kol-eish-logo.png" alt="كُل عيش app logo" width="220" />
  <h1>كُل عيش | Kol Eish</h1>
  <p><strong>Discover recipes. Plan your week. Make every meal easier.</strong></p>
  <p dir="rtl">اكتشف وصفاتك، خطّط أسبوعك، وخلّي الأكل أسهل.</p>
  <p>
    <img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" alt="Android" />
    <img src="https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
    <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
    <img src="https://img.shields.io/badge/Backend-Firebase-FFCA28?logo=firebase&logoColor=black" alt="Firebase" />
    <img src="https://img.shields.io/badge/Status-In%20Development-orange" alt="In development" />
  </p>
</div>

---

## About the Project

**كُل عيش (Kol Eish)** is a native Android food discovery and weekly meal-planning application built with **Kotlin** and **Jetpack Compose**.

The app helps users discover meals, search by meal name or ingredient, view complete recipes and cooking videos, and organize meals across a weekly schedule. The experience is designed with an Arabic-first, right-to-left interface and a simple visual identity inspired by the Egyptian phrase **"كل عيش يا حمادة"**.

This repository is the Android Native implementation of a collaborative, cross-platform Food Planner practice project. The Android app uses Firebase services to support authentication, cloud-based meal data, and per-user meal plans.

## UI Preview

The following image presents the current design direction and the main application flows. It is a design reference; it does not imply that every screen or feature has already been implemented.

<div align="center">
  <img src="assets/ui-preview.png" alt="Kol Eish Android app UI preview showing onboarding, authentication, meal discovery, recipe details, weekly planner and account screens" width="100%" />
</div>

## Core Features

The following features describe the target application scope. Their implementation status should be updated as development progresses.

| Feature | Description |
|---|---|
| Guest access | Start using the app through Firebase Anonymous Authentication without creating an account. |
| Account authentication | Sign in or create an account using email and password. Optional provider sign-in can be added through Firebase Authentication. |
| Meal discovery | Browse a feed of meals organized into categories such as breakfast, lunch, dinner, snacks, and desserts. |
| Search and filters | Search by meal name or ingredient and filter results by category or dietary tag. |
| Recipe details | View the meal description, ingredients with measurements, preparation time, and step-by-step instructions. |
| Cooking videos | Watch the recipe tutorial in an embedded player with standard playback controls. |
| Weekly meal planner | Assign meals to days of the week and meal slots, then review the complete weekly plan. |
| Plan management | Add, edit, or remove planned meals. |
| Cloud synchronization | Store each user's meal plan in Firestore and keep it associated with their Firebase UID, including anonymous guest UIDs. |
| Offline support | Use Firestore offline persistence to access previously loaded data when connectivity is unstable. |
| Account and settings | View account information and manage available application preferences and session actions. |

## Technology Stack

| Technology | Purpose |
|---|---|
| **Kotlin** | Primary Android development language. |
| **Jetpack Compose** | Declarative UI toolkit for building the application screens. |
| **Firebase Authentication** | Anonymous guest access and email/password authentication; additional providers are optional. |
| **Cloud Firestore** | Shared meal catalogue and user-specific meal plans. |
| **AndroidX Media3 / ExoPlayer** | Cooking-video playback. |
| **Android Studio** | Development environment and build tooling. |

> The project requirements specify the Android Native track with Kotlin, Jetpack Compose or XML, Firebase Authentication, Cloud Firestore, and ExoPlayer / Media3. This repository follows the Kotlin + Jetpack Compose path.

## High-Level Architecture

```mermaid
flowchart TD
    A[Jetpack Compose UI] --> B[Application State and Actions]
    B --> C[Firebase Authentication]
    B --> D[Cloud Firestore]
    A --> E[Media3 Player]
    D --> F[Meals Catalogue]
    D --> G[Users and Meal Plans]
```

The diagram describes the intended high-level integration between the Android interface, Firebase services, and the cooking-video player. It is not a claim about the final package structure or a completed architecture implementation.

## Firebase Setup

A Firebase project is required to run the application with its cloud features.

1. Create a project in the [Firebase Console](https://console.firebase.google.com/).
2. Register an Android application using the exact `applicationId` configured in the project's Gradle files.
3. Add the generated `google-services.json` to the Android app module, normally `app/google-services.json`.
4. Add and configure the Firebase SDKs used by the project.
5. In **Firebase Authentication**, enable:
   - **Anonymous** authentication for guest access.
   - **Email/Password** authentication for registered accounts.
   - Any additional sign-in providers only if they are implemented and configured in the app.
6. Create a **Cloud Firestore** database.
7. Apply and test security rules that protect user-specific meal plans.
8. Populate the `meals` collection with the shared seed data, including valid image and cooking-video URLs.

Keep Firebase service-account private keys and other server credentials out of the repository. Review the project's Firebase configuration and repository policy before deciding whether to commit `google-services.json`.

## Firestore Data Model

The application requirements define the following collections and fields.

### `meals/{mealId}`

| Field | Type | Description |
|---|---|---|
| `title` | String | Meal name. |
| `category` | String | Meal category, such as breakfast or dinner. |
| `imageUrl` | String | Meal thumbnail or cover image URL. |
| `videoUrl` | String | Cooking tutorial video URL. |
| `prepTimeMinutes` | Number | Estimated preparation time in minutes. |
| `ingredients` | Array | Ingredients and their measurements. |
| `steps` | Array | Ordered cooking instructions. |
| `tags` | Array | Dietary or descriptive tags used for filtering. |

### `users/{uid}`

The document ID is the Firebase Authentication UID.

| Field | Type | Description |
|---|---|---|
| `isGuest` | Boolean | Indicates whether the user is using an anonymous account. |
| `displayName` | String | User's display name. |
| `createdAt` | Timestamp | Account creation timestamp. |

### `users/{uid}/meal_plans/{planId}`

| Field | Type | Description |
|---|---|---|
| `mealId` | String / Reference | ID or reference of the selected meal. |
| `mealTitle` | String | Meal title stored with the plan entry. |
| `mealImageUrl` | String | Meal image URL stored with the plan entry. |
| `dayOfWeek` | String | Day assigned to the meal. |
| `slot` | String | Meal slot, such as breakfast, lunch, or dinner. |
| `createdAt` | Timestamp | Plan entry creation timestamp. |

## Firestore Security Rules

The requirements specify that authenticated users, including anonymous guests, can read meals, while each user's meal-plan documents can only be read or written by that same authenticated user.

The following is a starting point for those two access rules. Review it against the complete application data model before deploying it. It intentionally does not define access to the `users` documents; add an explicit policy for those documents when implementing profile operations.

```javascript
rules_version = '2';

service cloud.firestore {
  match /databases/{database}/documents {
    match /meals/{mealId} {
      allow read: if request.auth != null;
    }

    match /users/{userId}/meal_plans/{planId} {
      allow read, write: if request.auth != null
                        && request.auth.uid == userId;
    }
  }
}
```

## Getting Started

### Prerequisites

- Android Studio with a compatible Android SDK.
- A JDK version supported by the project's Gradle configuration.
- Git.
- A Firebase project configured as described above.

### Clone the Repository

```bash
git clone https://github.com/<YOUR_USERNAME>/<YOUR_REPOSITORY>.git
cd <YOUR_REPOSITORY>
```

Replace the placeholders with the actual GitHub repository details.

### Open and Run

1. Open the cloned project in Android Studio.
2. Add the Firebase configuration file to the Android app module.
3. Sync the project with Gradle.
4. Select an emulator or connected Android device.
5. Run the application from Android Studio.

You can also build a debug APK from the repository root if the project uses the standard Gradle Android build setup:

```bash
./gradlew assembleDebug
```

## Development Roadmap

The milestones below follow the shared Food Planner project specification.

| Phase | Focus | Main Deliverables |
|---|---|---|
| **1** | Setup and Authentication | Firebase connection, guest login, session persistence, and account authentication. |
| **2** | Discovery and Search | Seeded meal collection, home feed, category filters, and keyword search. |
| **3** | Meal Details and Video | Recipe details, ingredients, step-by-step instructions, and working video playback. |
| **4** | Meal Planning and Sync | Add, edit, and remove weekly plan entries with Firestore synchronization and security rules. |
| **5** | Polish and Team Demo | Offline testing, UI refinement, optional account upgrade, and project demonstration. |

## Team Workflow

For collaborative development, use a feature-branch workflow:

1. Create a branch for each feature or fix.
2. Keep commits focused and descriptive.
3. Open a pull request before merging into the main branch.
4. Review changes and test affected user flows before merging.
5. Keep the Firestore schema and application behavior consistent across platform implementations.

## Project Requirements

The application scope is based on the team's **Food Planner Application Requirements Specification**. The Android implementation targets the Native Android track and shares the defined Firebase data model and core user flows with the other platform tracks.

---

<div align="center">
  <strong>كُل عيش — من اختيار الوصفة إلى تنظيم جدولك الأسبوعي.</strong>
  <br />
  <sub>Built with Kotlin, Jetpack Compose, and Firebase.</sub>
</div>

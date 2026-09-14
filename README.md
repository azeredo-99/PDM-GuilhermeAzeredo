# Android Coursework

Four standalone Android apps built with Kotlin and Jetpack Compose, each exercising a different layer of the Android stack — from a first Compose screen to Firebase-backed persistence.

## Apps

### TaskManager
A task manager with account login and cloud-synced tasks, built on an MVVM architecture: **Firebase Auth** for login, **Firestore** for real-time task storage, Hilt for dependency injection, and a repository layer between the ViewModels and Firestore.

### MovieHub
A news-article reader (module name predates a scope change from a movie app to a news app): fetches articles, and lets the user save favourites to a local **Room** database via a repository/ViewModel layer.

### Calculator
A Jetpack Compose calculator with its own expression-evaluation logic (`CalculatorBrain`), decoupled from the UI (`CalculatorView`).

### HelloWorld
A first Compose screen — the starting point for the other three apps' project setup and theming.

## Tech stack

Kotlin · Jetpack Compose · Firebase (Auth, Firestore) · Room · Hilt · MVVM

## Running

Each app is a standalone Gradle project — open the folder (`TaskManager/`, `MovieHub/`, `Calculator/` or `HelloWorld/`) directly in Android Studio and run.

## Author

Guilherme Azeredo — [GitHub](https://github.com/azeredo-99) · [LinkedIn](https://www.linkedin.com/in/guilherme-azeredo-a11bb0254/)

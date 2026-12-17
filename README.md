# AppFitness 🏋️‍♂️

Aplicació mòbil de fitness desenvolupada com a projecte acadèmic per al cicle de Desenvolupament d'Aplicacions Multiplataforma (DAM2). L'objectiu principal de l'app és oferir un espai pràctic on gestionar el perfil d'usuari, registrar l'evolució del pes corporal i consultar el càlcul de l'IMC.

---

## 🚀 Funcionalitats Principals
- **Gestió de Perfil**: Visualització i edició de dades personals (nom, correu electrònic, data de naixement, gènere, alçada, pes actual, pes objectiu i objectiu fitness).
- **Seguiment de Pes**: Registre de nous registres de pes i càlcul automàtic de l'Índex de Massa Corporal (IMC) amb una utilitat específica.
- **Entrenaments**: Pantalla dedicada a la secció d'entrenaments.
- **Navegació Fluida**: Barra de navegació inferior (*Bottom Navigation*) per moure't ràpidament entre Perfil, Entrenament i Pes mitjançant Jetpack Navigation Compose.

---

## 🛠️ Tecnologies i Stack
- **Llenguatge**: Kotlin
- **UI Toolkit**: Jetpack Compose & Material 3
- **Navegació**: Jetpack Navigation Compose (`androidx.navigation`)
- **Components d'UI**: Selectors de data i menús desplegables adaptats a Compose.
- **Sistema de Build**: Gradle Kotlin DSL (`build.gradle.kts`) amb Version Catalogs (`libs.versions.toml`).
- **Proves**: JUnit (proves unitàries).

---

## 💻 Com executar el projecte
1. Obre el projecte amb **Android Studio**.
2. Espera que es completi la sincronització de Gradle.
3. Selecciona un dispositiu virtual (emulador) o físic amb **Android 7.0 (API 24) o superior**.
4. Prem el botó **Run ▶️** per compilar i executar l'aplicació.

---
*Projecte desenvolupat per a les assignatures de Programació Multimèdia i Dispositius Mòbils i Desenvolupament d'Interfícies (DAM2).*

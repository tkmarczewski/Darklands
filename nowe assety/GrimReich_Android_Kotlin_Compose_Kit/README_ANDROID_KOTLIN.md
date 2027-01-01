# GRIMREICH — Pakiet Android / Kotlin (Jetpack Compose)

## Jak wgrać do projektu Android Studio (3 kroki)
1. Skopiuj cały folder `app/src/main/res/drawable-nodpi/` do swojego `app/src/main/res/`.
   - Wszystkie 53 grafiki są już poprawnie nazwane pod Androida (małe litery, podkreślenia) i wrzucone do `drawable-nodpi`, więc nie skalują się błędnie na gęstościach ekranu.
   - **Portrety:** w katalogu są tymczasowe sylwetki `portrait_wanderer.png` i `portrait_shadow_enemy.png` (żeby projekt od razu się kompilował). Podmień je na wygenerowane portrety malarskie (zapisane jako `portrait_wanderer.jpg` lub `.png` — usuń wtedy plik zastępczy o tej samej nazwie bazowej).
2. Skopiuj pliki `.kt` z `app/src/main/java/com/grimreich/` do swojego pakietu (jeśli Twój `applicationId` / `namespace` jest inny niż `com.grimreich`, popraw `package` i `import com.grimreich.R` na górze plików).
3. Upewnij się, że w `app/build.gradle.kts` masz standardowe zależności Jetpack Compose + ViewModel Compose:
   ```kotlin
   implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
   ```

## Co zawiera kod
- `GrimReichTheme.kt` — pełna paleta diegetyczna (mosiądz, żeliwo, lak Trybunału, fiolet Echa) i typografia.
- `GrimReichModels.kt` — stan gry (`GrimGameState`) i działający `GrimReichViewModel` z logiką wszystkich 3 ekranów.
- `GrimReichComponents.kt` — autorski renderer **prawdziwego 9-slice w Compose** (`NineSlicePanel`), kafelkowane tło (`TiledGrimBackground`), mosiężne paski pomiarowe (`GrimGaugeBar`), nitowane przyciski ze stanem wciśnięcia (`GrimTactileButton`), ramka portretu (`GrimPortraitFrame`) i dolne zakładki (`GrimBottomNavBar`).
- `GrimReichScreens.kt` — wszystkie 3 ekrany (*Puste Drogi*, *Starcie Wymazania*, *Rejestr Prawdy*) z `WindowInsets.safeDrawing` (kamera/notch nie ucina interfejsu w poziomie).
- `MainActivity.kt` — przykładowa aktywność w trybie `SENSOR_LANDSCAPE` + `enableEdgeToEdge()`.

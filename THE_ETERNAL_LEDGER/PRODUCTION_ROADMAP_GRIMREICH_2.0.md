# MASTER ROADMAP PROCESOWY: GRIMREICH 2.0 (OD FAZY MVI DO STABILNEJ WERSJI PRODUCTION)

Dokładny plan procesu produkcyjnego opisujący wszystkie kroki niezbędne do przekształcenia obecnego fundamentu w pełną, stabilną i dopracowaną grę gotową do wydania (v2.0 Gold Master).

---

## 📌 FAZA A: SOLIDNE FUNDAMENTY ARCHITEKTONICZNE [ZREALIZOWANO ✅]
- [x] Immutowalny silnik Reducera `OntologicalEngine` (`(GameState, GameAction) -> GameState`).
- [x] Trwałość danych `OntologicalSaveManager` (Kotlinx.Serialization + DataStore).
- [x] Ładowarka assetów `LedgerAssetLoader` (parser questów JSON).
- [x] Reaktywny ViewModel MVI `OntologicalGameViewModel`.
- [x] Dedykowane ekrany w Jetpack Compose: `HollowRoadsScreen`, `ErasureCombatScreen`, `LedgerCodexScreen`.
- [x] Pakiet zautomatyzowanych testów jednostkowych UT (`167/167 passed`).
- [x] Wdrożenie i uruchomienie na żywo na emulatorze Android (Pixel 10 Pro).

---

## 📌 FAZA B: PEŁNA KOMPLETACJA ZAWARTOŚCI I SCHEMATÓW DANYCH (CONTENT ENGINE)
1. **Pełny Importer 53 Questów i Dialogów Kronikarskich (`assets/grimreich/`)**
   - Impartacja 53 zadań (*Verdict 1-5, Blood 1-8, Meta 1-7, Intrigue 10, Anomaly 10, Beast 10, Drama 10*).
   - Drzewa dialogowe uzależnione od wskaźnika `echoPerception` oraz wyroków Trybunału.
   - *Test UT:* `LedgerFullContentTest` walidujący 100% schematów questów.

2. **Bestiariusz Odrzutów i Organizmów Systemowych (`BestiaryEngine`)**
   - Zdefiniowanie 20+ rodzajów przeciwników (*Odrzuty/Hollows*, *Dzieci Pęknięcia/Splinters*, *Prorocy*, *Kolosy Kosmiczne*).
   - Zdolności przeciwników kradnące Masę Ontologiczną i nakładające Piętna Traumy.
   - *Test UT:* `BestiaryCombatLogicTest`.

---

## 📌 FAZA C: ROZBUDOWA INTERFEJSU I GLITCH SYSTEM UI (`:core:designsystem`)
1. **Dynamiczny System Zakłóceń Wizualnych (`GlitchEffect System`)**
   - Shader/Canvas zakłóceń audio-wideo zależny od wskaźników `metaAwareness` oraz spadku `stability` (<30%).
2. **Pełny Gothic Design System M3**
   - Dedykowane ramki grawerowane, przyciski z fakturą kamienia/szkła, typografia gotycka/mono.
3. **Ekran Mapy Geometrii Świata i Pustych Dróg (`Hollow Roads Navigator`)**
   - Wizualizacja 7 Fenomenów Pęknięcia na sferze ontologicznej.

---

## 📌 FAZA D: AUDIOSFERA I SZYNA DŹWIĘKOWA (`AudioEventBus`)
1. **Wdrożenie 27 Pieśni Szyfru (`assety/OST/OGG/`)**
   - Szyna zdarzeń dźwiękowych `AudioEventBus` słuchająca akcji `GameAction`.
   - Dynamiczne przejścia muzyczne między eksploracją Pustych Dróg, Starciem Wymazania a Trybunałem.
2. **Efekty Dźwiękowe Glitcha i Szeptów Echa**
   - Odtwarzanie dźwięków szumu statycznego przy wysokim `echoPerception`.

---

## 📌 FAZA E: ZAAWANSOWANE SYSTEMY ROZGRYWKI (ADVANCED ENGINE RULES)
1. **Mechanika 7 Wersji Ja (*Unity of Seven*)**
   - System zjednoczenia aspektów (*Wrath, Fear, Hope, Void, Light, Shadow, Peace*).
2. **Mechanika Awansu Warstw Symulacji (L1 ➔ L5: The Breath)**
   - Osiągnięcie stanu `ontologicalLevel = 12` i `stability = 100`.
   - Sekwencja finałowa: czyszczenie UI, zmiana kolorystyki na złotą i wyciszenie Trybunału.
3. **System Szyfrowanych Zapisów & Auto-Save Conflation**
   - Zapis w osobnym wątku `Dispatchers.IO`, Conflated Flow (odporność na crash/wipe).

---

## 📌 FAZA F: WERYFIKACJA, STABILIZACJA I JAKOŚĆ (QUALITY ASSURANCE & HARDENING)
1. **Pakiet Testów Jednostkowych i Integracyjnych (UT Target: 100% Pass)**
   - Testy silnika, zapisu, dialogów, questów i renderowania ekranów w Compose.
2. **Testy Wydajnościowe i Profilowanie (Perfetto / Android Profiler)**
   - Weryfikacja 60 FPS w Compose, zero wycieków pamięci, instant resume.
3. **Testy Pętli Rozgrywki (End-to-End Campaign Test)**
   - Automatyczny test symulacji całej kampanii od wykreowania Kotwicy w L1 do oddechu w L5.

---

## 🏁 KRYTERIA UZNANIA GRY ZA GOTOWĄ DO STABILNEJ PRODUKCJI (GOLD MASTER CHECKLIST)
- [ ] Wszystkie 53 questy i dialogi są grywalne z binarnymi wyrokami.
- [ ] 27 utworów muzycznych odtwarza się dynamicznie przez `AudioEventBus`.
- [ ] System walki wymazania działa w 100% deterministycznie.
- [ ] Pęta zjednoczenia 7 Ja doprowadza do Warstwy 5 (The Breath) i złotej sekwencji końcowej.
- [ ] Zapis i wczytywanie gry jest w 100% odporne na uszkodzenia danych.
- [ ] Wszystkie testy jednostkowe (UT) i integracyjne przechodzą bez błędów.
- [ ] Profiler wykazuje stabilne 60 FPS, brak wycieków pamięci i instant resume.

---
*Dokument produkcyjny zatwierdzony dla repozytorium GrimReich 2.0.*

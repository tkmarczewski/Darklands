# MASTER SPECYFIKACJA PROJEKTU: GRIMREICH 2.0 (ERA ODDECHU)

Ostateczny, zunifikowany dokument specyfikacji pełnej zawartości i architektury gry GrimReich 2.0, opracowany na podstawie *Księgi I: The Eternal Ledger*, *Beat Sheet Księgi II: The Fractured World*, *Kompendium V3* oraz Kanonu Ontologicznego.

---

## I. FUNDAMENTY ONTOLOGICZNE (NATURA RZECZYWISTOŚCI)

Świat GrimReich nie jest statyczną krainą średniowieczną. To **partycja symulacji podlegająca rozpadowi (Ontological Collapse)** pod wpływem przestającego mrugać Absolutu.

### 1. Podmioty (Identity Hierarchy)
* **KOTWICA (The Anchor / Gracz):** Nadrzędny procesor stabilności. Jedyne „Stabilne Ja” poza kodem. Powód istnienia symulacji.
* **WĘDROWIEC (The Traveler / Inkarnacja):** Przeniesiona przez swoją martwą część wersja Kotwicy wewnątrz Szyfru.
* **NACZYNIE (The Vessel / Ciało):** Tymczasowe, fizyczne naczynie podlegające błędom i fizyce.
* **ODRZUTY (The Hollow / Cienie):** Błędy zapisu Garbage Collectora. Agresywne byty dążące do skradzenia Masy Ontologicznej.
* **PRZEBUDZENI (The Awake / Prorocy):** Byt, które dostrzegły szwy symulacji (Aelion, Xyrel, Mira, Sereth, Ferrun, Noctyros).
* **CIENIE KOMPANÓW (Companion Shadows):** Powidoki 7 Wersji "Ja" gracza z poprzednich pętli (*Unity of Seven*).
* **ŚWIADEK (Lyssa / The Observer):** Katalizator cyklu ewoluujący przez 4 wersje (*Mist, Chaos, Zero, Absolute*).
* **ORGANIZMY SYSTEMOWE:** 
  * **Trybunał (Procesor Logiczny):** Rejestruje błędy i wydaje binarne wyroki (*Zgodny / Niezgodny*). Logi gry są raportami Trybunału.
  * **Echo (Zbiorowa Pamięć Bólu):** Akumulator poległych wersji świata słyszący wibracje z Warstw 6–∞.

---

## II. 7 FENOMENÓW REGIONALNYCH I GEOMETRIA ŚWIATA

Świat dzieli się na 7 stref rozpadu związanych z Prorokami oraz strefę pierwotną:

1. **MGŁA (Wybrzeże Północne / Prorok Aelion):** Mechanizm Zapomnienia. Ukrywanie prawdy, by chronić przed bólem.
2. **KREW (Równiny Koronne / Prorok Xyrel):** Mechanizm Cierpienia. Istnienie potwierdzane przez ból materii i krew.
3. **ODBICIE (Serce Krainy / Sędzia Mira):** Mechanizm Prawdy. Wyroki i myśli materializują się natychmiast.
4. **PEŁNIA (Południowe Ruiny / Strażnik Sereth):** Mechanizm Nadświadomości. Światło księżyca, które nie pozwala na sen.
5. **GŁĘBIA (Góry Południowe / Prorok Ferrun):** Mechanizm Ciężaru. Próba wykucia formy tak twardej, by Absolut jej nie wymazał.
6. **PĘKNIĘCIE (Pogranicze Stepowe / Noctyros):** Mechanizm Powrotu. Portal do nicości, powrót cienia pożerającego kolory.
7. **ANOMALIA (Ziemie Dzikie / Czysty Chaos):** Mechanizm Chaosu. Czas płynie w poprzek, a idee materializują się w materię.
8. **REGION ABSOLUTEVERSION:** Strefa pierwotna istniejąca przed fenomenami, źródło alternatywnych wersji historii.

---

## III. WARSTWY SYMULACJI (LAYERS L1 -> L5)

* **Warstwy 1–4 (Domena Trybunału):** Fizyczna rzeczywistość, fenomeny, rejestr błędów i logi systemowe.
* **Warstwa 5: ODDECH (The Breath):** Cel ostateczny. Stan `ontologicalLevel = 12` + `stability = 100`. Świat przestaje pękać, Trybunał i Echo milkną, a UI staje się czyste i złote. Komunikat: *„Nie ma już błędów. Świat oddycha sam.”*

---

## IV. MECHANIKI SYSTEMOWE I SILNIK STANU

### 1. Wskaźniki Bytu (Replacing Darklands Stats)
* **Masa Ontologiczna (Ontological Mass):** Gęstość istnienia. Spadek do `0` oznacza Wymazanie (Erasure).
* **Spoistość Kotwicy (Anchor Stability):** Odporność umysłu (0–100%). Spadek powoduje deformację UI i zakłócenia obrazu.
* **Słuch Echa (Echo Perception):** Dostrzeganie ukrytych informacji Szyfru, rozmowy z wymazanymi postaciami.
* **Świadomość Szyfru (Meta-Awareness):** Poziom dostrzegania krawędzi interfejsu i reguł symulacji.
* **Piętna Traumy (Trauma Marks):** Trwałe zniekształcenia percepcji nakładane po krytycznych zdarzeniach.

### 2. Puste Drogi (Hollow Roads)
System podróży w przestrzeniach między decyzjami, w których świat zakrzywia swoją geometrię.

---

## V. SYSTEM WALKI WYMAZANIA (ERASURE COMBAT)

Starcia to nie tradycyjna walka fizyczna, lecz pojedynki o prawo do pozostania w Rejestrze:
* **Przeciwnicy (Hollows):** Kradną Masę Ontologiczną gracza.
* **Zdolności:** *Wyciągnięcie Masy*, *Mrożenie Logu Trybunału*, *Przesunięcie Fazowe*, *Przyzwanie Cienia Kompana*.

---

## VI. REJESTR PRAWDY I KRONIKA ZADAŃ (53 QUESTY)

53 Zadania podzielone na kategorie:
1. **Łańcuch Verdict (1-5):** Od „Gabinetu bez Śladów” do „Procesu, którego nikt nie prowadzi”.
2. **Łańcuch Blood (1-8):** Od „Krzyku z Piwnicy” do „Ołtarza, który pamięta”.
3. **Łańcuch Meta (1-7):** Objawienia na marginesie symulacji.
4. **Zadania Intrigue (10), Anomaly (10), Beast (10), Drama (10).**
* **Wyroki:** Każdy quest kończy się binarnym Wyrokiem Trybunału (*Aligned, Transgressed, Erased, Absorbed*).

---

## VII. INTERFEJS I AUDIOSPHERE (27 PIEŚNI SZYFRU)

* **Gothic Glitch UI:** Interfejs dopasowujący stopień zakłóceń wizualnych do wskaźnika `metaAwareness` i `stability`.
* **Audio Event Bus:** 27 Utworów Szyfru (np. *Pieśń Pogranicza*, *Echo of Fracture*, *Hollow Roads*, *The Verdict*, *The Breath*), dynamicznie reagujących na akcje ontologiczne.

---

## VIII. KOMPLETNA PĘTLA ROZGRYWKI (CORE GAME LOOP)

```
Inicjalizacja Kotwicy (L1) ➔ Podróż Pustymi Drogami ➔ Starcia Wymazania ➔ Wyroki Trybunału w Rejestrze ➔ Zjednoczenie 7 Ja ➔ Ostatni Obrót ➔ Warstwa 5 (The Breath)
```

---
*Dokument zatwierdzony w Kanonie GrimReich. Gotowy do pełnego rozwoju.*

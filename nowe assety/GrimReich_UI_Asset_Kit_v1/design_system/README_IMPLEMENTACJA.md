# GRIMREICH — Kompletny Pakiet Assetów UI (V1)

## Dlaczego stary interfejs nie działał i co zostało zmienione
1. **Koniec z neonową zielenią i generycznym „dark-mode dashboardem”:** zamiast plastikowych niebiesko-szarych kart i jaskrawego `#00FF66` (który kojarzy się z cyberpunkiem/Matrixem, nie z Imperium), wprowadzono paletę diegetyczną z książki: **czernione żeliwo, patynowany mosiądz, mokry atrament, fiolet Liry Voss, lakowa czerwień Trybunału i stary papier rejestrowy**.
2. **Naprawiony układ pod ekran poziomy (safe-area):** usunięto ucinanie tytułu przez aparat/notch po lewej stronie (`--gr-safe-x` / margines min. 24 px), wyeliminowano wielkie puste dziury w Starcie Wymazania oraz ściśnięte kółka Relikwiarza.
3. **Koniec z emoji (👁, ⚡, ⚔):** wszystkie symbole zastąpiono spójnymi, dedykowanymi ikonami (PNG 256x256 z kanałem alfa + skalowalne SVG).
4. **Spójna hierarchia:** dolna nawigacja (`Puste Drogi`, `Starcie Wymazania`, `Rejestr Prawdy`) ma formę nitowanych zakładek archiwalnych, a akcje bojowe mają wyraźną wagę dotykową (min. 48–52 px).

## Zawartość paczki ZIP
- `ui/panels/` — 8 ram i kart typu 9-slice (margines cięcia 32 px dla Unity/Godot/CSS `border-image-slice: 32`):
  - `panel_archival_brass_9slice.png`, `panel_tribunal_crimson_9slice.png`, `panel_ledger_dark_9slice.png`, `panel_ledger_parchment_9slice.png`, `panel_iron_locked_9slice.png`
  - `frame_portrait_brass_256.png` (przezroczyste okno w środku pod portret Wędrowca / przeciwnika)
  - `card_zone_active_240x320.png`, `card_zone_locked_240x320.png`
- `ui/bars/` — szyna z podziałką rejestrową (`bar_track_brass_512x44.png`) + 3 wypełnienia (`anchor_amber`, `instability_crimson`, `memory_violet`)
- `ui/buttons/` — 6 przycisków (`brass` normal/pressed, `crimson` normal/pressed, `violet_seal`, `iron_disabled`)
- `ui/tabs/` — 3 zakładki dolnej nawigacji (`inactive`, `active_brass`, `active_crimson`)
- `ui/icons/selves_locked/` i `ui/icons/selves_unified/` — 14 medalionów dla **Siedmiu Wersji Ja** (*Gniew, Strach, Nadzieja, Pustka, Światło, Cień, Pokój*) w stanie zablokowanym i zjednoczonym
- `ui/icons/phenomena/` — 7 ikon stref (*Mgła, Krew, Odbicie, Pełnia, Głębia, Pęknięcie, Anomalia*) + pieczęć lakowa `wax_seal_locked.png`
- `ui/icons/hud/` + `ui/icons/svg/` — ikony zasobów (ułamany tryb *Masy Ontologicznej*, kropla *Echa*, *Kotwica*) i nawigacji
- `textures/` — 4 bezszwowe (tileable) tekstury 512x512 (łupek, ciemny rejestr, stary pergamin, szczotkowane żeliwo)
- `design_system/` — `tokens.json` (Unity/Godot/Flutter/Web) oraz gotowy arkusz `grimreich_ui.css`

## Zalecane fonty (darmowe Google Fonts z pełnym polskim zestawem znaków)
- Nagłówki i przyciski: **Cinzel** (lub **Cormorant Garamond Bold**)
- Tekst opisowy i wpisy: **Crimson Pro** (lub **Lora**)
- Stemple Trybunału i liczby: **IBM Plex Mono**

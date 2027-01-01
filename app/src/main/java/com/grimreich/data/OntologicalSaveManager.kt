package com.grimreich.data

import com.grimreich.domain.model.GameState
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Menedżer Trwałości i Zapisów Gry (OntologicalSaveManager).
 * Bezpiecznie serializuje i deserializuje immutowalny `GameState` do formatu JSON.
 */
@Singleton
class OntologicalSaveManager @Inject constructor() {

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        encodeDefaults = true
    }

    /**
     * Serializuje stan gry do postaci tekstu JSON.
     */
    fun serializeState(state: GameState): String {
        return json.encodeToString(state)
    }

    /**
     * Deserializuje tekst JSON do obiektu [GameState].
     * W przypadku błędu parsowania lub pustego tekstu zwraca domyślny, nowy [GameState].
     */
    fun deserializeState(jsonText: String): GameState {
        if (jsonText.isBlank()) return GameState()
        return try {
            json.decodeFromString<GameState>(jsonText)
        } catch (e: Exception) {
            GameState(
                eternalLog = listOf("BŁĄD SZYFRU: Uszkodzony zapis w pliku. Zainicjalizowano czystą Kotwicę.")
            )
        }
    }

    /**
     * Zapisuje stan gry do podanego pliku [targetFile].
     */
    fun saveToFile(state: GameState, targetFile: File): Boolean {
        return try {
            targetFile.parentFile?.mkdirs()
            val serialized = serializeState(state)
            targetFile.writeText(serialized)
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Wczytuje stan gry z podanego pliku [sourceFile].
     * Jeśli plik nie istnieje lub nastąpi błąd, zwraca domyślny [GameState].
     */
    fun loadFromFile(sourceFile: File): GameState {
        if (!sourceFile.exists() || sourceFile.length() == 0L) {
            return GameState()
        }
        return try {
            val content = sourceFile.readText()
            deserializeState(content)
        } catch (e: Exception) {
            GameState()
        }
    }
}

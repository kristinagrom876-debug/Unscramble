package com.example.unscramble

import com.example.unscramble.data.SCORE_INCREASE
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GameViewModelTest {
    private val viewModel = GameViewModel()

    @Test
    fun gameViewModel_IncorrectGuess_ErrorFlagSet() {
        viewModel.updateUserGuess("WRONG_WORD")
        viewModel.checkUserGuess()

        val currentGameUiState = viewModel.uiState.value
        assertTrue(currentGameUiState.isGuessedWordWrong)
        assertEquals(0, currentGameUiState.score)
    }

    @Test
    fun gameViewModel_Initialization_FirstWordLoaded() {
        val currentGameUiState = viewModel.uiState.value
        assertNotEquals("", currentGameUiState.currentScrambledWord)
        assertEquals(0, currentGameUiState.score)
        assertEquals(1, currentGameUiState.currentWordCount)
    }

    @Test
    fun gameViewModel_AllWordsGuessed_UiStateUpdatedCorrectly() {
        var currentGameUiState = viewModel.uiState.value
        var correctWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)

        repeat(10) {
            viewModel.updateUserGuess(correctWord)
            viewModel.checkUserGuess()
            currentGameUiState = viewModel.uiState.value
            if (!currentGameUiState.isGameOver) {
                correctWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)
            }
        }

        assertTrue(currentGameUiState.isGameOver)
    }

    @Test
    fun gameViewModel_WordSkipped_ScoreUnchangedAndWordCountIncremented() {
        val initialGameUiState = viewModel.uiState.value

        viewModel.skipWord()

        val currentGameUiState = viewModel.uiState.value
        assertEquals(initialGameUiState.score, currentGameUiState.score)
        assertEquals(initialGameUiState.currentWordCount + 1, currentGameUiState.currentWordCount)
    }
}
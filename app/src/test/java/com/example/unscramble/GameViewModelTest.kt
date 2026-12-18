package com.example.unscramble

import com.example.unscramble.data.SCORE_INCREASE
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.Assert.assertFalse
import com.example.unscramble.data.MAX_NO_OF_WORDS

class GameViewModelTest {
    private val viewModel = GameViewModel()

    @Test
    fun correctGuess_addsPointsAndClearsError() {
        val word = getUnscrambledWord(viewModel.uiState.value.currentScrambledWord)
        viewModel.updateUserGuess("wrong!")
        viewModel.checkUserGuess()
        viewModel.updateUserGuess(word.uppercase())
        viewModel.checkUserGuess()
        assertEquals(20, viewModel.uiState.value.score)
        assertFalse(viewModel.uiState.value.isGuessedWordWrong)
        assertEquals("", viewModel.userGuess)
    }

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

        repeat(MAX_NO_OF_WORDS) { round ->
            assertFalse(currentGameUiState.isGameOver)
            assertEquals(round + 1, currentGameUiState.currentWordCount)
            viewModel.updateUserGuess(correctWord)
            viewModel.checkUserGuess()
            currentGameUiState = viewModel.uiState.value
            if (!currentGameUiState.isGameOver) {
                correctWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)
            }
        }

        assertTrue(currentGameUiState.isGameOver)
        assertEquals(MAX_NO_OF_WORDS * SCORE_INCREASE, currentGameUiState.score)
        assertEquals(MAX_NO_OF_WORDS, currentGameUiState.currentWordCount)
        viewModel.resetGame()
        assertFalse(viewModel.uiState.value.isGameOver)
        assertEquals(0, viewModel.uiState.value.score)
    }

    @Test
    fun gameViewModel_WordSkipped_ScoreUnchangedAndWordCountIncreased() {
        val initialGameUiState = viewModel.uiState.value

        viewModel.skipWord()

        val currentGameUiState = viewModel.uiState.value
        assertEquals(initialGameUiState.score, currentGameUiState.score)
        assertEquals(initialGameUiState.currentWordCount + 1, currentGameUiState.currentWordCount)
    }
}

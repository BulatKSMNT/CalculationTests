package com.bul.calculationtests.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.bul.calculationtests.models.CardModels
import kotlin.random.Random

class MainViewModel : ViewModel() {
    private val _cards = mutableStateOf<List<CardModels>>(emptyList())
    val cards: List<CardModels> get() = _cards.value
    private val _userAnswers = mutableStateOf<List<Pair<Int, String>>>(emptyList())
    private val _cardColors = mutableStateOf<List<Pair<Int, Color>>>(emptyList())
    private val _lockedCards = mutableStateOf<Set<Int>>(emptySet())

    var unlockedCardCount by mutableIntStateOf(1)
        private set

    var gameCompleted by mutableStateOf(false)
        private set

    init {
        generateCards(5)
    }

    fun generateCards(count: Int) {
        val newCards = List(count) { index ->
            CardModels(getUniqueSeed() + index)
        }
        _cards.value = newCards

        _userAnswers.value = emptyList()
        _cardColors.value = emptyList()
        _lockedCards.value = emptySet()
        unlockedCardCount = 1
        gameCompleted = false
    }

    private fun getUniqueSeed(): Long {
        return System.nanoTime() + Random.nextLong(1000000)
    }

    fun updateUserAnswer(cardIndex: Int, value: String) {
        if (isValidInput(value)) {
            _userAnswers.value = _userAnswers.value
                .filterNot { it.first == cardIndex } +
                    Pair(cardIndex, value)
        }
    }

    private fun isValidInput(value: String): Boolean {
        return value.isEmpty() ||
                value == "-" ||
                (value.toIntOrNull() != null && value.toIntOrNull() in -100..100)
    }

    fun checkResult(cardIndex: Int): Boolean {
        val userAnswer = getUserAnswer(cardIndex).toIntOrNull()
        val card = _cards.value.getOrNull(cardIndex) ?: return false

        val isCorrect = userAnswer != null && card.isCorrect(userAnswer)

        _cardColors.value = _cardColors.value
            .filterNot { it.first == cardIndex } +
                Pair(cardIndex, if (isCorrect) Color.Green else Color.Red)
        _lockedCards.value = _lockedCards.value + cardIndex

        if (cardIndex == unlockedCardCount - 1 && unlockedCardCount < _cards.value.size) {
            unlockedCardCount++
        }

        if (_lockedCards.value.size == _cards.value.size) {
            gameCompleted = true
        }

        return isCorrect
    }

    fun getCardColor(cardIndex: Int): Color {
        return _cardColors.value.find { it.first == cardIndex }?.second ?: Color.Unspecified
    }

    fun isCardLocked(cardIndex: Int): Boolean {
        return cardIndex in _lockedCards.value
    }

    fun getUserAnswer(cardIndex: Int): String {
        return _userAnswers.value.find { it.first == cardIndex }?.second ?: ""
    }


    val correctAnswersCount: Int
        get() = _cards.value.indices.count { cardIndex ->
            val userAnswer = getUserAnswer(cardIndex).toIntOrNull()
            val card = _cards.value.getOrNull(cardIndex)
            userAnswer != null && card?.isCorrect(userAnswer) == true
        }

    val incorrectAnswersCount: Int
        get() = _cards.value.size - correctAnswersCount
}
package com.example.ipakyulimobilecardsscreen.presentation.screen.cards.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ipakyulimobilecardsscreen.R
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.BY_BIG_ITEM
import com.example.ipakyulimobilecardsscreen.utils.constants.LocalConstants.BY_LITTLE_ITEM
import com.example.ipakyulimobilecardsscreen.domain.model.CardByCurrency
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetCardsUseCase
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardViewModel @Inject constructor(
    private val getCardsUseCase: GetCardsUseCase
): ViewModel() {

    private val _cards = MutableStateFlow<NetworkResult<List<CardByCurrency>>>(NetworkResult.Loading)
    val cards: StateFlow<NetworkResult<List<CardByCurrency>>> = _cards

    private val _cardFlippedState = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val cardFlippedState: StateFlow<Map<String, Boolean>> = _cardFlippedState

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing

    private val _sortType = MutableStateFlow(BY_BIG_ITEM)
    val sortType: StateFlow<Int> = _sortType

    val sortIconRes: StateFlow<Int> = _sortType.map { getSortIcon(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = getSortIcon(BY_BIG_ITEM)
        )

    init { getAllCards() }

    fun onRefresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _cards.value = getCardsUseCase()
            _isRefreshing.value = false
        }
    }

    fun onCardFlipped(cardId: String) {
        _cardFlippedState.update { currentStates ->
            val newStates = currentStates.toMutableMap()
            newStates[cardId] = !(currentStates[cardId] ?: false)
            newStates
        }
    }

    fun onSortToggled() {
        _sortType.update { currentSortType ->
            if (currentSortType == BY_BIG_ITEM) BY_LITTLE_ITEM
            else BY_BIG_ITEM
        }
    }

    private fun getSortIcon(sortType: Int) =
        if (sortType == BY_BIG_ITEM)
            R.drawable.icon_sort_by_little
        else
            R.drawable.icon_sort_by_big


    private fun getAllCards() {
        viewModelScope.launch {
            _cards.value = NetworkResult.Loading
            _cards.value = getCardsUseCase()
        }
    }

}

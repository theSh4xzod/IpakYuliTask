package com.example.ipakyulimobilecardsscreen.presentation.screen.home.main.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ipakyulimobilecardsscreen.domain.model.BankingServices
import com.example.ipakyulimobilecardsscreen.domain.model.CardByCurrency
import com.example.ipakyulimobilecardsscreen.domain.model.TransactionHistory
import com.example.ipakyulimobilecardsscreen.domain.model.Useful
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetBankingServicesUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetCardsUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetTransactionHistoryUseCase
import com.example.ipakyulimobilecardsscreen.domain.usecase.GetUsefulUseCase
import com.example.ipakyulimobilecardsscreen.utils.constants.CardsGroupByCurrency
import com.example.ipakyulimobilecardsscreen.utils.state.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getBankingServicesUseCase: GetBankingServicesUseCase,
    private val getUsefulUseCase: GetUsefulUseCase,
    private val getTransactionHistoryUseCase: GetTransactionHistoryUseCase,
    private val getCardsUseCase: GetCardsUseCase
): ViewModel() {

    private val _bankingServices = MutableStateFlow<NetworkResult<List<BankingServices>>>(NetworkResult.Loading)
    val bankingServices: StateFlow<NetworkResult<List<BankingServices>>> = _bankingServices

    private val _useful = MutableStateFlow<NetworkResult<Useful>>(NetworkResult.Loading)
    val useful: StateFlow<NetworkResult<Useful>> = _useful

    private val _transactionHistory = MutableStateFlow<NetworkResult<List<TransactionHistory>>>(NetworkResult.Loading)
    val transactionHistory: StateFlow<NetworkResult<List<TransactionHistory>>> = _transactionHistory

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing

    private val _cards = MutableStateFlow<NetworkResult<List<CardByCurrency>>>(NetworkResult.Loading)
    val cards: StateFlow<NetworkResult<List<CardByCurrency>>> = _cards

    init {
        getAllBankingServices()
        getAllUseful()
        getAllTransactionHistory()
        getAllCards()
    }

    fun onRefresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            _bankingServices.value = getBankingServicesUseCase()
            _useful.value = getUsefulUseCase()
            _transactionHistory.value = getTransactionHistoryUseCase()
            _isRefreshing.value = false
        }
    }


    private fun getAllBankingServices() {
        viewModelScope.launch {
            _bankingServices.value = NetworkResult.Loading
            _bankingServices.value = getBankingServicesUseCase()
        }
    }

    private fun getAllUseful() {
        viewModelScope.launch {
            _useful.value = NetworkResult.Loading
            _useful.value = getUsefulUseCase()
        }
    }

    private fun getAllTransactionHistory() {
        viewModelScope.launch {
            _transactionHistory.value = NetworkResult.Loading
            _transactionHistory.value = getTransactionHistoryUseCase()
        }
    }

    private fun getAllCards() {
        viewModelScope.launch {
            _cards.value = NetworkResult.Loading
            _cards.value = getCardsUseCase()
        }
    }

}
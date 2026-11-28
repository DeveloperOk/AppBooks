package com.enterprise.appbooks.presentation.viewmodel.bookdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enterprise.appbooks.domain.model.FavoriteBookLabel
import com.enterprise.appbooks.data.repository.AppRepository
import com.enterprise.appbooks.domain.model.AppBook
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class BookDetailScreenViewModel @Inject constructor(private val appRepository: AppRepository)
    : ViewModel(){

    val appBook = MutableStateFlow<AppBook?>(null)

    init {
        println("BookDetailScreenViewModel initialized")
    }

    override fun onCleared() {
        super.onCleared()
        println("BookDetailScreenViewModel cleared")
    }

    fun getFavoriteBookLabel(primaryIsbn13: String): FavoriteBookLabel? {
        return appRepository.getFavoriteBookLabel(primaryIsbn13)
    }

    fun addFavoriteBookLabel(favoriteBookLabel: FavoriteBookLabel){

        appRepository.addFavoriteBookLabel(favoriteBookLabel)

    }

    fun deleteFavoriteBookLabel(favoriteBookLabel: FavoriteBookLabel) {

        appRepository.deleteFavoriteBookLabel(favoriteBookLabel)

    }

   fun getAppBook(primaryIsbn13: String){

       viewModelScope.launch(Dispatchers.IO){

           val tempAppBook = appRepository.getAppBook(primaryIsbn13)

           appBook.update { currentAppBook -> tempAppBook }

       }


   }


}
package com.magednan.developersshelf.comman.utils


sealed class DataState<T> {
    data class Loading<T>(val isLoading: Boolean): DataState<T>()
    data class Success<T>(val data:T): DataState<T>()
    data class Error<T>(val errorMsg:String): DataState<T>()
}

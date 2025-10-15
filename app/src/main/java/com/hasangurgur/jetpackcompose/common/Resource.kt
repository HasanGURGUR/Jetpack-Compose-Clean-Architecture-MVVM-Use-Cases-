package com.hasangurgur.jetpackcompose.common

sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    class Success<T>(data : T) : Resource<T>(data)
    class Error <T>(meesage: String,data : T? = null) : Resource<T>(data,meesage)
    class Loading<T>(data : T? = null) : Resource<T>(data)
    }
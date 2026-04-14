package com.example.mvvvm.presentation.activity.base

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

enum class ResourceType {
    NONE,
    SIGN_IN,
}

sealed class Resource<T>(
    val type: ResourceType,
    val data: T? = null,
    val message: String? = null,
    ) {
    class None<T>(type: ResourceType) : Resource<T>(type)
    class Success<T>(type: ResourceType, data: T?) : Resource<T>(type, data)
    class Loading<T>(type: ResourceType, data: T? = null) : Resource<T>(type, data)
    class Error<T>(type: ResourceType, data: T? = null, message: String?) : Resource<T>(type, data, message)
}

open class ViewModelBase: ViewModel() {
    var outputState = MutableLiveData<Resource<Any>>().apply {
        Resource.None<Any>(ResourceType.NONE)
    }
}
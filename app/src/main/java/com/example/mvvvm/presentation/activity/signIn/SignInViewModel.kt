package com.example.mvvvm.presentation.activity.signIn

import android.content.Intent
import android.view.View
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import com.example.mvvvm.R
import com.example.mvvvm.model.repository.UserRepository
import com.example.mvvvm.presentation.activity.base.Resource
import com.example.mvvvm.presentation.activity.base.ResourceType
import com.example.mvvvm.presentation.activity.base.ViewModelBase
import com.example.mvvvm.presentation.activity.home.MainActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.regex.Pattern
import javax.inject.Inject

class SignInViewModel @Inject constructor(private val userRepository: UserRepository): ViewModelBase(), SignInEvents {
    var email = MutableLiveData<String>()
    var password = MutableLiveData<String>()

    var invalidEmailMessage = MutableLiveData<String>()
    var invalidPwdMessage = MutableLiveData<String>()

    var isEnabledButton = MediatorLiveData<Boolean>().apply {
        fun update() {
            val username = email.value ?: return
            val password = password.value ?: return
            value = username.isNotEmpty() && password.isNotEmpty()
        }
        addSource(email) { update() }
        addSource(password) { update() }
    }


    private fun isValidEmail(errorMessage: String): Boolean {
        invalidEmailMessage.postValue("");
        invalidPwdMessage.postValue("");

        if (!checkValidEmail(email.value)) {
            invalidEmailMessage.postValue(errorMessage)
            return false
        }

        return true
    }

    fun registerInputChanges(lifecycleOwner: LifecycleOwner) {
        email.observe(lifecycleOwner, Observer {
            email.value?.isNotEmpty()?.let {
                invalidEmailMessage.postValue("")
            }
        })

        password.observe(lifecycleOwner, Observer {
            password.value?.isNotEmpty()?.let {
                invalidPwdMessage.postValue("")
            }
        })
    }

    override fun clickSignIn(view: View) {
        outputState.postValue(Resource.Loading(ResourceType.SIGN_IN))
        //delay for demo purpose
        CoroutineScope(Dispatchers.Main).launch {
            delay(1000)
            if (isValidEmail(view.resources.getString(R.string.invalid_email))) {
                val email = email.value ?: return@launch
                val password = password.value ?: return@launch

                val context = view.context;
                val savedCredentials = userRepository.getUserCredentials(context)
                if (email == savedCredentials.email && password == savedCredentials.password) {
                    view.context.startActivity(Intent(view.context, MainActivity::class.java))
                } else {
                    outputState.postValue(Resource.Error(ResourceType.SIGN_IN, message = "Invalid email or password")   )
                }
            }
        }
    }

    override fun clickSignUp(view: View) {
        view.context.startActivity(Intent(view.context, SignInActivity::class.java))
    }


   private fun checkValidEmail(email: String?): Boolean {
        return email?.let {
            return Pattern.compile(
                "[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}" +
                        "\\@" +
                        "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
                        "(" +
                        "\\." +
                        "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
                        ")+"
            ).matcher(it).matches()
        } ?: false
    }

   private fun checkValidPassword(password: String?): Boolean {
        return password?.let {
            return it.length > 7
        } ?: false
    }


}
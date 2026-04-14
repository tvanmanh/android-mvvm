package com.example.mvvvm.presentation.activity.signIn

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mvvvm.R
import com.example.mvvvm.app.MyApplication
import javax.inject.Inject

class SignInActivity : AppCompatActivity() {

    @Inject
    lateinit var viewModel: SignInViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        (application as MyApplication).appComponent.inject(this)
    }
}
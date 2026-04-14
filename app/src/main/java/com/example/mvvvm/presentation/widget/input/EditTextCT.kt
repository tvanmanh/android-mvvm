package com.example.mvvvm.presentation.widget.input

import android.content.Context
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.RelativeLayout
import com.example.mvvvm.R
import com.example.mvvvm.databinding.CustomEditTextBinding
import com.example.mvvvm.presentation.widget.formatter.PhoneTextFormatter

class EditTextCT(context: Context, attrs: AttributeSet?) :
    RelativeLayout(
        context,
        attrs
    ) {
    interface OnForgotListener {
        fun clickForgot(view: View)
    }

    enum class INPUT_VIEW_TYPE(value: Int) {
        NORMAL(0),
        EMAIL_ACTION(1),
        EMAIL_INPUT(2),
        PASSWORD_ACTION(3),
        PASSWORD_INPUT(4),
        PHONE(5)
    }

    private var isShowPass = false
    private var binding: CustomEditTextBinding = CustomEditTextBinding.inflate(LayoutInflater.from(context), this, true)


    init {
        context.theme.obtainStyledAttributes(attrs, R.styleable.EditTextCT, 0, 0).apply {
            try {
                initType(INPUT_VIEW_TYPE.entries[getInt(R.styleable.EditTextCT_type, 0)])
                setTitle(getString(R.styleable.EditTextCT_title))
                setHint(getString(R.styleable.EditTextCT_hint))
                setErrorMessage(getString(R.styleable.EditTextCT_error_message))
            } finally {
                recycle()
            }
        }
    }

    /**
     * Initialize the input view type based on the provided INPUT_VIEW_TYPE enum.
     * This method sets the visibility of action buttons and configures the input field accordingly.
     */
    private fun initType(type: INPUT_VIEW_TYPE) {
        when (type) {
            INPUT_VIEW_TYPE.NORMAL -> {
                binding.btnAction.visibility = View.GONE
                binding.tvAction.visibility = View.GONE
            }

            INPUT_VIEW_TYPE.PASSWORD_ACTION -> {
                binding.edtInput.transformationMethod = PasswordTransformationMethod.getInstance();
                binding.tvAction.visibility = View.VISIBLE
                binding.btnAction.visibility = View.VISIBLE
                handleShowHidePass()
            }

            INPUT_VIEW_TYPE.PASSWORD_INPUT -> {
                binding.edtInput.transformationMethod = PasswordTransformationMethod.getInstance();
                binding.tvAction.visibility = View.GONE
                binding.btnAction.visibility = View.VISIBLE
                handleShowHidePass()
            }

            INPUT_VIEW_TYPE.EMAIL_ACTION -> {
                binding.btnAction.visibility = View.GONE
            }

            INPUT_VIEW_TYPE.EMAIL_INPUT -> {
                binding.tvAction.visibility = View.GONE
                binding.btnAction.visibility = View.GONE
            }

            INPUT_VIEW_TYPE.PHONE -> {
                handlePhoneNumberFormatter()
                binding.edtInput.inputType = InputType.TYPE_CLASS_NUMBER
                binding.btnAction.visibility = View.GONE
                binding.tvAction.visibility = View.GONE
            }
        }
    }

    /**
     * Handles the show/hide password functionality.
     * Toggles the visibility of the password input field and updates the action button icon accordingly.
     */
    private fun handleShowHidePass() {
//        btnAction.isEnabled = false
//        btnAction.visibility = View.GONE
        binding.btnAction.setOnClickListener {
            isShowPass = !isShowPass
            if (isShowPass) {
                binding.edtInput.transformationMethod =
                    HideReturnsTransformationMethod.getInstance()
                binding.btnAction.setImageResource(R.drawable.ic_eye_vi)
            } else {
                binding.edtInput.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.btnAction.setImageResource(R.drawable.ic_eye_cross)
            }
            binding.edtInput.setSelection(binding.edtInput.text.length)
        }

        binding.edtInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun afterTextChanged(editable: Editable) {
                if (binding.edtInput.getText().toString().isEmpty()) {
//                    btnAction.isEnabled = false
//                    btnAction.visibility = View.GONE
                } else {
                    binding.btnAction.isEnabled = true
                    binding.btnAction.visibility = View.VISIBLE
                }
            }
        })
    }

    /**
     * Applies a phone number formatter to the input field.
     * This method adds a text watcher that formats the input as a phone number.
     */
    private fun handlePhoneNumberFormatter() {
        binding.edtInput.addTextChangedListener(
            PhoneTextFormatter(
                binding.edtInput,
                "+1 (###) ###-####"
            )
        )
    }

    /**
     * Sets a listener for the "Forgot" action.
     * This method assigns a click listener to the action text view that triggers the provided listener's method.
     */
    fun setOnForgotListener(listener: OnForgotListener) {
        binding.tvAction.setOnClickListener {
            listener.clickForgot(it)
        }
    }

    /**
     * Sets the error message for the input field.
     * This method updates the visibility and text of the error message view and changes the background of the input field based on the presence of an error.
     *
     * @param msg The error message to display. If null or empty, no error is shown.
     */
    fun setErrorMessage(msg: String?) {
        binding.tvError.visibility = View.INVISIBLE
        binding.edtInput.setBackgroundResource(R.drawable.shape_edit_text)
        msg?.let {
            binding.tvError.visibility = View.VISIBLE
            binding.tvError.text = it
        }
        if (msg?.isNotEmpty() == true) {
            binding.edtInput.setBackgroundResource(R.drawable.shape_edit_text_error)
        }
    }

    /**
     * Sets the background of the input field based on the error state.
     *
     * @param isError A boolean indicating whether to set the error background (true) or the normal background (false).
     */
    fun setErrorBackground(isError: Boolean) {
        if (isError) {
            binding.edtInput.setBackgroundResource(R.drawable.shape_edit_text_error)
        } else {
            binding.edtInput.setBackgroundResource(R.drawable.shape_edit_text)
        }
    }

    /**
     * Sets the hint text for the input field.
     *
     * @param hint The hint text to display in the input field.
     */
    fun setHint(hint: String?) {
        hint?.let {
            binding.edtInput.hint = it
        }
    }

    /**
     * Sets the title text for the input field.
     *
     * @param title The title text to display above the input field.
     */
    fun setTitle(title: String?) {
        title?.let {
            binding.tvTitle.text = it
        }
    }

    /**
     * Sets the action text for the input field.
     *
     * @param txt The action text to display next to the input field.
     */
    fun setActionText(txt: String?) {
        txt?.let {
            binding.tvAction.text = it
        }
    }

    /**
     * Sets the text of the input field.
     *
     * @param text The text to set in the input field.
     */
    fun setText(text: String?) {
        text?.let {
            binding.edtInput.setText(it)
        }
    }

    /**
     * Retrieves the current text from the input field.
     *
     * @return The text currently entered in the input field as a String.
     */
    fun getInputText(): String {
        return binding.edtInput.text.toString()
    }

}
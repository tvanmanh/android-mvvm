package com.example.mvvvm.presentation.widget.formatter

import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.util.Log
import android.widget.EditText

class PhoneTextFormatter(editText: EditText, pattern: String) : TextWatcher {
    private val TAG = this.javaClass.simpleName
    private val mEditText: EditText = editText
    private val mPattern: String = pattern
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val phone = StringBuilder(s!!)
        if (count > 0 && !isValid(phone.toString())) {
            for (i in phone.indices) {
                Log.d(TAG, String.format("%s", phone))
                val c = mPattern[i]
                if (c != '#' && c != phone[i]) {
                    phone.insert(i, c)
                }
            }
            mEditText.setText(phone)
            mEditText.setSelection(mEditText.text.length)
        }
    }

    override fun afterTextChanged(s: Editable?) {}
    private fun isValid(phone: String): Boolean {
        for (i in phone.indices) {
            val c = mPattern[i]
            if (c == '#') continue
            if (c != phone[i]) {
                return false
            }
        }
        return true
    }

    init {
        //set max length of string
        val maxLength = pattern.length
        mEditText.filters = arrayOf<InputFilter>(InputFilter.LengthFilter(maxLength))
    }
}

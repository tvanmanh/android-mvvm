package com.example.mvvvm.presentation.widget.button

import android.content.Context
import android.os.Build
import android.util.AttributeSet
import android.util.TypedValue
import androidx.annotation.RequiresApi
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import com.example.mvvvm.R

@RequiresApi(Build.VERSION_CODES.O)
class ButtonCT(context: Context, attrs: AttributeSet?) : AppCompatButton(context, attrs) {
    init {
        // set background drawable
        background = ContextCompat.getDrawable(context, R.drawable.shape_button)

        //Set Text size
        this.setTextSize(TypedValue.COMPLEX_UNIT_PX, resources.getDimension(R.dimen.d16_sp))

        // set text color
        this.setTextColor(context.getColor(R.color.blue_main))

        // set font typeface
        this.typeface = resources.getFont(R.font.lato_bold)
    }
}
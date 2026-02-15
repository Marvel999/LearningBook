package com.Marvel999.letsstartlearning.instagramdemo.utils

import android.view.View
import android.widget.ImageView

fun View.show(){
    this.visibility = View.VISIBLE
}

fun View.hide(){
    this.visibility = View.VISIBLE
}

fun View.showHide(isShow: Boolean){
    if (isShow)
        this.show()
    else
        this.hide()
}
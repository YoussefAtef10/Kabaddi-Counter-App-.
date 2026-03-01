package com.example.kabaddikounter

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {

    val scoreA = MutableLiveData(0)
    val scoreB = MutableLiveData(0)

    fun add1A() {
        scoreA.value = (scoreA.value ?: 0) + 1
    }

    fun add2A() {
        scoreA.value = (scoreA.value ?: 0) + 2
    }

    fun add1B() {
        scoreB.value = (scoreB.value ?: 0) + 1
    }

    fun add2B() {
        scoreB.value = (scoreB.value ?: 0) + 2
    }

    fun reset() {
        scoreA.value = 0
        scoreB.value = 0
    }
}

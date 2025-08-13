package com.example.treasurehunt.ui.theme

import androidx.lifecycle.ViewModel
import com.example.treasurehunt.data.locations
import com.example.treasurehunt.model.HuntUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/*
Name: Kevin Ng
OSU
CS 492
 */

public class HuntViewModel : ViewModel() {
    //State
    private val _uiState = MutableStateFlow(HuntUiState())
    val uiState: StateFlow<HuntUiState> = _uiState.asStateFlow()

    //Set the current time (Reset function)
    fun setTime(time: Int){
        _uiState.update { currentState ->
            currentState.copy(
                time = time
            )
        }
    }

    //Set the current clue number
    fun setClue(clueNumber: Int){
        _uiState.update { currentState ->
            currentState.copy(
                clueNumber = clueNumber
            )
        }
    }

    //Set new location
    fun setLocation(clueNumber: Int){
        _uiState.update { currentState ->
            currentState.copy(
                location = locations[clueNumber]
            )
        }
    }

    //Start timer
    fun startTimer(){
        _uiState.update { currentState ->
            currentState.copy(
                toggle = true
            )
        }
    }

    //Pause timer
    fun stopTimer(){
        _uiState.update { currentState ->
            currentState.copy(
                toggle = false
            )
        }
    }

    //Check Right Location
    fun checkLocation(latitude: Double, longitude: Double): Boolean{
        val EARTH_RADIUS_KM = 6371.0

        val dLat = Math.toRadians(latitude - _uiState.value.location.latitude)
        val dLon = Math.toRadians(longitude - uiState.value.location.longitude)

        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(latitude)) * cos(Math.toRadians(_uiState.value.location.latitude))*
                sin(dLon / 2).pow(2)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))

        val distance = EARTH_RADIUS_KM * c

        //allow an allowance of about 5km
        _uiState.update { currentState ->
            if (distance < 5) {
                currentState.copy(
                    correctLocation = true
                )
            } else {
                currentState.copy(
                    correctLocation = false
                )
            }
        }
        return (distance < 5)
    }

    //helper function for correctLocation
    fun setCorrectLocTrue(){
        _uiState.update { currentState ->
            currentState.copy(
                correctLocation = true
            )
        }
    }

    //asynchronous code for counting
    suspend fun timer() {
        //while toggled, will increment time by 1
        while(_uiState.value.toggle){
            delay(1000)
            _uiState.update { currentState ->
                currentState.copy(
                    time = currentState.time + 1
                )
            }
        }
    }
}


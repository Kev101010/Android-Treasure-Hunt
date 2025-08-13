package com.example.treasurehunt.model

import androidx.annotation.StringRes
import com.example.treasurehunt.data.locations

/*
Name: Kevin Ng
OSU
CS 492
 */
data class HuntUiState(
    //Want to hold time
    val time: Int = 0,
    //Want to hold clue number
    val clueNumber: Int = 0,
    //Count toggle
    val toggle: Boolean = false,
    //Current Location
    val location: Location = locations[0],
    //Number of Locations
    val totalLocations: Int = locations.size,
    //Correct Location
    val correctLocation: Boolean = true
)
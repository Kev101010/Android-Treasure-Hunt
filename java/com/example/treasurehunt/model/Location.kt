package com.example.treasurehunt.model

import androidx.annotation.StringRes

/*
Name: Kevin Ng
OSU
CS 492
 */

//Will check location against this

data class Location(
    @StringRes val name: Int,
    @StringRes val clue: Int,
    @StringRes val hint: Int,
    @StringRes val info: Int,
    val latitude: Double,
    val longitude: Double,
)



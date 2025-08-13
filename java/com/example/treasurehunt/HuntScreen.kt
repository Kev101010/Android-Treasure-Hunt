package com.example.treasurehunt

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import androidx.annotation.StringRes
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import android.location.Location
import android.util.Log
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.treasurehunt.ui.theme.HuntViewModel
import com.google.android.gms.location.Priority
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.treasurehunt.data.rules
import com.example.treasurehunt.ui.theme.CluePage
import com.example.treasurehunt.ui.theme.ClueSolvePage
import com.example.treasurehunt.ui.theme.HuntCompletePage
import com.example.treasurehunt.ui.theme.StartScreen
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily

/*
Name: Kevin Ng
OSU
CS 492
 */

enum class HuntScreen(@StringRes val title:Int) {
    Start(title = R.string.start),
    Clue(title = R.string.clue),
    ClueSolved(title = R.string.clueSolved),
    Completed(title = R.string.completed)
}

//Use same top bar similar to Assignment 5
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HuntAppBar(
    currentScreen: HuntScreen,
    clueNumb: Int,
    modifier: Modifier = Modifier
) {
    var tempString = ""

    if (currentScreen.title == R.string.clue || currentScreen.title == R.string.clueSolved){
        tempString = String.format(stringResource(currentScreen.title), (clueNumb + 1))
    }else{
        tempString = stringResource(currentScreen.title)
    }
    Surface(
        border = BorderStroke(1.dp, Color(0xff636363)),
        tonalElevation = 4.dp
    ) {
        TopAppBar(
            title = { Text(text = tempString, fontSize = 40.sp) },
            modifier = modifier,
        )
    }
}

@Composable
fun HuntApp(
    viewModel: HuntViewModel = viewModel(),
    navController: NavHostController = rememberNavController(),
    permissionGranted: Boolean,
    fusedLocationClient: FusedLocationProviderClient
) {
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentScreen = HuntScreen.valueOf(
        backStackEntry?.destination?.route ?: HuntScreen.Start.name
    )

    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        //define a top bar using scaffold
        topBar = {
            HuntAppBar(
                currentScreen = currentScreen,
                clueNumb = uiState.clueNumber
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HuntScreen.Start.name,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {
            composable(route = HuntScreen.Start.name) {
                StartScreen(
                    rules = rules,
                    onButtonClicked = {
                        viewModel.startTimer()
                        viewModel.setLocation(uiState.clueNumber)
                        navController.navigate(HuntScreen.Clue.name)
                    },
                    modifier = Modifier
                        .fillMaxSize()
                )
            }
            composable(route = HuntScreen.Clue.name) {
                //Start count
                LaunchedEffect(viewModel) {
                    //Asynchronous code
                    viewModel.timer()
                }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    //Display timer
                    DisplayTimer(uiState.time)
                    Spacer(modifier = Modifier.height(40.dp))
                    CluePage(
                        clue = uiState.location.clue,
                        hint = uiState.location.hint,
                        onFoundButton = {
                            //Get location using fusedLocationClient
                            if (permissionGranted) {
                                try {
                                    fusedLocationClient.getCurrentLocation(
                                        Priority.PRIORITY_HIGH_ACCURACY,
                                        null
                                    ).addOnSuccessListener { loc: Location? ->
                                        loc?.let{
                                            //CHECK IF LOCATION IS CORRECT
                                            if (viewModel.checkLocation(loc.latitude,
                                                    loc.longitude)) {
                                                if (uiState.clueNumber < (uiState.totalLocations - 1)) {
                                                    viewModel.stopTimer()
                                                    navController.navigate(HuntScreen.ClueSolved.name)
                                                } else {
                                                    viewModel.stopTimer()
                                                    navController.navigate(HuntScreen.Completed.name)
                                                }
                                            }
                                        } ?: throw IllegalArgumentException()
                                    }
                                } catch (e: SecurityException) {
                                    error(e)
                                } catch( e: Error) {
                                    error(e)
                                }
                            }
                        },
                        onExitButton = {
                            //Reset Game
                            viewModel.stopTimer()
                            viewModel.setTime(0)
                            viewModel.setClue(0)
                            viewModel.setLocation(0)
                            navController.navigate(HuntScreen.Start.name)
                        },
                        modifier = Modifier
                            .fillMaxSize()
                    )
                    //Displays incorrect location popup if location is incorrect
                    if(!uiState.correctLocation){
                        IncorrectLocation(
                            onConfirm = {
                                //makes sure this pop up only shows up once when correctLocation
                                //is false
                                viewModel.setCorrectLocTrue()
                            }
                        )
                    }
                }

            }
            composable(route = HuntScreen.ClueSolved.name) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    DisplayTimer(uiState.time)
                    Spacer(modifier = Modifier.height(40.dp))
                    ClueSolvePage(
                        info = uiState.location.info,
                        name = uiState.location.name,
                        onContinue = {
                            //Go to next location
                            viewModel.setClue(uiState.clueNumber + 1)
                            viewModel.setLocation(uiState.clueNumber + 1)
                            viewModel.startTimer()
                            navController.navigate(HuntScreen.Clue.name)
                        }
                    )
                }
            }
            composable(route = HuntScreen.Completed.name) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    DisplayTimer(uiState.time)
                    Spacer(modifier = Modifier.height(40.dp))
                    HuntCompletePage(
                        info = uiState.location.info,
                        name = uiState.location.name,
                        onHome = {
                            //Reset Game
                            viewModel.stopTimer()
                            viewModel.setTime(0)
                            viewModel.setClue(0)
                            viewModel.setLocation(0)
                            navController.navigate(HuntScreen.Start.name)
                        }
                    )
                }
            }
        }
    }
}

//Formats and displays time

@Composable
fun DisplayTimer(count: Int) {
    val minutes = count / 60
    val seconds = count % 60

    val minuteString = if (minutes < 10) {
        "0$minutes"
    } else {
        minutes.toString()
    }

    val secondString = if (seconds < 10) {
        "0$seconds"
    } else{
        seconds.toString()
    }

    Surface(){
        Text(
            text = String.format(stringResource(R.string.timer), minuteString, secondString),
            fontSize = 40.sp,
            fontFamily = FontFamily.Serif
        )
    }
}

@Preview
@Composable
fun PreviewTimer(){
    DisplayTimer(100)
}

//Displays incorrect location popup
@SuppressLint("ContextCastToActivity")
@Composable
private fun IncorrectLocation(
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier
) {

    AlertDialog(
        onDismissRequest = {
            // Dismiss the dialog when the user clicks outside the dialog or on the back
            // button. If you want to disable that functionality, simply use an empty
            // onDismissRequest.
        },
        title = { Text(text = stringResource(R.string.incorrect_location)) },
        text = { Text(text = stringResource(R.string.try_again)) },
        modifier = modifier,

        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm()
                }
            ) {
                Text(text = stringResource(R.string.try_again))
            }
        }
    )
}
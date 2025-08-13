package com.example.treasurehunt.ui.theme

//only page that needs access to location
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import android.location.Location
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.treasurehunt.R
import com.example.treasurehunt.data.locations
import com.google.android.gms.location.Priority

/*
Name: Kevin Ng
OSU
CS 492
 */

//Display CLue Page
@Composable
fun CluePage(
    @StringRes clue: Int,
    @StringRes hint: Int,
    onFoundButton: () -> Unit,
    onExitButton: () -> Unit,
    modifier: Modifier = Modifier
) {
    val showHint = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = (stringResource(R.string.clue_text) + stringResource(clue)),
            fontSize = 30.sp,
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {showHint.value = !(showHint.value)},
            contentPadding = PaddingValues(16.dp),
            shape = RectangleShape,
            border = BorderStroke(1.dp, Color(0xff636363)),
            colors = ButtonColors(
                Color(0xffd4f0c2), Color.Black, Color.Transparent,
                Color.Transparent),
            modifier = modifier.padding(8.dp)
        ) {
            Column() {
                Text(
                    text = stringResource(R.string.show_hint),
                    fontSize = 20.sp
                )
                if (showHint.value) {
                    Text(
                        text = (stringResource(R.string.hint_text) + stringResource(hint)),
                        fontSize = 16.sp
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(44.dp))
        Button(
            onClick = onFoundButton,
            colors = ButtonColors(
                Color(0xff88d1c7), Color.Black, Color.Transparent,
                Color.Transparent),
            border = BorderStroke(1.dp, Color(0xff636363)),
            modifier = Modifier.padding(8.dp)
        ) {
            Text(
                text = stringResource(R.string.found_it),
                fontSize = 24.sp
            )
        }
        Spacer(modifier.height(400.dp))
        Button(
            onClick = onExitButton,
            colors = ButtonColors(
                Color(0xffed9d91), Color.Black, Color.Transparent,
                Color.Transparent),
            border = BorderStroke(1.dp, Color(0xff636363)),
            modifier = Modifier
                .align(Alignment.End)
        ) {
            Text(
                text = stringResource(R.string.exit_game),
                fontSize = 16.sp
            )
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PreviewClubPage() {
    CluePage(clue = locations[0].clue, hint = locations[0].hint, {}, {})
}


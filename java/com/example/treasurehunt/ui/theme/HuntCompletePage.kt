package com.example.treasurehunt.ui.theme

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.treasurehunt.R
import com.example.treasurehunt.data.locations

/*
Name: Kevin Ng
OSU
CS 492
 */

@Composable
fun HuntCompletePage(
    @StringRes info: Int,
    @StringRes name: Int,
    onHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.congrats),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Monospace
        )
        Spacer(
            Modifier.height(20.dp)
        )
        Text(
            text = stringResource(name),
            fontSize = 40.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(
            Modifier.height(20.dp)
        )
        Surface(
            color = Color(0xffbeedd1)
        ) {
            Text(text = (stringResource(R.string.location_info) + stringResource(info)))
        }
        Spacer(
            Modifier.height(20.dp)
        )
        Button(
            onClick = onHome,
            colors = ButtonColors(
                Color(0xff88d1c7), Color.Black, Color.Transparent,
                Color.Transparent),
            border = BorderStroke(1.dp, Color(0xff636363)),
        ) {
            Text(text = (stringResource(R.string.home)))
        }
    }
}

@Preview
@Composable
fun PreviewHuntComplete() {
    HuntCompletePage(locations[0].info, locations[0].name, {})
}
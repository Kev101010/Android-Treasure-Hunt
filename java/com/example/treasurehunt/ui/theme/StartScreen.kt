package com.example.treasurehunt.ui.theme

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.treasurehunt.R
import com.example.treasurehunt.data.rules

/*
Name: Kevin Ng
OSU
CS 492
 */

@Composable
fun StartScreen(
    rules: List<Int>,
    onButtonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        StartButton(onButtonClicked)
        RuleList(rules)
    }
}

@Composable
fun StartButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        contentPadding = PaddingValues(16.dp),
        shape = RectangleShape,
        border = BorderStroke(1.dp, Color(0xff636363)),
        colors = ButtonColors(Color(0xffd4f0c2), Color.Black, Color.Transparent,
            Color.Transparent),
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.start_button),
            fontSize = 40.sp,
            fontFamily = FontFamily.Cursive,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .fillMaxWidth()
        )
    }
}

//Create list of rules
@Composable
fun RuleList(rules: List<Int>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier.height(600.dp)) {
        items(rules) { rule ->
            RuleBox(rule = rule)
        }
    }
}

@Composable
fun RuleBox(
    @StringRes rule: Int,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.padding(8.dp)) {
        Text(
            text = stringResource(rule),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.headlineMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StartPreview(){
    StartScreen(rules, {nothing()})
}

fun nothing(): Unit {

}
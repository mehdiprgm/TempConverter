package org.zen.tcapp.activity

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.zen.tcapp.R
import org.zen.tcapp.WidgetDropDown
import org.zen.tcapp.WidgetText
import org.zen.tcapp.ui.theme.TempConverterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TempConverterTheme {
                Scaffold(modifier = Modifier.Companion.fillMaxSize()) { _ ->
                    Column {
                        TopSection(padding = PaddingValues(top = 30.dp, start = 20.dp, end = 20.dp))
                        MiddleSection()
                    }
                }
            }
        }
    }
}

@Composable
fun TopSection(padding: PaddingValues = PaddingValues(all = 20.dp)) {
    Column(modifier = Modifier.Companion.padding(padding)) {
        Row(
            verticalAlignment = Alignment.Companion.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.thermometer),
                contentDescription = "Thermometer",
                modifier = Modifier.Companion.height(100.dp),
                colorFilter = ColorFilter.Companion.tint(
                    color = MaterialTheme.colorScheme.onSurface, // <-- Theme-aware color
                    blendMode = BlendMode.Companion.SrcIn // <-- Common blend mode for recoloring
                )
            )

            Column(
                modifier = Modifier.Companion.padding(start = 20.dp)
            ) {
                WidgetText(
                    text = stringResource(id = R.string.app_name),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                WidgetText(
                    text = "Created by zenDEv - 2025",
                    modifier = Modifier.Companion.padding(top = 5.dp)
                )
            }
        }


    }
}

@Composable
fun MiddleSection(padding: PaddingValues = PaddingValues(all = 20.dp)) {
    val context = LocalContext.current

    Card(
        // 1. Define the corner shape
        shape = RoundedCornerShape(5.dp),

        // 2. Define the shadow (elevation)
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp // A typical, visible but subtle shadow
        ),

        modifier = Modifier.Companion
            .padding(top = 40.dp)
            .padding(paddingValues = padding)
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.Companion
                .fillMaxWidth()
                .padding(all = 10.dp),
            horizontalAlignment = Alignment.Companion.CenterHorizontally
        ) {
            var degree by remember { mutableStateOf("") }

            val unitsList = listOf("Celsius", "Fahrenheit", "Kelvin")

            val fromExpanded = remember { mutableStateOf(false) }
            val toExpanded = remember { mutableStateOf(false) }

            val toValue = remember { mutableStateOf(unitsList[0]) }
            val fromValue = remember { mutableStateOf(unitsList[0]) }


            Row {
                WidgetText(
                    text = "From", modifier = Modifier
                        .weight(0.5F)
                        .padding(end = 10.dp)
                )

                WidgetText(
                    text = "To",
                    modifier = Modifier.Companion
                        .weight(0.5F)
                        .padding(start = 10.dp)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
            ) {
                WidgetDropDown(
                    textWidget = {
                        WidgetText(
                            text = fromValue.value,
                            modifier = Modifier
                                .weight(1F)
                                .padding(top = 10.dp, bottom = 10.dp, start = 5.dp)
                        )
                    },

                    imageVector = Icons.Filled.ArrowDropDown,
                    iconModifier = Modifier.size(25.dp),
                    modifier = Modifier
                        .weight(0.5F)
                        .padding(end = 10.dp)
                        .clickable {
                            fromExpanded.value = true
                        }
                )

                DropdownMenu(expanded = fromExpanded.value, onDismissRequest = {
                    fromExpanded.value = false
                }) {
                    unitsList.forEach { item ->
                        DropdownMenuItem(onClick = {
                            fromValue.value = item
                        }, text = {
                            WidgetText(text = item)
                        })
                    }
                }

                WidgetDropDown(
                    textWidget = {
                        WidgetText(
                            text = toValue.value,
                            modifier = Modifier
                                .weight(1F)
                                .padding(top = 10.dp, bottom = 10.dp, start = 5.dp)
                        )
                    },

                    imageVector = Icons.Filled.ArrowDropDown,
                    iconModifier = Modifier.size(25.dp),
                    modifier = Modifier
                        .weight(0.5F)
                        .padding(start = 10.dp)
                        .clickable {
                            toExpanded.value = true
                        }
                )

                DropdownMenu(expanded = toExpanded.value, onDismissRequest = {
                    toExpanded.value = false
                }) {
                    unitsList.forEach { item ->
                        DropdownMenuItem(onClick = {
                            toValue.value = item
                        }, text = {
                            WidgetText(text = item)
                        })
                    }
                }
            }

            Row(modifier = Modifier.padding(top = 10.dp)) {
                OutlinedTextField(
                    value = degree,
                    onValueChange = { newText ->
                        degree = newText
                    },

                    label = { WidgetText("Degree", fontSize = 14.sp) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )
            }

            Row(modifier = Modifier.padding(top = 10.dp)) {
                Button(modifier = Modifier.fillMaxWidth(), onClick = {
                    if (degree.isNotEmpty()) {
                        var newResult = 0F

                        /* I didn't use when statement for the from value
                                just to make code cleaner
                        */

                        if (fromValue.value == "Celsius") {
                            when (toValue.value) {
                                "Celsius" -> newResult = degree.toFloat()
                                "Fahrenheit" -> newResult = degree.toFloat() * 33.8F
                                "Kelvin" -> newResult = degree.toFloat() * 274.15F
                            }
                        }

                        if (fromValue.value == "Fahrenheit") {
                            when (toValue.value) {
                                "Celsius" -> newResult = (degree.toFloat() - 32) / 1.8F
                                "Fahrenheit" -> newResult = degree.toFloat()
                                "Kelvin" -> newResult = (degree.toFloat() + 459.67F) / 1.8F
                            }
                        }

                        if (fromValue.value == "Kelvin") {
                            when (toValue.value) {
                                "Celsius" -> newResult = degree.toFloat() - 273.15F
                                "Fahrenheit" -> newResult = (degree.toFloat() * 1.8F) - 459.67F
                                "Kelvin" -> newResult = degree.toFloat()
                            }
                        }

                        showResult(context, newResult.toString())
                    }
                }) {
                    WidgetText(text = "Convert", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreView() {
    TempConverterTheme {
        Column {
            TopSection()
            MiddleSection()
        }
    }
}

fun showResult(context: Context, result: String) {
    Toast.makeText(
        context,
        result,
        Toast.LENGTH_LONG
    ).show()
}
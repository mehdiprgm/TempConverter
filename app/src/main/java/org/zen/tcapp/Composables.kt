package org.zen.tcapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.zen.tcapp.ui.theme.bodyFontFamily

@Composable
fun WidgetText(
    text: String,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 16.sp,
    fontStyle: FontStyle = FontStyle.Normal,
    fontWeight: FontWeight = FontWeight.Normal,
    lineHeight: TextUnit = 30.sp
) {
    Text(
        text = text,
        fontFamily = bodyFontFamily,
        modifier = modifier,
        fontSize = fontSize,
        fontStyle = fontStyle,
        fontWeight = fontWeight,
        lineHeight = lineHeight
    )
}

@Composable
fun WidgetDropDown(
    textWidget: @Composable () -> Unit,
    imageVector: ImageVector,
    modifier: Modifier = Modifier,
    iconModifier: Modifier = Modifier.size(16.dp)
) {
    Row(
        modifier = modifier, verticalAlignment = Alignment.CenterVertically
    ) {
        textWidget()

        Icon(
            imageVector = imageVector,
            contentDescription = null,
            modifier = iconModifier.padding(start = 5.dp)
        )
    }
}
package com.antonioselvas.examen_practico.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun DownStrokeTextField(
    modifier: Modifier,
    modifierField: Modifier,
    label: String,
    imageVector: ImageVector,
    verticalAl: Alignment.Vertical,
    value: String,
    onValue: (String) -> Unit
){
    val uiColor = if(isSystemInDarkTheme()) White else Black
    Row(
        modifier = modifier,
        verticalAlignment = verticalAl
    ) {
        Icon(
            modifier = Modifier
                .padding(8.dp)
                .size(34.dp)
                ,
            imageVector = imageVector,
            contentDescription = ""
        )
        TextField(
            modifier = modifierField,
            value = value,
            onValueChange = onValue,
            label = {
                Text(text = label, style = MaterialTheme.typography.labelMedium)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.onSurface
            )
        )
    }


}

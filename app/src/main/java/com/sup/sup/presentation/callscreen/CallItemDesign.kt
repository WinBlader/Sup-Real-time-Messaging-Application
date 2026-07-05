package com.sup.sup.presentation.callscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sup.sup.R

@Composable
fun CallItemDesign(call: Call) {
    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(id = call.image),
            contentDescription = "Salman Khan",
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column() {
            Text(text = call.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Row() {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_call_missed_24),
                    contentDescription = null,
                    modifier = Modifier.size(15.dp),
                    tint = if (call.isMissed) {
                        Color.Red
                    } else {
                        Color.Green
                    }
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = call.time, fontSize = 16.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        IconButton(onClick = { }) {
            Icon(
                painter = painterResource(id = R.drawable.telephone),
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)
            )
        }
    }
}
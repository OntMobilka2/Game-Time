package com.example.gametime.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.gametime.R
import com.example.uikit.theme.PinkEnd
import java.nio.file.WatchEvent

@Composable
fun Onboarding(
    image: Int,
    title: String,
    description: String,
    button: @Composable () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 164.dp)
                .padding(horizontal = 75.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Image(
                painter = painterResource(image),
                contentDescription = null,
                modifier = Modifier.size(327.dp, 232.dp)
            )

            Spacer(modifier = Modifier.height(35.dp))

            Text(
                title,
                fontSize = 24.sp,
                fontWeight = FontWeight(700),
                color = PinkEnd,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(36.dp))

            Text(
                description,
                fontSize = 14.sp,
                fontWeight = FontWeight(400),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(63.dp))

            button()


        }
    }

}
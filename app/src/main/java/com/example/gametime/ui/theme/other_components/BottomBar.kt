package com.example.gametime.ui.theme.other_components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gametime.R
import com.example.uikit.theme.White

@Preview(showBackground = true)
@Composable
fun PRBottomBar(){
    BottomBar(
        navController = rememberNavController()
    )
}

@Composable
fun BottomBar(
    navController: NavController
){
    Box(
        modifier = Modifier.fillMaxWidth().height(100.dp),

    ){
        Image(
            painter = painterResource(R.drawable.task_bar),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth()
        )

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.base_ellipse),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.clickable(onClick = {})
            )

            Image(
                painter = painterResource(R.drawable.schedule),
                contentDescription = null,
                contentScale = ContentScale.FillWidth
            )
        }

//        Box(
//            modifier = Modifier.fillMaxWidth(),
//            contentAlignment = Alignment.Center
//        ){}


        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ){


            BottomBarElement(
                R.drawable.statistics_icon,
                "Statistics",
                onClick = {}
            )

            Spacer(modifier = Modifier.weight(1f))

            BottomBarElement(
                R.drawable.location_pin,
                "Discover",
                onClick = {}
            )


            Spacer(modifier = Modifier.weight(1f))

            BottomBarElement(
                R.drawable.chat,
                "Chat",
                onClick = {}
            )

            Spacer(modifier = Modifier.weight(1f))

            BottomBarElement(
                R.drawable.profile,
                "Profile",
                onClick = {}
            )
        }



    }

}

@Preview(showBackground = true)
@Composable
fun PRBottomBarElement(){
    BottomBarElement(
        R.drawable.statistics_icon,
        "Statistics",
        onClick = {}
    )
}

@Composable
fun BottomBarElement(
    icon: Int,
    title: String,
    onClick: () -> Unit
){
    Box(
        modifier = Modifier.clickable{onClick()}
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(icon),
                contentDescription = null,
                contentScale = ContentScale.FillWidth

            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                title,
                fontWeight = FontWeight(400),
                fontSize = 10.sp,
                color = Color.White
            )
        }
    }
}
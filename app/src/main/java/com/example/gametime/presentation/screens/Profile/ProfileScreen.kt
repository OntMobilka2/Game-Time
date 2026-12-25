package com.example.gametime.presentation.screens.Profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.presentation.navigation.Routes
import com.example.gametime.presentation.ui.theme.Gold
import com.example.gametime.presentation.ui.theme.Online
import com.example.gametime.presentation.ui.theme.Pink1
import com.example.uikit.theme.PinkEnd
import com.example.uikit.theme.PinkGradient

/**
 * экран PlayerInformation.
 *
 * Дата создания: 24-12-2026
 * Автор создания: Участник №1
 */
@Composable
fun ProfileScreen(
    navController: NavController
){

    Scaffold() {innerPadding->

        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 30.dp).padding(innerPadding).padding(top = 20.dp).verticalScroll(rememberScrollState())
        ) {

            Icon(
                painter = painterResource(R.drawable.back_icon),
                contentDescription = null,
                tint = PinkEnd,
                modifier = Modifier.clickable(onClick = {navController.navigate(Routes.LandingScreen.route)}).align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(35.dp))

            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp)
            ) {

                Text(
                    "Player Information",
                    fontWeight = FontWeight(700),
                    fontSize = 22.sp,
                    color = PinkEnd,
                    modifier = Modifier.padding(end = 186.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier.fillMaxWidth().height(276.dp).clip(RoundedCornerShape(10)).border(width = 1.dp,
                        brush = PinkGradient, RoundedCornerShape(10)
                    ),
                    contentAlignment = Alignment.Center
                ){

                    Spacer(modifier = Modifier.height(16.dp))

                    Column(
                        modifier = Modifier.fillMaxSize().padding(top = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Box(
                            modifier = Modifier.size(56.dp).clip(CircleShape).border(width = 2.dp, brush = PinkGradient, CircleShape)
                        ){
                            Image(
                                painter = painterResource(R.drawable.ellipse),
                                contentDescription = null,
                                modifier = Modifier.size(76.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(9.dp))

                        Text(
                            "Scott Brown",
                            fontWeight = FontWeight(700),
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )


                        Row(
                            modifier = Modifier.padding(horizontal = 37.dp).align(Alignment.CenterHorizontally),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Text(
                                "Status: ",
                                fontSize = 8.sp,
                                fontWeight = FontWeight(400)

                            )

                            Text(
                                "Online",
                                fontSize = 8.sp,
                                fontWeight = FontWeight(400),
                                color = Online
                            )

                        }

                        Spacer(modifier = Modifier.height(11.dp))

                        Row(
                            modifier = Modifier.padding(horizontal = 37.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Column() {
                                Text(
                                    "Earned",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight(400),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    "$5000",
                                    fontWeight = FontWeight(700),
                                    fontSize = 10.sp,
                                    color = Pink1,
                                    textAlign = TextAlign.Center
                                )
                            }

                            Spacer(modifier = Modifier.width(5.dp))

                            Icon(
                                painter = painterResource(R.drawable.sepration),
                                contentDescription = null,
                                modifier = Modifier.size(1.dp, 30.dp)
                            )

                            Spacer(modifier = Modifier.width(5.dp))

                            Column() {
                                Text(
                                    "Staked",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight(400),
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    "$2000",
                                    fontWeight = FontWeight(700),
                                    fontSize = 10.sp,
                                    color = Pink1,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(32.dp))

                        Row(
                            modifier = Modifier.padding(horizontal = 37.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Icon(
                                painter = painterResource(R.drawable.royal_crown),
                                contentDescription = null,
                                tint = Gold
                            )
                            Spacer(modifier = Modifier.width(9.dp))
                            Text(
                                "Gold Player",
                                fontSize = 18.sp,
                                fontWeight = FontWeight(400),
                                color = Gold
                            )
                        }

                    }
                }

            }

        }
    }

}
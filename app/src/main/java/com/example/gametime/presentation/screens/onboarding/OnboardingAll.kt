package com.example.gametime.presentation.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.presentation.navigation.Routes
import com.example.uikit.components.AppButton
import com.example.uikit.theme.PinkEnd


/**
 * Универсальные шаблон экранов Onboarding.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

@Composable
fun OnboardingAll(
    navController: NavController
) {

    val pagerState = rememberPagerState(
        pageCount = { 3 }
    )
    Scaffold(
        bottomBar = {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.BottomCenter
            ){
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 45.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == 0)
                                    Color(0xFFFA5075)
                                else
                                    Color(0xFFFFD1DC)
                            )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == 1)
                                    Color(0xFFFA5075)
                                else
                                    Color(0xFFFFD1DC)
                            )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == 2)
                                    Color(0xFFFA5075)
                                else
                                    Color(0xFFFFD1DC)
                            )
                    )
                }
            }
        }
    ) {innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) { page ->

            when (page) {
                0 -> Onboarding(
                    R.drawable.image_1,
                    "Get Paid! Playing Video Game",
                    "Earn points and real cash when you win a battle with no delay in cashing out",

                    ){
                    OnboardingButtonSkip(onClick = {navController.navigate(Routes.SignUpScreen.route)})
                }

                1 -> Onboarding(
                    R.drawable.image_2,
                    "Schedule Games With Friends ",
                    "Easily create an upcoming event and get ready for battle. Yeah! real combat fella.",

                    ){
                    OnboardingButtonSkip(onClick = {navController.navigate(Routes.SignUpScreen.route)})
                }

                2 -> Onboarding(
                    R.drawable.image_3,
                    "Text, Audio and Video Chat",
                    "Intuitive real life experience on mobile. Chat with fellow gamers before and after combat for free!",

                    ){
                    AppButton(
                        "Let's Combat!",
                        onClick = {navController.navigate(Routes.SignUpScreen.route)}
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PROnboardingButtonSkip(){
    OnboardingButtonSkip(
        onClick = {}
    )
}

@Composable
fun OnboardingButtonSkip(
    onClick: () -> Unit
){
    Box(
        modifier = Modifier
            .size(50.dp, 21.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(100))
            .clickable{
                onClick()
            },
        contentAlignment = Alignment.Center
    ){
        Text(
            "Skip",
            fontSize = 14.sp,
            fontWeight = FontWeight(700),
            color = PinkEnd
        )
    }
}
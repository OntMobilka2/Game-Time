package com.example.gametime.presentation.screens.schedule

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.presentation.navigation.Routes
import com.example.gametime.presentation.ui.theme.other_components.AppTextField
import com.example.uikit.components.AppButton
import com.example.uikit.theme.PinkEnd
import org.koin.androidx.compose.koinViewModel


/**
 * экран Logout.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

@Composable
fun ScheduleScreen(
    navController: NavController,
    vm: Schedule_VM = koinViewModel()
){
    val state = vm.state.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 30.dp)
    ){
        Spacer(modifier = Modifier.height(60.dp))

        Image(
            painter = painterResource(R.drawable.back_icon),
            contentDescription = null,
            modifier = Modifier.align(Alignment.Start).clickable(onClick = {navController.navigate(Routes.LandingScreen.route)})
        )

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            "Schedule Game",
            fontSize = 22.sp,
            fontWeight = FontWeight(700),
            color = PinkEnd
        )

        Spacer(modifier = Modifier.height(30.dp))

        AppTextField(
            "Game Name",
            state.value.gameName,
            onValueChange = {vm.GameName(it)}
        )

        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(
            "Category",
            state.value.category,
            onValueChange = {vm.Category(it)}
        )

        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(
            "Winning Price",
            state.value.winningPrice,
            onValueChange = {vm.WinningPrice(it)}
        )

        Spacer(modifier = Modifier.height(30.dp))

        AppTextField(
            "Description",
            state.value.description,
            onValueChange = {vm.Description(it)}
        )


        Spacer(modifier = Modifier.height(30.dp))

        AppButton("Publish", {})


    }

}

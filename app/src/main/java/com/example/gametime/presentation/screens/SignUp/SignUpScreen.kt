package com.example.gametime.presentation.screens.SignUp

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.example.gametime.presentation.ui.theme.other_components.AppTextField
import com.example.uikit.components.AppButton
import com.example.uikit.theme.PinkEnd
import org.koin.androidx.compose.koinViewModel

/**
 * экран регистрации.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

@Composable
fun SignUpScreen(
    navController: NavController,
    vm: SignUpVM = koinViewModel()

){

    val state = vm.state.collectAsState()

    Column(
         modifier = Modifier
             .fillMaxSize()
             .padding(horizontal = 27.dp)
             .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(R.drawable.image_4),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 65.dp)
                .size(321.dp, 247.dp)
        )

        Spacer(modifier = Modifier.height(26.dp))

        Column(
            modifier = Modifier
                .padding(horizontal = 25.dp)
        ) {
            Text(
                "Create Account",
                fontSize = 22.sp,
                fontWeight = FontWeight(700),
                color = PinkEnd,
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "Hi, kindly fill in the form to proceed combat",
                fontSize = 12.sp,
                fontWeight = FontWeight(400),
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Full Name",
                state.value.full_name,
                {vm.FullName(it)}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "User Name",
                state.value.user_name,
                onValueChange = {vm.UserName(it)}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Email",
                state.value.email,
                {vm.Email(it)}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Phone",
                state.value.phone,
                {vm.Phone(it)}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Password",
                state.value.password,
                {vm.Password(it)}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Confirm Password",
                state.value.conf_password,
                {vm.ConfPassword(it)}
            )
        }

        Spacer(modifier = Modifier.height(44.dp))

        AppButton(
            "Create Account",
            onClick = { navController.navigate(Routes.LandingScreen.route)}
        )

        Spacer(modifier = Modifier.height(23.dp))

        Text(
            "Connect With:",
            fontSize = 12.sp,
            fontWeight = FontWeight(700),
            color = PinkEnd
        )

        Spacer(modifier = Modifier.height(7.dp))

        Row(
            modifier = Modifier.padding(horizontal = 100.dp),
            verticalAlignment = Alignment.CenterVertically
        ){

            Image(
                painter = painterResource(R.drawable.google),
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(15.dp))

            Image(
                painter = painterResource(R.drawable.facebook),
                contentDescription = null
            )

        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Already have an account?",
            fontSize = 12.sp,
            fontWeight = FontWeight(400)
        )

        Box(
            modifier = Modifier
                .size(50.dp, 21.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(100))
                .clickable( onClick ={ navController.navigate(Routes.SignInScreen.route)}),
            contentAlignment = Alignment.Center
        ){
            Text(
                "Login",
                fontSize = 12.sp,
                fontWeight = FontWeight(700),
                color = PinkEnd
            )
        }


    }
}
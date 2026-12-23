package com.example.gametime.SignUp

import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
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
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.navigation.Routes
import com.example.gametime.ui.theme.other_components.AppTextField
import com.example.uikit.components.AppButton
import com.example.uikit.theme.PinkEnd

@Composable
fun SignUpScreen(
    navController: NavController,

){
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
                "", {}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "User Name",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Email",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Phone",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Password",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Confirm Password",
                "",
                onValueChange = {}
            )
        }

        Spacer(modifier = Modifier.height(44.dp))

        AppButton(
            "Create Account",
            onClick = { navController.navigate(Routes.LandingScreen.route)}
        )

        Spacer(modifier = Modifier.height(23.dp))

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
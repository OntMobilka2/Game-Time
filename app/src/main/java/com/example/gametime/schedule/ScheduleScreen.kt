package com.example.gametime.schedule

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.navigation.Routes
import com.example.gametime.ui.theme.other_components.AppTextField
import com.example.uikit.theme.PinkEnd
import org.jetbrains.annotations.Async

@Composable
fun ScheduleScreen(
    navController: NavController
){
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
            "",
            onValueChange = {}
        )

        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(
            "Category",
            "",
            onValueChange = {}
        )

        Spacer(modifier = Modifier.height(24.dp))

        AppTextField(
            "Winning Price",
            "",
            onValueChange = {}
        )

        Spacer(modifier = Modifier.height(30.dp))

        AppTextField(
            "Description",
            "",
            onValueChange = {}
        )



    }

}



@Composable
fun DatePickerModal(
    onDateSelected: (Long?) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState()

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onDateSelected(datePickerState.selectedDateMillis)
                onDismiss()
            }) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}
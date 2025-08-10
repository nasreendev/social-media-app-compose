package com.test.firebaseauthapp.presentation.user.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontStyle
import com.test.firebaseauthapp.domain.model.user.UserModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun UserCard(user: UserModel) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        Text(
            text = user.username,
            fontSize = 16.sp,
            modifier = Modifier
                .padding(8.dp)
        )

        Text(
            text = user.email,
            fontSize = 17.sp,
            modifier = Modifier
                .padding(8.dp)
        )

        Text(
            text = user.createdAt,
            fontSize = 13.sp,
            fontStyle = FontStyle.Italic,
            modifier = Modifier
                .padding(8.dp)
                .align(Alignment.End)
        )
    }
}

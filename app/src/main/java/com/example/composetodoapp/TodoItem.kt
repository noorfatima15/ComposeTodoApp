package com.example.composetodoapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun TodoItem(item: Todo, onDelete: ()->Unit){
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clip(
            RoundedCornerShape(10.dp)
        ).background(
            MaterialTheme.colorScheme.primary
        ).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically

    ) {
        Column (
            modifier = Modifier.weight(1f).padding(5.dp)
        ){
            Text(SimpleDateFormat("HH:mm:aa, dd//mm", Locale.ENGLISH ).format(item.createdAt), fontSize = 10.sp,
                color = Color.LightGray
                )
            Text(item.title, fontSize = 20.sp,
                color = Color.White
                )

        }
        IconButton(
            onClick = onDelete,

        ) {
            Icon(painter = painterResource(id= R.drawable.baseline_delete_24 ),
                contentDescription = "Delete",
                tint = Color.White,
                )
        }
    }
}
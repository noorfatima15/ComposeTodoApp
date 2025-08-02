package com.example.composetodoapp

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun  TodoListPage(viewModel: TodoViewModel){
    val todoList  by viewModel.todoList.observeAsState()
    var inputText by remember {
        mutableStateOf("")
    }
     Column(
         modifier = Modifier.fillMaxHeight().padding(8.dp),

     ) {
         Row (
             modifier = Modifier.fillMaxWidth().padding(
                 bottom = 10.dp
             ),
             horizontalArrangement = Arrangement.SpaceEvenly
         ){
             OutlinedTextField(
                 value = inputText, onValueChange = {
                 inputText = it
             })
             Button(onClick = {viewModel.addTodo(title = inputText

             )
                 inputText= ""
             }) {
                 Text("Add")
             }
         }
         todoList?.let {
             LazyColumn (content = {
                 itemsIndexed(it){ index: Int, todo: Todo ->
                     TodoItem(item = todo, onDelete = {
                         viewModel.deleteTodo(id = todo.id)
                     })
                 }
             })
         }?: Box(
             modifier = Modifier
                 .fillMaxSize(),
             contentAlignment = androidx.compose.ui.Alignment.Center
         ) {
             Text(
                 text = "No Items Added",
                 textAlign = TextAlign.Center,
                 fontSize = 16.sp
             )
         }

     }
}
package kz.misal.applicationlayoutcouirce_36_4


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kz.misal.applicationlayoutcouirce_36_4.ui.theme.ApplicationLayoutCouirce_36_4Theme
import java.util.UUID

data class TodoItem(
    val todoName: String,
    val isImportant: Boolean = false,
    val id: String = UUID.randomUUID().toString()
)

@Composable
fun Item(
    todoItem: TodoItem,
    modifier: Modifier = Modifier,
    onDelete: () -> Unit,
    onChangeImportant: () -> Unit
) {
    // В разработке под Android R и android.R — это классы,
    // содержащие ссылки на ресурсы (ID, строковые ресурсы, изображения), но они указывают на разные источники.
    // R относится к ресурсам вашего приложения,
    // а android.R — к встроенным ресурсам операционной системы Android

    // берём картинку из ресурсов операционной системы Android
    val poctureRId = android.R.drawable.btn_star_big_on

    Card(modifier) {
        Box(
            Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart
        ) {
            IconButton(onDelete) {
                Icon(
                    painterResource(poctureRId), contentDescription = "Delete",
                    tint = Color.Red
                )
            }
            Text(
                text = todoItem.todoName, modifier = Modifier.offset(x = 64.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}


@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var inputText by rememberSaveable() { mutableStateOf("") }

//    val todoItemList = remember() { mutableStateListOf<TodoItem>() }

    val context = LocalContext.current
    val storage = remember { TodoStorage(context) }
    // Загружаем начальный список из SharedPreferences
    val todoItemList = rememberSaveable {
        mutableStateListOf<TodoItem>().apply { addAll(storage.loadTasks()) }
    }

    // Сохраняем при каждом изменении списка
    LaunchedEffect(todoItemList.size, todoItemList.map { it.isImportant }) {
        storage.saveTasks(todoItemList)
    }

    // берём картинку из ресурсов операционной системы Android
    val poctureRId = android.R.drawable.ic_input_add

    Column(modifier = modifier) {
        Row {
            TextField(value = inputText, { inputText = it })
            IconButton({ todoItemList.add(TodoItem(inputText)); inputText = "" }) {
                Image(painterResource(poctureRId), "")
            }
        }
        //https://developer.android.com/develop/ui/compose/lists#lazy
        LazyColumn(
            modifier = modifier,
            // отступы всей группы элементов
            contentPadding = PaddingValues(horizontal = 8.dp),
            // расстояние между элементами
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            items(todoItemList) {
                Item(it, Modifier.fillMaxWidth(), { todoItemList.remove(it) }, {})
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ApplicationLayoutCouirce_36_4Theme {
        MainScreen()
    }
}
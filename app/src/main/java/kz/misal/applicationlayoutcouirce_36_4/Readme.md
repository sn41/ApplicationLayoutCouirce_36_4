## Поле ввода, кнопка, список

Такс, восстановим наш исходный код:
```kotlin
// todo Это класс для хранения элемента задачи списка задач
//  что поменялось по сравнению с предыдущим заданием? 
data class TodoItem(
    val todoName: String,
    val isImportant: Boolean = false,
    val id: String = UUID.randomUUID().toString()
)

// todo Это функция для отображения элемента списка задач.
//  Обратите внимание, из какого ресурса было получено изображение
//  В разработке под Android R и android.R — это классы,
//  содержащие ссылки на ресурсы (ID, строковые ресурсы, изображения), но они указывают на разные источники.
//  R относится к ресурсам вашего приложения,
//  а android.R — к встроенным ресурсам операционной системы Android

// todo Это изображение не передаёт смысл действия "удаление", замените его.
@Composable
fun Item(
    todoItem: TodoItem,
    modifier: Modifier = Modifier,
    onDelete: () -> Unit,
    onChangeImportant: () -> Unit
) {
   
    // берём картинку из ресурсов операционной системы Android
    val poctureRId = android.R.drawable.btn_star_big_on

    Card(modifier) {
        Box(
            Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart
        ) {
            IconButton(onDelete) {
                Image(painterResource(poctureRId), "")
            }
            Text(text = todoItem.todoName, modifier = Modifier.offset(x = 64.dp))
        }
    }
}

// todo Обратите внимание, как мы задаём отступы между элементами списка!
//  contentPadding для этого НЕ РАБОТАЕТ!
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var inputText by rememberSaveable() { mutableStateOf("") }
    val todoItemList = remember { mutableStateListOf<TodoItem>() }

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
```

## Если приложение закрыть, данные исчезнут!

Добавим механизм сохранения, будем использовать [SharedPreferences](https://metanit.com/kotlin/jetpack/11.4.php)

Он позволяет поместить в память устройства простые данные, например строку. И получить её.

Мы хотим сохранять в памяти целый список данных. Да не простых String, а Item! Как это сделать?

- Нам нужен кто-то (это будет **GSON**) кто умеет преобразовать список в строку и обратно;
- Нам нужен кто-то (напишем класс **Storage**, используем его объект) кто получит **SharedPreferences** (надо попросить у application) и сможет выполнять **сохранение и загрузку**;
- Нам нужно как-то поймать момент, когда в список добавляют данные и **сохранять** его. **Незаметно** для пользователя! Не тормозя интерфейс приложения;
- И, конечно, **перед началом работы читать список из памяти**.

Приступим,

## GSON

> Gson (или Google Gson) — это популярная библиотека Java с открытым исходным кодом, разработанная компанией Google. 
>  Она используется для **сериализации** объектов Java в формат JSON и **десериализации** строк JSON обратно в Java-объекты. 
>  Библиотека обеспечивает удобный парсинг данных, получаемых от API.

> Основные характеристики и применение Gson:
> - Назначение: Преобразование Java-объектов в JSON (toJson) и наоборот (fromJson).
> - Простота: Работает со стандартными настройками, позволяя конвертировать сложные структуры данных с минимальным кодом.
> - Гибкость: Поддерживает сложную структуру данных, включая вложенные объекты и коллекции.
> - Android и Java: Широко применяется в Android-разработке и Java-приложениях для обмена данными между сервером и клиентом.

Пример использования:
```java
Gson gson = new Gson(); 
// Сериализация (Объект -> JSON)
String json = gson.toJson(myObject); 
// Десериализация (JSON -> Объект)
MyClass obj = gson.fromJson(json, MyClass.class);
```

> Для использвания **GSON** необходимо добавить в раздел `dependencies` в `build.gradle.kts`
зависимость `implementation ("com.google.code.gson:gson:2.13.2")`

## Добавим файл TodoStorage






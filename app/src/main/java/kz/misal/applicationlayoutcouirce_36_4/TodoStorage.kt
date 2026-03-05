package kz.misal.applicationlayoutcouirce_36_4

import android.content.Context
// todo Требуется добавить в
//  dependencies build.gradle:
//  implementation ("com.google.code.gson:gson:2.13.2")
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.UUID

private const val TASKS_LIST = "tasks_list"
private const val STORAGE_KEY = "todo_prefs"

class TodoStorage(context: Context) {
    // Получили хранилище по ключу STORAGE_KEY.
    private val prefs = context.getSharedPreferences(STORAGE_KEY, Context.MODE_PRIVATE)
    // Объект, который будет выполнять преобразование.
    private val gson = Gson()

    // Так будем сохранять
    fun saveTasks(tasks: List<TodoItem>) {
        val json = gson.toJson(tasks)
        prefs.edit().putString(TASKS_LIST, json).apply()
    }

    // Так будем читать
    fun loadTasks(): List<TodoItem> {
        val json = prefs.getString(TASKS_LIST, null) ?: return emptyList()
        val type = object : TypeToken<List<TodoItem>>() {}.type
        return gson.fromJson(json, type)
    }
}
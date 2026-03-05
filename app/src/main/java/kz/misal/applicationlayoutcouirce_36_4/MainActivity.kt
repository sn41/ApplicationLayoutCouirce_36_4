package kz.misal.applicationlayoutcouirce_36_4

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import kz.misal.applicationlayoutcouirce_36_4.ui.theme.ApplicationLayoutCouirce_36_4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApplicationLayoutCouirce_36_4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


class PreferencesManager(context: Context) {
    private val sharedPreferences = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveData(data: UserData){
        val json = gson.toJson(data)
        sharedPreferences.edit().putString(str_KEY, json)
    }

    fun loadData(): UserData{
        val json = sharedPreferences.getString(str_KEY, null)
        return if (json != null) gson.fromJson(json, UserData::class.java) else UserData()
    }
}

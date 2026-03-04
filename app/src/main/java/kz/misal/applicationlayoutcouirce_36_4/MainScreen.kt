package kz.misal.applicationlayoutcouirce_36_4

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kz.misal.applicationlayoutcouirce_36_4.ui.theme.ApplicationLayoutCouirce_36_4Theme

@Composable
fun MainScreen(modifier: Modifier = Modifier.Companion) {
    Text(
        text = "Hello Android!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    ApplicationLayoutCouirce_36_4Theme {
        MainScreen()
    }
}
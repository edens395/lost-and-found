package dev.eden.lostfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.res.stringResource
import dev.eden.lostfound.model.Model
import dev.eden.lostfound.ui.ItemFormScreen
import dev.eden.lostfound.ui.theme.LostFoundTheme

/** Screen 2: report a new item. Save adds it to the Model and closes this screen, back to the list. */
class NewItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                ItemFormScreen(
                    screenTitle = stringResource(R.string.new_item_title),
                    initial = null,
                    originalId = null,
                    onSave = { item ->
                        Model.addItem(item)
                        finish()
                    },
                    onBack = { finish() },
                )
            }
        }
    }
}

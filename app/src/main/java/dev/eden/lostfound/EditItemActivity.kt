package dev.eden.lostfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.res.stringResource
import dev.eden.lostfound.model.Model
import dev.eden.lostfound.ui.ItemFormScreen
import dev.eden.lostfound.ui.theme.LostFoundTheme

/**
 * Screen 4: edit or delete an item. Every field can change, including the id.
 *
 * The Intent brings the ORIGINAL id. We keep it, and Save and Delete use it, not the id in the form.
 */
class EditItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val originalId = intent.getStringExtra(EXTRA_ITEM_ID) ?: ""
        val item = Model.getItem(originalId)
        if (item == null) {
            finish() // the item was deleted, or the app was restarted and the in-memory data is gone
            return
        }
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                ItemFormScreen(
                    screenTitle = stringResource(R.string.edit_item_title),
                    initial = item,
                    originalId = originalId,
                    onSave = { newItem ->
                        Model.updateItem(originalId, newItem)
                        backToList()
                    },
                    onBack = { finish() },
                    onDelete = {
                        Model.deleteItem(originalId)
                        backToList()
                    },
                )
            }
        }
    }

    /**
     * Back to the list, closing Details too: Details still holds the old id, which may not exist anymore.
     * CLEAR_TOP closes every screen above the list; SINGLE_TOP keeps the list we already have.
     */
    private fun backToList() {
        val intent = Intent(this, ItemsListActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
        startActivity(intent)
        finish()
    }
}

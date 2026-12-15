package dev.eden.lostfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.eden.lostfound.model.Item
import dev.eden.lostfound.model.Model
import dev.eden.lostfound.ui.ItemPicture
import dev.eden.lostfound.ui.LostFoundTopBar
import dev.eden.lostfound.ui.theme.LostFoundTheme
import dev.eden.lostfound.ui.theme.spacing

/** Screen 3: one item, read only. The Intent brings the item's id. */
class ItemDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val itemId = intent.getStringExtra(EXTRA_ITEM_ID) ?: ""
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                // Read from the Model on every draw, so a status changed on the list shows here too.
                ItemDetailsScreen(
                    item = Model.getItem(itemId),
                    onEditClick = { openEdit(itemId) },
                    onBack = { finish() },
                )
            }
        }
    }

    private fun openEdit(itemId: String) {
        val intent = Intent(this, EditItemActivity::class.java)
        intent.putExtra(EXTRA_ITEM_ID, itemId)
        startActivity(intent)
    }
}

@Composable
fun ItemDetailsScreen(item: Item?, onEditClick: () -> Unit, onBack: () -> Unit) {
    val spacing = MaterialTheme.spacing
    Scaffold(
        topBar = { LostFoundTopBar(stringResource(R.string.details_title), onBack = onBack) },
        bottomBar = {
            if (item != null) {
                Row(modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(spacing.s), horizontalArrangement = Arrangement.End) {
                    Button(onClick = onEditClick) { Text(stringResource(R.string.edit)) }
                }
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(spacing.l),
            verticalArrangement = Arrangement.spacedBy(spacing.m),
        ) {
            if (item == null) {
                Text(stringResource(R.string.item_not_found))
                return@Column
            }
            ItemPicture(Modifier.size(56.dp))
            DetailLine(R.string.field_title, item.title)
            DetailLine(R.string.field_id, item.id)
            DetailLine(R.string.field_phone, item.phone)
            DetailLine(R.string.field_location, item.location)
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Read only here: the status is changed on the list or in Edit.
                Checkbox(checked = item.isReturned, onCheckedChange = null, enabled = false)
                Text(stringResource(R.string.returned))
            }
        }
    }
}

/** One line: "location: Library, 2nd floor". */
@Composable
private fun DetailLine(label: Int, value: String) {
    Text(stringResource(R.string.detail_line, stringResource(label), value), style = MaterialTheme.typography.bodyLarge)
}

@Preview(showBackground = true)
@Preview(showBackground = true, locale = "he")
@Composable
private fun ItemDetailsScreenPreview() {
    LostFoundTheme {
        ItemDetailsScreen(
            item = Item("LF-1024", "Black backpack", "054-1234567", "Library, 2nd floor", isReturned = true),
            onEditClick = {},
            onBack = {},
        )
    }
}

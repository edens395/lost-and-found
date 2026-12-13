package dev.eden.lostfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.eden.lostfound.model.Item
import dev.eden.lostfound.model.Model
import dev.eden.lostfound.ui.LostFoundTopBar
import dev.eden.lostfound.ui.theme.LostFoundTheme
import dev.eden.lostfound.ui.theme.spacing

/** Screen 1: every item in a list. The launcher opens this screen. */
class ItemsListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LostFoundTheme {
                ItemsListScreen(
                    // Model.items is a state list: when another screen changes it, this list is redrawn.
                    items = Model.items,
                    onItemClick = { item -> openDetails(item.id) },
                    onReturnedChange = { item, isReturned -> Model.setReturned(item.id, isReturned) },
                    onAddClick = { startActivity(Intent(this, NewItemActivity::class.java)) },
                )
            }
        }
    }

    private fun openDetails(itemId: String) {
        val intent = Intent(this, ItemDetailsActivity::class.java)
        intent.putExtra(EXTRA_ITEM_ID, itemId)
        startActivity(intent)
    }
}

@Composable
fun ItemsListScreen(
    items: List<Item>,
    onItemClick: (Item) -> Unit,
    onReturnedChange: (Item, Boolean) -> Unit,
    onAddClick: () -> Unit,
) {
    val spacing = MaterialTheme.spacing
    Scaffold(
        topBar = { LostFoundTopBar(stringResource(R.string.list_title)) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(painterResource(R.drawable.ic_add), contentDescription = stringResource(R.string.add_item))
            }
        },
    ) { innerPadding ->
        if (items.isEmpty()) {
            Text(
                stringResource(R.string.list_empty),
                modifier = Modifier.padding(innerPadding).padding(spacing.l),
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentPadding = PaddingValues(spacing.l),
                verticalArrangement = Arrangement.spacedBy(spacing.s),
            ) {
                // key = id: each row follows its item, even when items are added, removed or change id.
                items(items, key = { it.id }) { item ->
                    ItemRow(
                        item = item,
                        onClick = { onItemClick(item) },
                        onReturnedChange = { isReturned -> onReturnedChange(item, isReturned) },
                    )
                }
            }
        }
    }
}

/** One row: picture, title, id and the "returned" checkbox. Tapping the row (not the checkbox) opens details. */
@Composable
fun ItemRow(item: Item, onClick: () -> Unit, onReturnedChange: (Boolean) -> Unit) {
    val spacing = MaterialTheme.spacing
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(spacing.m),
            horizontalArrangement = Arrangement.spacedBy(spacing.m),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painterResource(R.drawable.item_picture),
                contentDescription = null, // the same picture for every item, so it says nothing new
                modifier = Modifier.size(56.dp),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    item.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    stringResource(R.string.item_id_value, item.id),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Checkbox(checked = item.isReturned, onCheckedChange = onReturnedChange)
                Text(stringResource(R.string.returned), style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Preview(showBackground = true, locale = "he")
@Composable
private fun ItemsListScreenPreview() {
    LostFoundTheme {
        ItemsListScreen(
            items = listOf(
                Item("1001", "Black wallet", "050-1234567", "Library"),
                Item("1002", "Car keys", "052-7654321", "Parking lot B", isReturned = true),
            ),
            onItemClick = {},
            onReturnedChange = { _, _ -> },
            onAddClick = {},
        )
    }
}

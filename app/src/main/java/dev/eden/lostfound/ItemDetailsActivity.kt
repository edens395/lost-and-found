package dev.eden.lostfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.eden.lostfound.model.Item
import dev.eden.lostfound.model.Model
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
    Scaffold(topBar = { LostFoundTopBar(stringResource(R.string.details_title), onBack = onBack) }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(spacing.l),
            verticalArrangement = Arrangement.spacedBy(spacing.l),
        ) {
            if (item == null) {
                Text(stringResource(R.string.item_not_found))
                return@Column
            }
            Image(
                painterResource(R.drawable.item_picture),
                contentDescription = null,
                modifier = Modifier.size(160.dp).align(Alignment.CenterHorizontally),
            )
            DetailLine(R.string.field_title, item.title)
            DetailLine(R.string.field_id, item.id)
            DetailLine(R.string.field_phone, item.phone)
            DetailLine(R.string.field_location, item.location)
            val status = if (item.isReturned) R.string.status_returned else R.string.status_not_returned
            DetailLine(R.string.field_status, stringResource(status))
            Button(onClick = onEditClick, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.edit))
            }
        }
    }
}

/** A small label ("Location") over its value ("Library, 2nd floor"). */
@Composable
private fun DetailLine(label: Int, value: String) {
    Column {
        Text(
            stringResource(label),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Preview(showBackground = true, locale = "he")
@Composable
private fun ItemDetailsScreenPreview() {
    LostFoundTheme {
        ItemDetailsScreen(
            item = Item("1001", "Black wallet", "050-1234567", "Library, 2nd floor"),
            onEditClick = {},
            onBack = {},
        )
    }
}

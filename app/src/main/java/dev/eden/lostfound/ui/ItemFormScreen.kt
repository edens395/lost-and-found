package dev.eden.lostfound.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.eden.lostfound.R
import dev.eden.lostfound.model.Item
import dev.eden.lostfound.model.Model
import dev.eden.lostfound.ui.theme.LostFoundTheme
import dev.eden.lostfound.ui.theme.spacing

/**
 * The form of New item and Edit item: title, id, phone, location and "returned".
 *
 * [initial] is the item being edited, or null for a new item. [originalId] is its id before editing: the item may
 * keep its own id, but not take the id of another item. [onDelete] is null on New item, so there is no Delete.
 */
@Composable
fun ItemFormScreen(
    screenTitle: String,
    initial: Item?,
    originalId: String?,
    onSave: (Item) -> Unit,
    onBack: () -> Unit,
    onDelete: (() -> Unit)? = null,
) {
    // rememberSaveable: what the user typed survives rotation.
    var title by rememberSaveable { mutableStateOf(initial?.title ?: "") }
    var id by rememberSaveable { mutableStateOf(initial?.id ?: "") }
    var phone by rememberSaveable { mutableStateOf(initial?.phone ?: "") }
    var location by rememberSaveable { mutableStateOf(initial?.location ?: "") }
    var isReturned by rememberSaveable { mutableStateOf(initial?.isReturned ?: false) }
    // Errors show only after the first Save, not while the user is still typing.
    var showErrors by rememberSaveable { mutableStateOf(false) }
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

    val titleError = if (title.isBlank()) R.string.error_required else null
    val idError = when {
        id.isBlank() -> R.string.error_required
        !Model.isIdFree(id.trim(), exceptId = originalId) -> R.string.error_id_taken
        else -> null
    }
    val phoneError = if (phone.isBlank()) R.string.error_required else null
    val locationError = if (location.isBlank()) R.string.error_required else null
    val hasErrors = titleError != null || idError != null || phoneError != null || locationError != null

    val spacing = MaterialTheme.spacing
    Scaffold(
        // imePadding: the whole screen ends above the keyboard, so the fields and buttons are never under it.
        // (With enableEdgeToEdge, adjustResize in the manifest no longer does this for us.)
        modifier = Modifier.imePadding(),
        topBar = { LostFoundTopBar(screenTitle, onBack = onBack) },
        bottomBar = {
            // CANCEL, (DELETE on Edit only,) SAVE: one row of equal buttons at the bottom.
            Row(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(spacing.s),
                horizontalArrangement = Arrangement.spacedBy(spacing.s),
            ) {
                OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.cancel))
                }
                if (onDelete != null) {
                    OutlinedButton(onClick = { showDeleteDialog = true }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.delete))
                    }
                }
                Button(
                    onClick = {
                        showErrors = true
                        if (!hasErrors) {
                            onSave(Item(id.trim(), title.trim(), phone.trim(), location.trim(), isReturned))
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text(stringResource(R.string.save))
                }
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(spacing.l),
            verticalArrangement = Arrangement.spacedBy(spacing.s),
        ) {
            ItemPicture(Modifier.size(56.dp))
            FormField(R.string.field_title, title, { title = it }, if (showErrors) titleError else null)
            FormField(R.string.field_id, id, { id = it }, if (showErrors) idError else null)
            // KeyboardType.Phone only picks the keyboard; a paste or a hardware keyboard can still type letters.
            FormField(
                R.string.field_phone,
                phone,
                { if (isPhoneText(it)) phone = it },
                if (showErrors) phoneError else null,
                KeyboardType.Phone,
            )
            FormField(R.string.field_location, location, { location = it }, if (showErrors) locationError else null)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = isReturned, onCheckedChange = { isReturned = it })
                Text(stringResource(R.string.returned))
            }
        }
    }

    if (showDeleteDialog && onDelete != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(stringResource(R.string.delete_confirm_title)) },
            text = { Text(stringResource(R.string.delete_confirm_text)) },
            confirmButton = { TextButton(onClick = onDelete) { Text(stringResource(R.string.delete)) } },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text(stringResource(R.string.cancel)) }
            },
        )
    }
}

/** True if [text] has only what a phone number can have: digits, "-" and a "+" at the start. */
fun isPhoneText(text: String): Boolean =
    text.withIndex().all { (index, char) -> char.isDigit() || char == '-' || (char == '+' && index == 0) }

/** One text field with its label, and an error message under it when [error] is not null. */
@Composable
private fun FormField(
    label: Int,
    value: String,
    onValueChange: (String) -> Unit,
    error: Int?,
    keyboardType: KeyboardType = KeyboardType.Text,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(label)) },
        isError = error != null,
        supportingText = { if (error != null) Text(stringResource(error)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Preview(showBackground = true)
@Preview(showBackground = true, locale = "he")
@Composable
private fun EditFormPreview() {
    LostFoundTheme {
        ItemFormScreen(
            screenTitle = "Edit Item",
            initial = Item("LF-1024", "Black backpack", "054-1234567", "Library, 2nd floor"),
            originalId = "LF-1024",
            onSave = {},
            onBack = {},
            onDelete = {},
        )
    }
}

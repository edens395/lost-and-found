package dev.eden.lostfound.model

/** One lost or found item. Immutable: to change it, make a copy with copy(...) and give it to Model. */
data class Item(
    val id: String,
    val title: String,
    val phone: String,
    val location: String,
    val isReturned: Boolean = false,
)

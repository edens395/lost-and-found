package dev.eden.lostfound.ui

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import dev.eden.lostfound.R

/** The one static picture every item shows. The caller chooses its size. */
@Composable
fun ItemPicture(modifier: Modifier = Modifier) {
    Image(
        painterResource(R.drawable.item_picture),
        contentDescription = null, // the same picture for every item, so it says nothing new
        modifier = modifier,
    )
}

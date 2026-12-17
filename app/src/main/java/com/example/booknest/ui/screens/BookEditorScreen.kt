package com.example.booknest.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.then
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.booknest.R
import com.example.booknest.ui.BookEditorData
import com.example.booknest.ui.BookEditorFormErrors
import com.example.booknest.ui.BookEditorMode
import com.example.booknest.ui.BookFormat
import com.example.booknest.ui.ReadingStatus
import com.example.booknest.ui.components.BookNestDropdownField
import com.example.booknest.ui.components.BookNestTextField
import com.example.booknest.ui.rememberBookEditorFormState
import com.example.booknest.ui.theme.BookNestTheme
import com.example.booknest.ui.toBookEditorData
import com.example.booknest.ui.toInitialData
import com.example.booknest.ui.validate

private val PagesInputTransformation =
    InputTransformation.maxLength(6)
        .then(
            {
                if (asCharSequence().any { it !in '0'..'9' }) {
                    revertAllChanges()
                }
            }
        )

@Composable
fun BookEditorScreen(
    mode: BookEditorMode,
    onSaveClicked: (BookEditorData) -> Unit,
    onBackClicked: () -> Unit,
    onCoverPickClicked: () -> Unit,
    modifier: Modifier = Modifier
) {

    val initialData = mode.toInitialData()
    val bookEditorState = rememberBookEditorFormState(initialData)

    var errorsIsVisible by rememberSaveable {
        mutableStateOf(false)
    }

    val validationErrors = if (errorsIsVisible) {
        bookEditorState.validate()
    } else {
        BookEditorFormErrors()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 20.dp, end = 20.dp, top = 12.dp)

    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {

            BookEditorCoverPicker(
                onPickCoverClick = onCoverPickClicked,
                coverUrl = bookEditorState.coverUrl.value,
            )

            BookNestTextField(
                state = bookEditorState.title,
                label = "Title",
                modifier = Modifier.fillMaxWidth(),
                placeholder = "Book title",
                errorMessage = validationErrors.titleError
            )

            BookNestTextField(
                state = bookEditorState.author,
                label = "Author",
                modifier = Modifier.fillMaxWidth(),
                placeholder = "Author name",
                errorMessage = validationErrors.authorError
            )

            BookEditorFormatAndStatus(
                format = bookEditorState.format.value,
                readingStatus = bookEditorState.status.value,
                onFormatChanged = { newFormat -> bookEditorState.format.value = newFormat },
                onReadingStatusChanged = { newStatus -> bookEditorState.status.value = newStatus }
            )

            BookEditorPageFields(
                readPagesState = bookEditorState.readPages,
                totalPagesState = bookEditorState.totalPages,
                readPagesError = validationErrors.readPagesError,
                totalPagesError = validationErrors.totalPagesError
            )

            BookEditorRating(
                rating = bookEditorState.rating.value,
                onRatingChanged = { newRating -> bookEditorState.rating.value = newRating }
            )

            BookEditorPersonalNote(
                personalNoteState = bookEditorState.notes
            )

        }

        BookEditorBottomButtons(
            onSaveClicked = {
                val currentErrors = bookEditorState.validate()

                if (!currentErrors.hasErrors) {
                    errorsIsVisible = false

                    onSaveClicked(bookEditorState.toBookEditorData())
                } else {
                    errorsIsVisible = true
                }
            },
            onCancelClicked = onBackClicked
        )

    }

}

@Composable
fun BookEditorCoverPicker(
    onPickCoverClick: () -> Unit,
    modifier: Modifier = Modifier,
    coverUrl: String? = null,
) {

    val isEmptyCover = coverUrl.isNullOrBlank()

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                role = Role.Button,
                onClick = onPickCoverClick
            )
    ) {

        Box(
            modifier = Modifier
                .size(
                    width = 56.dp,
                    height = 80.dp
                )
                .padding(start = 4.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(color = MaterialTheme.colorScheme.surfaceContainer),
            contentAlignment = Alignment.Center,
        ) {

            if (isEmptyCover) {

                Icon(
                    painter = painterResource(R.drawable.ic_plus_fab),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )

            } else {

                AsyncImage(
                    model = coverUrl,
                    contentDescription = null,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )

            }

        }

        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = 5.dp,
                alignment = Alignment.CenterVertically
            ),
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = if (isEmptyCover) "Add cover" else "Change cover",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "JPG or PNG · optional",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        }

    }

}

@Composable
fun BookEditorFormatAndStatus(
    format: BookFormat?,
    readingStatus: ReadingStatus?,
    onFormatChanged: (BookFormat?) -> Unit,
    onReadingStatusChanged: (ReadingStatus?) -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {

        BookNestDropdownField(
            selectedValue = format,
            onValueSelected = onFormatChanged,
            label = "Format",
            options = BookFormat.entries,
            valueToText = { bookFormat ->
                when(bookFormat) {
                    BookFormat.Physical -> "Paper"
                    BookFormat.Electronic -> "E-book"
                    BookFormat.Both -> "Paper + E-book"
                }
            },
            modifier = Modifier.weight(1f)
        )

        BookNestDropdownField(
            selectedValue = readingStatus,
            onValueSelected = onReadingStatusChanged,
            label = "Status",
            options = ReadingStatus.entries,
            valueToText = { readingStatus ->
                when(readingStatus) {
                    ReadingStatus.Reading -> "Reading"
                    ReadingStatus.WantToRead -> "Want to read"
                    ReadingStatus.Finished -> "Finished"
                }
            },
            modifier = Modifier.weight(1f)
        )

    }

}

@Composable
fun BookEditorPageFields(
    readPagesState: TextFieldState,
    totalPagesState: TextFieldState,
    modifier: Modifier = Modifier,
    readPagesError: String? = null,
    totalPagesError: String? = null
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top,
        modifier = modifier.fillMaxWidth()
    ) {

        BookNestTextField(
            state = readPagesState,
            label = "Current page",
            inputTransformation = InputTransformation.maxLength(6)
                .then(PagesInputTransformation),
            modifier = Modifier.weight(1f),
            lineLimits = TextFieldLineLimits.SingleLine,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            errorMessage = readPagesError
        )

        BookNestTextField(
            state = totalPagesState,
            label = "Total pages",
            inputTransformation = InputTransformation.maxLength(6)
                .then(PagesInputTransformation),
            modifier = Modifier.weight(1f),
            lineLimits = TextFieldLineLimits.SingleLine,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            errorMessage = totalPagesError
        )

    }

}

@Composable
fun BookEditorRating(
    rating: Int?,
    onRatingChanged: (Int?) -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {

        Text(
            text = "Rating (optional)",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {

            for (i in 1..5) {

                IconButton(
                    onClick = { onRatingChanged(if (rating == i) null else i) },
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent,
                        contentColor = MaterialTheme.colorScheme.tertiary
                    )
                ) {

                    Icon(
                        painter = if (rating != null && i <= rating) {
                            painterResource(R.drawable.ic_rating_star_filled)
                        } else {
                            painterResource(R.drawable.ic_rating_star_outlined)
                        },
                        contentDescription = if (rating == i) {
                            "Clear rating"
                        } else {
                            "Rating $i out of 5"
                        }
                    )

                }

            }

        }

    }

}


@Composable
fun BookEditorPersonalNote(
    personalNoteState: TextFieldState,
    modifier: Modifier = Modifier
) {
    BookNestTextField(
        state = personalNoteState,
        label = "Personal notes (optional)",
        placeholder = "Your thoughts, favorite quotes, or a note for your future self…",
        lineLimits = TextFieldLineLimits.MultiLine(
            minHeightInLines = 3,
            maxHeightInLines = 6
        ),
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun BookEditorBottomButtons(
    onSaveClicked: () -> Unit,
    onCancelClicked: () -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp, top = 12.dp)
    ) {

        OutlinedButton(
            onClick = onCancelClicked,
            modifier = Modifier
                .weight(0.3f)
                .heightIn(min = 48.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.primary
            ),
            border = BorderStroke(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary
            ),
            shape = RoundedCornerShape(24.dp)
        ) {

            Text(
                text = "Cancel",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium
                ),
                modifier = Modifier.align(Alignment.CenterVertically)
            )

        }

        Button(
            onClick = onSaveClicked,
            modifier = Modifier
                .weight(0.7f)
                .heightIn(min = 48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            shape = RoundedCornerShape(24.dp)
        ) {

            Text(
                text = "Save",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium
                ),
                modifier = Modifier.align(Alignment.CenterVertically)
            )

        }

    }

}




@Preview(showBackground = true)
@Composable
fun Preview() {
    BookNestTheme {
        BookEditorBottomButtons(
            {},
            {}
        )
    }
}

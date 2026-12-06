package com.example.booknest.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.ui.BookDetailsUiModel
import com.example.booknest.ui.BookFormat
import com.example.booknest.ui.BookInfoUiModel
import com.example.booknest.ui.ButtonUiModel
import com.example.booknest.ui.DetailsScreenUiState
import com.example.booknest.ui.ReadingStatus
import com.example.booknest.ui.components.BookCover
import com.example.booknest.ui.components.BookNestExpandableText
import com.example.booknest.ui.components.BookNestLinearProgressIndicator
import com.example.booknest.ui.components.BookNestStateContent
import com.example.booknest.ui.components.SkeletonBlock
import com.example.booknest.ui.components.rememberShimmerProgress
import kotlin.math.roundToInt

@Composable
fun BookDetailsScreen(
    state: DetailsScreenUiState,
    onAddToLibraryClick: (String) -> Unit,
    onEditClick: (Long) -> Unit,
    onBackClick: () -> Unit,
    onTryAgainClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    when(state) {
        is DetailsScreenUiState.Success -> {
            BookDetailsSuccessState(
                book = state.bookDetails,
                onEditClick = onEditClick,
                onAddToLibraryClick = onAddToLibraryClick,
                modifier = modifier.fillMaxSize()
            )
        }
        DetailsScreenUiState.Loading -> {
            BookDetailsLoadingState(
                modifier = modifier.fillMaxSize()
            )
        }
        DetailsScreenUiState.Error -> {
            BookDetailsErrorState(
                onTryAgainClick = onTryAgainClick,
                onBackClick = onBackClick,
                modifier = modifier.fillMaxSize()
            )
        }
        DetailsScreenUiState.NotFound -> {
            BookDetailsNotFoundState(
                onBackClick = onBackClick,
                modifier = modifier.fillMaxSize()
            )
        }
    }

}

@Composable
fun BookDetailsSuccessState(
    book: BookDetailsUiModel,
    onEditClick: (Long) -> Unit,
    onAddToLibraryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    val isInLibrary = book is BookDetailsUiModel.InLibrary

    Column(
        modifier = modifier.padding(top = 12.dp, start = 20.dp, end = 20.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .weight(1f)
                .verticalScroll(
                state = rememberScrollState()
            )
        ) {

            BookDetailsOverview(
                bookInfo = book.bookInfo,
                isInLibrary = isInLibrary,
                modifier = Modifier.fillMaxWidth()
            )

            book.bookInfo.description
                ?.takeIf { it.isNotBlank() }
                ?.let {
                BookDetailsDescription(
                    bookDescription = it,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (isInLibrary) {
                val hasFormatOrStatus = book.readingInfo.format != null
                        || book.readingInfo.status != null

                if (hasFormatOrStatus) {
                    BookDetailsFormatAndStatus(
                        bookFormat = book.readingInfo.format,
                        readingStatus = book.readingInfo.status,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                book.readingInfo.readPages?.let {
                    BookDetailsReadingProgress(
                        readPages = it,
                        totalPages = book.bookInfo.totalPages,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

        }

        val buttonModifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp, top = 12.dp)
            .heightIn(min = 48.dp)

        when(book) {
            is BookDetailsUiModel.InLibrary -> {
                BookDetailsBottomButton(
                    title = "Edit",
                    onClick = { onEditClick(book.localId) },
                    modifier = buttonModifier
                )
            }

            is BookDetailsUiModel.NotInLibrary -> {
                BookDetailsBottomButton(
                    title = "Add to library",
                    onClick = { onAddToLibraryClick(book.remoteId) },
                    modifier = buttonModifier
                )
            }
        }
    }

}

@Composable
fun BookDetailsLoadingState(
    modifier: Modifier = Modifier
) {

    val progressState = rememberShimmerProgress()

    Column(
        modifier = modifier.padding(top = 12.dp, start = 20.dp, end = 20.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {

            SkeletonBlock(
                progress = progressState,
                modifier = Modifier.size(width = 140.dp, height = 204.dp),
                shape = RoundedCornerShape(4.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = 10.dp,
                    alignment = Alignment.CenterVertically
                ),
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.weight(1f)
            ) {

                SkeletonBlock(
                    progress = progressState,
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(18.dp)
                )

                SkeletonBlock(
                    progress = progressState,
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(16.dp)
                )

                SkeletonBlock(
                    progress = progressState,
                    modifier = Modifier
                        .fillMaxWidth(0.55f)
                        .height(14.dp)
                )

                SkeletonBlock(
                    progress = progressState,
                    modifier = Modifier
                        .fillMaxWidth(0.4f)
                        .height(20.dp),
                    shape = RoundedCornerShape(14.dp)
                )

            }

        }

        Spacer(Modifier.height(16.dp))

        SkeletonBlock(
            progress = progressState,
            modifier = Modifier
                .fillMaxWidth(0.4f)
                .height(16.dp)
        )

        Spacer(Modifier.height(8.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(3.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            SkeletonBlock(
                progress = progressState,
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(6.dp)
            )

            SkeletonBlock(
                progress = progressState,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(6.dp)
            )

            SkeletonBlock(
                progress = progressState,
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(6.dp)
            )

            SkeletonBlock(
                progress = progressState,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(6.dp)
            )

        }

    }

}

@Composable
fun BookDetailsErrorState(
    onTryAgainClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    BookNestStateContent(
        iconRes = R.drawable.ic_no_cloud_connection,
        titleText = "Unable to load book",
        descriptionText = "Something went wrong while loading the book details. Please try again.",
        modifier = modifier.padding(top = 12.dp, start = 20.dp, end = 20.dp),
        primaryBtn = ButtonUiModel(
            text = "Try again",
            clickHandler = onTryAgainClick
        ),
        secondaryBtn = ButtonUiModel(
            text = "Go back",
            clickHandler = onBackClick
        )
    )

}

@Composable
fun BookDetailsNotFoundState(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    BookNestStateContent(
        iconRes = R.drawable.ic_no_book_found,
        titleText = "Book not found",
        descriptionText = "This book could not be found or is no longer available.",
        modifier = modifier.padding(top = 12.dp, start = 20.dp, end = 20.dp),
        primaryBtn = ButtonUiModel(
            text = "Go back",
            clickHandler = onBackClick
        )
    )

}

@Composable
fun BookDetailsOverview(
    bookInfo: BookInfoUiModel,
    isInLibrary: Boolean,
    modifier: Modifier = Modifier
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(18.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {

        BookCover(
            title = bookInfo.title,
            coverUrl = bookInfo.coverUrl,
            modifier = Modifier.size(width = 140.dp, height = 204.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = 10.dp,
                alignment = Alignment.CenterVertically
            ),
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = bookInfo.title,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = bookInfo.author,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )

            val hasMetadata = (bookInfo.totalPages != null && bookInfo.totalPages > 0)
                    || (bookInfo.firstPublishYear != null)

            if (hasMetadata) {
                BookYearAndPageInfo(
                    bookYear = bookInfo.firstPublishYear,
                    bookPages = bookInfo.totalPages,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            BookDetailsMembershipBadge(isInLibrary = isInLibrary)
        }

    }

}

@Composable
private fun BookDetailsDescription(
    bookDescription: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start,
        modifier = modifier
    ) {

        Text(
            text = "About this book",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Medium,
                lineHeight = 21.sp
            ),
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.fillMaxWidth()
        )

        BookNestExpandableText(
            text = bookDescription,
            modifier = Modifier.fillMaxWidth(),
            collapsedMaxLines = 2
        )

    }
}

@Composable
fun BookDetailsFormatAndStatus(
    modifier: Modifier = Modifier,
    bookFormat: BookFormat? = null,
    readingStatus: ReadingStatus? = null
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
    ) {

        bookFormat?.let {
            BookDetailsMetaCard(
                title = "Format",
                value = it.name,
                modifier = Modifier.weight(1f)
            )
        }

        readingStatus?.let {
            BookDetailsMetaCard(
                title = "Status",
                value = it.name,
                modifier = Modifier.weight(1f)
            )
        }

    }

}

@Composable
fun BookDetailsReadingProgress(
    readPages: Int,
    totalPages: Int?,
    modifier: Modifier = Modifier
) {

    val validTotalPages = totalPages?.takeIf { it > 0 }

    val progress = validTotalPages?.let {
        ((readPages.toFloat()) / it).coerceIn(0f, 1f)
    }

    val percent = progress?.let {
        (it * 100).roundToInt()
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.Start,
        modifier = modifier
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
        ) {

            Text(
                text = "Reading progress",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    lineHeight = 21.sp
                ),
                color = MaterialTheme.colorScheme.onBackground
            )

            percent?.let {
                Spacer(Modifier.weight(1f))

                Text(
                    text = "$it%",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
            }

        }

        progress?.let {
            BookNestLinearProgressIndicator(
                progress = { it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )
        }

        BookDetailsPagesRead(
            readPages = readPages,
            modifier = Modifier.fillMaxWidth(),
            totalPages = validTotalPages
        )
    }

}

@Composable
private fun BookYearAndPageInfo(
    bookYear: Int?,
    bookPages: Int?,
    modifier: Modifier = Modifier
) {

    val bookYearText = bookYear?.toString()
    val bookPagesText = bookPages
        ?.takeIf { it > 0 }
        ?.let {
            if (it == 1) {
                "$it page"
            } else {
                "$it pages"
            }
        }

    val metadata = listOfNotNull(
        bookYearText,
        bookPagesText
    ).joinToString(separator = " • ")

    Text(
        text = metadata,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier
    )
}

@Composable
private fun BookDetailsMembershipBadge(
    isInLibrary: Boolean,
    modifier: Modifier = Modifier
) {
    val containerColor = if (isInLibrary) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceContainer
    }

    val contentColor = if (isInLibrary) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Text(
        text = if (isInLibrary) {
            "In your library"
        } else {
            "From OpenLibrary"
        },
        style = MaterialTheme.typography.displaySmall,
        color = contentColor,
        modifier = modifier
            .background(
                color = containerColor,
                shape = RoundedCornerShape(14.dp)
            )
            .padding(horizontal = 10.dp, vertical = 8.dp)
    )
}

@Composable
fun BookDetailsMetaCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        modifier = modifier
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 9.dp, start = 14.dp, bottom = 16.dp, end = 14.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth()
            )

        }

    }

}

@Composable
fun BookDetailsBottomButton(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {

        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier.align(Alignment.CenterVertically)
        )

    }

}

@Composable
fun BookDetailsPagesRead(
    readPages: Int,
    modifier: Modifier = Modifier,
    totalPages: Int? = null
) {

    Text(
        text = if (totalPages != null) {
            "$readPages / $totalPages ${pageOrPages(totalPages)}"
        } else {
            "$readPages ${pageOrPages(readPages)} read"
        },
        modifier = modifier,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

}


private fun pageOrPages(pageCount: Int): String =
    if (pageCount == 1) "page" else "pages"
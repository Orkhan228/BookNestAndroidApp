package com.example.booknest.ui.screens

import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.ui.BookFormat
import com.example.booknest.ui.ButtonUiModel
import com.example.booknest.ui.DiscoverBookUiModel
import com.example.booknest.ui.DiscoverUiState
import com.example.booknest.ui.LibraryBookUiModel
import com.example.booknest.ui.ReadingStatus
import com.example.booknest.ui.components.BookCover
import com.example.booknest.ui.components.BookNestSearchBar
import com.example.booknest.ui.components.BookNestStateContent

@Composable
fun DiscoverScreen(
    modifier: Modifier = Modifier
) {

    val mockBooks = listOf(
        DiscoverBookUiModel(
            remoteId = "OL17930368W",
            title = "Atomic Habits",
            author = "James Clear",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780735211292-L.jpg",
            firstPublishYear = 2018,
            isInLibrary = false
        ),
        DiscoverBookUiModel(
            remoteId = "dassad",
            title = "Clean Code",
            author = "Robert C. Martin",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780132350884-L.jpg",
            firstPublishYear = 2008,
            isInLibrary = true
        ),
        DiscoverBookUiModel(
            remoteId = "dakjsdaiduqehd",
            title = "Deep Work",
            author = "Cal Newport",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781455586691-L.jpg",
            firstPublishYear = null,
            isInLibrary = false
        ),
        DiscoverBookUiModel(
            remoteId = "DAJHS3378",
            title = "The Pragmatic Programmer: Your Journey to Mastery",
            author = "Andrew Hunt, David Thomas",
            coverUrl = null,
            firstPublishYear = 1999,
            isInLibrary = true
        )
    )
    
    val searchbarState = rememberTextFieldState()

    var uiState by remember {
        mutableStateOf<DiscoverUiState>(DiscoverUiState.InitialEmpty)
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(top = 12.dp, start = 20.dp, end = 20.dp)
    ) {

        BookNestSearchBar(
            state = searchbarState,
            placeholder = "Find a book",
            onClearClick = { searchbarState.clearText() },
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Search powered by OpenLibrary",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )

        when (val state = uiState) {
            DiscoverUiState.InitialEmpty -> {
                DiscoverInitialEmptyState(modifier = Modifier.fillMaxSize())
            }
            DiscoverUiState.Loading -> {
                DiscoverLoadingState(modifier = Modifier.fillMaxSize())
            }
            DiscoverUiState.ResultEmpty -> {
                DiscoverNoResultsState(
                    onClearSearch = { searchbarState.clearText() },
                    modifier = Modifier.fillMaxSize()
                )
            }
            is DiscoverUiState.Error -> {
                DiscoverErrorState(
                    onTryAgainClick = { },
                    modifier = Modifier.fillMaxSize()
                )
            }
            is DiscoverUiState.Results -> {
                DiscoverResultSuccessState(
                    searchResults = state.books,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

    }

}

@Composable
fun DiscoverResultSuccessState(
    searchResults: List<DiscoverBookUiModel>,
    modifier: Modifier = Modifier
) {

    LazyColumn(
        contentPadding = PaddingValues(bottom = 56.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
    ) {

        item {
            DiscoverResultsHeader(
                resultsCount = searchResults.size,
                modifier = Modifier.padding(bottom = 2.dp)
            )
        }

        items(
            items = searchResults,
            key = { book -> book.remoteId }
        ) { book ->
            DiscoverBookResultCard(
                book = book,
                onBookClick = {},
                onAddToLibraryClick = {}
            )
        }
    }

}

@Composable
fun DiscoverInitialEmptyState(
    modifier: Modifier = Modifier
) {
    BookNestStateContent(
        iconRes = R.drawable.ic_discover_book,
        modifier = modifier,
        iconShape = CircleShape,
        titleText = "Discover your next book",
        descriptionText = "Search by tittle or author to discover new books and add them to your library."
    )
}

@Composable
fun DiscoverBookResultCard(
    book: DiscoverBookUiModel,
    onBookClick: (DiscoverBookUiModel) -> Unit,
    onAddToLibraryClick: (DiscoverBookUiModel) -> Unit,
    modifier: Modifier = Modifier
) {

    Card(
        onClick = { onBookClick(book) },
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {

        Row(
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(12.dp)
        ) {

            BookCover(
                title = book.title,
                coverUrl = book.coverUrl,
                modifier = Modifier.size(width = 76.dp, height = 116.dp)
            )

            Column(
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 116.dp)
            ) {

                Column(
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = book.author,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )

                    book.firstPublishYear?.let {
                        Text(
                            text = "First published: $it",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(Modifier.weight(1f))

                Spacer(Modifier.height(8.dp))

                TextButton(
                    onClick = { onAddToLibraryClick(book) },
                    enabled = !book.isInLibrary,
                    contentPadding = PaddingValues(horizontal = 14.dp),
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f),
                        disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = if(book.isInLibrary) {
                            "In library"
                        } else {
                            "Add to library"
                        },
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Medium
                        )
                    )
                }

            }

        }

    }
}

@Composable
fun DiscoverResultsHeader(
    resultsCount: Int,
    modifier: Modifier = Modifier,
) {

    Box(modifier = modifier) {


        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Books to discover",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = if (resultsCount > 1) {
                    "$resultsCount results"
                } else {
                    "$resultsCount result"
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        }

    }

}

@Composable
fun DiscoverNoResultsState(
    onClearSearch: () -> Unit,
    modifier: Modifier = Modifier
) {

    BookNestStateContent(
        iconRes = R.drawable.ic_search,
        titleText = "No books found",
        descriptionText = "Try a different title, author, or ISBN\nYour next great read is out there.",
        modifier = modifier,
        iconShape = CircleShape,
        primaryBtn = ButtonUiModel(
            text = "Clear search",
            clickHandler = onClearSearch
        ),
        btnTextStyle = MaterialTheme.typography.bodyMedium.copy(
            fontWeight = FontWeight.Medium
        )
    )

}


@Composable
fun DiscoverLoadingState(
    modifier: Modifier = Modifier
) {

    val progress = rememberShimmerProgress()

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
    ) {

        DiscoverLoadingHeader(modifier = Modifier.fillMaxWidth())

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            repeat(4) {
                DiscoverSkeletonCard(
                    progress = progress,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

    }
}

@Composable
fun DiscoverSkeletonCard(
    progress: State<Float>,
    modifier: Modifier = Modifier
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(18.dp)
            )
            .padding(12.dp)
    ) {

        SkeletonBlock(
            progress = progress,
            modifier = Modifier.size(width = 76.dp, height = 116.dp),
            shape = RoundedCornerShape(3.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.weight(1f)
        ) {

            SkeletonBlock(
                progress = progress,
                modifier = Modifier
                    .padding(top = 6.dp)
                    .fillMaxWidth(0.9f)
                    .height(13.dp)
            )

            SkeletonBlock(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(13.dp)
            )

            SkeletonBlock(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .height(10.dp)
            )

            SkeletonBlock(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth(0.35f)
                    .height(10.dp)
            )

            SkeletonBlock(
                progress = progress,
                modifier = Modifier.size(width = 116.dp, height = 28.dp),
                shape = RoundedCornerShape(14.dp)
            )

        }

    }

}

@Composable
fun DiscoverLoadingHeader(modifier: Modifier = Modifier) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = modifier
    ) {

        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            trackColor = Color.Transparent,
            strokeWidth = 2.dp,
            strokeCap = StrokeCap.Round,
            modifier = Modifier.size(14.dp)
        )

        Text(
            text = "Searching OpenLibrary...",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

    }

}

@Composable
fun SkeletonBlock(
    progress: State<Float>,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(5.dp)
) {

    val baseColor = MaterialTheme.colorScheme
        .onSurface.copy(alpha = 0.12f)

    val highlightColor = MaterialTheme.colorScheme
        .onSurface.copy(alpha = 0.04f)

    val colors = remember(baseColor, highlightColor) {
        listOf(baseColor, highlightColor, baseColor)
    }

    Box(
        modifier = modifier
            .clip(shape)
            .drawBehind {
                val gradientWidth = size.width * 0.6f
                val startX = -gradientWidth + (size.width + gradientWidth) * progress.value

                val brush = Brush.linearGradient(
                    colors = colors,
                    start = Offset(startX, 0f),
                    end = Offset(startX + gradientWidth, 0f)
                )

                drawRect(brush = brush)
            }
    )

}

@Composable
fun rememberShimmerProgress(): State<Float> =
    rememberInfiniteTransition(label = "SkeletonTransition").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "ShimmerProgress"
    )

@Composable
fun DiscoverErrorState(
    onTryAgainClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    BookNestStateContent(
        iconRes = R.drawable.ic_discover_no_wifi,
        titleText = "Couldn't load books",
        descriptionText = "Something went wrong while searching OpenLibrary. Please try again.",
        modifier = modifier,
        iconShape = CircleShape,
        primaryBtn = ButtonUiModel(
            text = "Try again",
            iconRes = R.drawable.ic_discover_retry,
            clickHandler = onTryAgainClick
        )
    )

}

@Preview
@Composable
fun DiscoverBookResultCardPreview() {
    DiscoverBookResultCard(
        book = DiscoverBookUiModel(
            remoteId = "OL17930368W",
            title = "Atomic Habits",
            author = "James Clear",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780",
            firstPublishYear = 2018,
            isInLibrary = false
        ),
        onBookClick = {},
        onAddToLibraryClick = {}
    )
}


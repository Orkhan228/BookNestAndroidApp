package com.example.booknest.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.maxLength
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.booknest.R
import com.example.booknest.ui.BookFormat
import com.example.booknest.ui.FormatFilter
import com.example.booknest.ui.LibraryBookUiModel
import com.example.booknest.ui.LibrarySortOption
import com.example.booknest.ui.ReadingStatus
import com.example.booknest.ui.StatusFilter
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun LibraryScreen(
    modifier: Modifier = Modifier
) {

    val scope = rememberCoroutineScope()

    var snapJob by remember {
        mutableStateOf<Job?>(null)
    }

    val mockBooks = listOf(
        LibraryBookUiModel(
            localId = 1L,
            remoteId = "OL17930368W",
            title = "Atomic Habits",
            author = "James Clear",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780735211292-L.jpg",
            format = BookFormat.Physical,
            readingStatus = ReadingStatus.Reading,
            progressPercent = 45,
            addedAt = 1732000000000L
        ),
        LibraryBookUiModel(
            localId = 2L,
            remoteId = null,
            title = "Clean Code",
            author = "Robert C. Martin",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9780132350884-L.jpg",
            format = BookFormat.Both,
            readingStatus = ReadingStatus.Finished,
            progressPercent = 100,
            addedAt = 1732100000000L
        ),
        LibraryBookUiModel(
            localId = 3L,
            remoteId = null,
            title = "Deep Work",
            author = "Cal Newport",
            coverUrl = "https://covers.openlibrary.org/b/isbn/9781455586691-L.jpg",
            format = BookFormat.Electronic,
            readingStatus = ReadingStatus.WantToRead,
            progressPercent = 0,
            addedAt = 1732200000000L
        ),
        LibraryBookUiModel(
            localId = 4L,
            remoteId = null,
            title = "The Pragmatic Programmer: Your Journey to Mastery",
            author = "Andrew Hunt, David Thomas",
            coverUrl = null,
            format = BookFormat.Physical,
            readingStatus = ReadingStatus.Reading,
            progressPercent = 72,
            addedAt = 1732300000000L
        )
    )


    val scrollTestBooks = remember {
        List(40) { index ->
            val mockBook = mockBooks[index % mockBooks.size]

            mockBook.copy(
                localId = index.toLong() + 1,
                title = mockBook.title + " " + index + 1
            )
        }
    }

    var headerHeightPx by remember {
        mutableIntStateOf(0)
    }

    var hiddenHeightPx by remember {
        mutableFloatStateOf(0f)
    }

    val density = LocalDensity.current
    val visibleHeightDp = with(density) {
        (headerHeightPx - hiddenHeightPx)
            .coerceAtLeast(0f)
            .toDp()
    }

    val flingThresholdPx = with(density) {
        900.dp.toPx()
    }

    val nestedScrollConnection = remember {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {

                if (source != NestedScrollSource.UserInput ||
                    headerHeightPx == 0) {
                    return Offset.Zero
                }

                snapJob?.cancel()

                val prevHidden = hiddenHeightPx

                hiddenHeightPx = (hiddenHeightPx - available.y).coerceIn(0f, headerHeightPx.toFloat())

                val consumedY = prevHidden - hiddenHeightPx

                return Offset(0f, consumedY)
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                val fullHeight = headerHeightPx.toFloat()

                if (headerHeightPx <= 0f) {
                    return Velocity.Zero
                }

                val hiddenFraction = hiddenHeightPx / fullHeight

                val targetHidden = when {
                    available.y < -flingThresholdPx -> fullHeight
                    available.y > flingThresholdPx -> 0f
                    hiddenFraction >= 0.5f -> fullHeight
                    else -> 0f
                }

                snapJob?.cancel()

                snapJob = scope.launch {
                    val animation = Animatable(hiddenHeightPx)
                    animation.animateTo(
                        targetValue = targetHidden,
                        animationSpec = tween(
                            durationMillis = 220,
                            easing = FastOutSlowInEasing
                        )
                    ) {
                        hiddenHeightPx = value.coerceIn(
                            0f,
                            headerHeightPx.toFloat()
                        )
                    }
                }

                return Velocity.Zero
            }

        }
    }

    var selectedStatusFilterState by rememberSaveable {
        mutableStateOf(StatusFilter.All)
    }

    var selectedFormatFilter by rememberSaveable {
        mutableStateOf(FormatFilter.AllFormats)
    }

    var librarySortOption by rememberSaveable {
        mutableStateOf(LibrarySortOption.RecentlyAdded)
    }
    
    val searchBarState = rememberTextFieldState()

    val gridState = rememberLazyGridState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 12.dp, start = 20.dp, end = 20.dp)
            .nestedScroll(nestedScrollConnection)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (headerHeightPx > 0) {
                        Modifier.height(visibleHeightDp)
                    } else {
                        Modifier
                    }
                )
                .clipToBounds()
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(
                        unbounded = true,
                        align = Alignment.Top
                    )
                    .onSizeChanged { size ->
                        if (headerHeightPx != size.height) {
                            headerHeightPx = size.height
                            hiddenHeightPx = hiddenHeightPx.coerceIn(
                                0f,
                                size.height.toFloat()
                            )
                        }
                    }
                    .offset {
                        IntOffset(
                            x = 0,
                            y = -hiddenHeightPx.roundToInt()
                        )
                    }
            ) {
                BookNestSearchBar(
                    state = searchBarState,
                    placeholder = "Search your library",
                    onClearClick = { searchBarState.clearText() },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(4.dp))

                StatusFilters(
                    selectedFilter = selectedStatusFilterState,
                    onFilterSelectedClick = { filter -> selectedStatusFilterState = filter },
                    modifier = Modifier.fillMaxWidth()
                )

                FormatFilters(
                    selectedFilter = selectedFormatFilter,
                    onFilterSelectedClick = { filter -> selectedFormatFilter = filter },
                    modifier = Modifier.fillMaxWidth()
                )

                LibraryCollectionHeader(
                    bookCount = mockBooks.size,
                    selectedSort = librarySortOption,
                    onSortSelected = { sortOption ->  librarySortOption = sortOption },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))
            }
        }


        LibraryBooksGrid(
            gridState = gridState,
            books = scrollTestBooks,
            onBookClick = {},
            modifier = Modifier.weight(1f)
        )
    }

}


@Composable
fun BookNestSearchBar(
    state: TextFieldState,
    placeholder: String,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        state = state,
        lineLimits = TextFieldLineLimits.SingleLine,
        inputTransformation = InputTransformation.maxLength(200),
        shape = RoundedCornerShape(28.dp),
        placeholder = {
            Text(
                text = placeholder
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                modifier = Modifier
                    .padding(start = 16.dp, end = 8.dp)
                    .size(28.dp)
            )
        },
        trailingIcon = {
            if (state.text.isNotEmpty()) {
                IconButton(
                    onClick = onClearClick
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear search"
                    )
                }
            }
        },
        colors = TextFieldDefaults.colors(
            unfocusedIndicatorColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = Color.Transparent,
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = modifier
    )
}

@Composable
fun StatusFilters(
    selectedFilter: StatusFilter,
    onFilterSelectedClick: (StatusFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = modifier.horizontalScroll(state = scrollState)
    ) {
        StatusFilter.entries.forEach { filter ->
            BookNestFilterChips(
                isSelected = selectedFilter == filter,
                onSelectedClick = { onFilterSelectedClick(filter) },
                label = filter.label
            )
        }
    }
}

@Composable
fun FormatFilters(
    selectedFilter: FormatFilter,
    onFilterSelectedClick: (FormatFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = modifier.horizontalScroll(state = scrollState)
    ) {
        FormatFilter.entries.forEach { filter ->
            BookNestFilterChips(
                isSelected = selectedFilter == filter,
                onSelectedClick = { onFilterSelectedClick(filter) },
                label = filter.label
            )
        }
    }

}

@Composable
fun LibraryCollectionHeader(
    bookCount: Int,
    selectedSort: LibrarySortOption,
    onSortSelected: (LibrarySortOption) -> Unit,
    modifier: Modifier = Modifier
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {

        Text(
            text = if (bookCount == 1) {
                "$bookCount book"
            } else {
                "$bookCount books"
            },
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.weight(1f))

        Box {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(percent = 50))
                    .clickable(
                        role = Role.Button,
                        onClick = { expanded = true }
                    )
                    .padding(vertical = 8.dp, horizontal = 12.dp)
            )
             {

                Text(
                    text = selectedSort.label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(12.dp)
                )

            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                LibrarySortOption.entries.forEach { sortOption ->
                    DropdownMenuItem(
                        text = {
                            Text(sortOption.label)
                        },
                        onClick = {
                            onSortSelected(sortOption)
                            expanded = false
                        }
                    )
                }
            }

        }

    }
}

@Composable
fun LibraryBooksGrid(
    gridState: LazyGridState,
    books: List<LibraryBookUiModel>,
    onBookClick: (LibraryBookUiModel) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        state = gridState,
        contentPadding = PaddingValues(bottom = 88.dp),
        modifier = modifier
    ) {

        items(
            items = books,
            key = { book -> book.localId }
        ) { book ->
            BookCard(
                bookModel = book,
                onBookClick = onBookClick
            )
        }
    }

}

@Composable
fun LibraryEmptyState(
    addBookClick: () -> Unit,
    discoverClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(24.dp)
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_library_nav),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
        }

        Text(
            text = "Your shelf is a fresh start.",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Add your first book manually, or find your next read in Discover.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = addBookClick,
            contentPadding = PaddingValues(horizontal = 22.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(
                text = "Add your first book",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Button(
            onClick = discoverClick,
            contentPadding = PaddingValues(horizontal = 22.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = "Discover books",
                style = MaterialTheme.typography.bodyMedium
            )
        }

    }

}

@Composable
fun BookNestFilterChips(
    isSelected: Boolean,
    onSelectedClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
) {
    FilterChip(
        selected = isSelected,
        onClick = onSelectedClick,
        label = {
            Text(label)
        },
        shape = RoundedCornerShape(8.dp),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = modifier
    )
}

@Composable
fun BookCard(
    bookModel: LibraryBookUiModel,
    onBookClick: (LibraryBookUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onBookClick(bookModel) },
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        modifier = modifier
    ) {

        BookCover(
            title = bookModel.title,
            coverUrl = bookModel.coverUrl,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(5.dp))

        BookTitle(
            title = bookModel.title,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(5.dp))

        LinearProgressIndicator(
            progress = { (bookModel.progressPercent / 100f).coerceIn(0f, 1f) },
            drawStopIndicator = {},
            gapSize = (-4).dp,
            strokeCap = StrokeCap.Round,
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceContainer
        )

        Spacer(Modifier.height(5.dp))

        BookTypeProgress(
            bookType = bookModel.format.toDisplayName(),
            progress = bookModel.progressPercent,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 4.dp, end = 4.dp, bottom = 3.dp)
        )
    }
}

@Composable
fun BookTitle(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier
    )
}


@Composable
fun BookCover(
    title: String,
    coverUrl: String?,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(2f / 3f)
            .clip(RoundedCornerShape(5.dp))
            .background(MaterialTheme.colorScheme.surfaceContainer) ,
        contentAlignment = Alignment.Center
    ) {

        if (!coverUrl.isNullOrBlank()) {
            AsyncImage(
                model = coverUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
            )
        } else {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(12.dp)
            )
        }
    }

}

@Composable
fun BookTypeProgress(
    bookType: String,
    progress: Int,
    modifier: Modifier = Modifier
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Text(
            text = bookType,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "$progress%",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

fun BookFormat.toDisplayName(): String =
    when (this) {
        BookFormat.Physical -> "Paper"
        BookFormat.Electronic -> "E-book"
        BookFormat.Both -> "Paper + E-book"
    }




@Preview
@Composable
fun Nodafaf() {
    BookNestSearchBar(rememberTextFieldState(), "Search your library", {})
}
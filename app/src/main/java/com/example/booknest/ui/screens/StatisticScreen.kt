package com.example.booknest.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.ui.ButtonUiModel
import com.example.booknest.ui.StackedBarSegment
import com.example.booknest.ui.StatisticsStatusItem
import com.example.booknest.ui.StatisticsUiModel
import com.example.booknest.ui.StatisticsUiState
import com.example.booknest.ui.components.BookNestStackedBar
import com.example.booknest.ui.components.BookNestStateContent
import com.example.booknest.ui.theme.BookNestTheme
import com.example.booknest.ui.theme.LocalBookNestStatusColors
import com.example.booknest.ui.theme.LoraFontFamily
import kotlin.math.roundToInt

@Composable
fun StatisticsScreen(
    state: StatisticsUiState,
    onGoToLibraryClick: () -> Unit,
    onTryAgainClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    when (state) {
        StatisticsUiState.Loading -> StatisticsLoadingState()
        StatisticsUiState.Empty -> StatisticsEmptyState(onGoToLibraryClick = onGoToLibraryClick)
        StatisticsUiState.Error -> StatisticsErrorState(onTryAgainClick = onTryAgainClick)
        is StatisticsUiState.Success -> {
            StatisticsSuccessState(
                statistics = state.statistics,
                modifier = modifier
            )
        }
    }

}

@Composable
fun StatisticsSuccessState(
    statistics: StatisticsUiModel,
    modifier: Modifier = Modifier
) {

    val statusColors = BookNestTheme.statusColors

    val items = listOf(
        StatisticsStatusItem(
            title = "Finished",
            count = statistics.finishedCount,
            color = statusColors.finished
        ),
        StatisticsStatusItem(
            title = "Reading",
            count = statistics.readingCount,
            color = statusColors.reading
        ),
        StatisticsStatusItem(
            title = "Want to read",
            count = statistics.wantToReadCount,
            color = statusColors.wantToRead
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)

    ) {

        StatisticsHeader(
            totalBooks = statistics.totalBooks
        )

        StatisticsOverview(
            finishedCount = statistics.finishedCount,
            readingCount = statistics.readingCount
        )

        StatisticsStatusChart(items = items)

        StatisticsReadingMomentum(
            readingCount = statistics.readingCount,
            averageReadingProgress = statistics.averageReadingProgress
        )

    }

}

@Composable
fun StatisticsEmptyState(
    onGoToLibraryClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    BookNestStateContent(
        iconRes = R.drawable.ic_statistics_empty,
        titleText = "No statistics yet",
        descriptionText = "Add books to your library to start tracking your reading journey.",
        modifier = modifier.fillMaxSize(),
        primaryBtn = ButtonUiModel(
            text = "Go to library",
            clickHandler = onGoToLibraryClick
        )
    )
    
}

@Composable
fun StatisticsErrorState(
    onTryAgainClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    BookNestStateContent(
        iconRes = R.drawable.ic_attention_square,
        titleText = "Couldn't load statistics",
        descriptionText = "Something went wrong while loading your statistics. Please try again.",
        modifier = modifier.fillMaxSize(),
        primaryBtn = ButtonUiModel(
            text = "Try again",
            clickHandler = onTryAgainClick
        )
    )

}

@Composable
fun StatisticsLoadingState(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary
        )
    }
}



@Composable
fun StatisticsHeader(
    totalBooks: Int,
    modifier: Modifier = Modifier
) {

    val bookCountSuffix =
        if (totalBooks == 1) "book"
        else "books"

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.Start
    ) {

        Text(
            text = "Your shelf, at a glance.",
            style = MaterialTheme.typography.headlineSmall
        )

        // \u00B7 · Unicode-escape: способ записать символ в строке не самим символом, а его кодом.
        Text(
            text = "All time \u00B7 $totalBooks $bookCountSuffix in your library",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

    }

}

@Composable
fun StatisticsOverview(
    finishedCount: Int,
    readingCount: Int,
    modifier: Modifier = Modifier
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.fillMaxWidth()
    ) {

        StatisticsMetricCard(
            title = "Books finished",
            value = finishedCount,
            modifier = Modifier.weight(1f)
        )

        StatisticsMetricCard(
            title = "In progress",
            value = readingCount,
            modifier = Modifier.weight(1f)
        )

    }

}

@Composable
fun StatisticsStatusChart(
    items: List<StatisticsStatusItem>,
    modifier: Modifier = Modifier
) {

    val countSum = items.sumOf { it.count }.toFloat()

    if (countSum == 0f) return

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = "Collection by status",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "A place for every chapter.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        BookNestStackedBar(
            segments = items.map { item ->
                StackedBarSegment(
                    value = item.count,
                    color = item.color
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(18.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            items.forEach { item ->
                StatisticsStatusLegendItem(
                    color = item.color,
                    title = item.title,
                    count = item.count,
                    fraction = item.count / countSum,
                )
            }

        }

    }

}

@Composable
fun StatisticsReadingMomentum(
    readingCount: Int,
    averageReadingProgress: Float?,
    modifier: Modifier = Modifier
) {

    require(readingCount >= 0) { "Reading count cannot be negative" }

    val progressPercent = averageReadingProgress?.let {
        (it * 100).roundToInt()
    }

    val titleText = when (readingCount) {
        0 -> {
            "No books in progress."
        }
        1 -> {
            "One story in progress."
        }
        else -> {
            "$readingCount stories in progress."
        }
    }

    val motivationalText = "A few pages today can make a big difference."

    val descText = when {
        readingCount == 0 -> {
            "Start reading a book to track your progress here."
        }
        readingCount == 1 && averageReadingProgress != null -> {
            "You're $progressPercent% through your current read. $motivationalText"
        }
        averageReadingProgress == null -> {
            "Add page count and reading progress to track your journey."
        }
        else -> {
            "You're $progressPercent% through your current reads. $motivationalText"
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)

    ) {

        Text(
            text = titleText,
            style = MaterialTheme.typography.titleMedium.copy(
                fontFamily = LoraFontFamily
            )
        )

        Text(
            text = descText,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

    }

}

@Composable
fun StatisticsMetricCard(
    title: String,
    value: Int,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .heightIn(
                min = 96.dp
            )
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(
                vertical = 14.dp,
                horizontal = 16.dp
            ),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        Text(
            text = value.toString(),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = title,
            style =  MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )

    }

}


@Composable
fun StatisticsStatusLegendItem(
    color: Color,
    title: String,
    count: Int,
    fraction: Float,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(10.dp)
                .background(
                    color = color,
                    shape = CircleShape
                )
        )

        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = count.toString(),
            style = MaterialTheme.typography.bodyLarge.copy(
                lineHeight = 21.sp,
                letterSpacing = 0.sp,
                fontWeight = FontWeight.Medium
            )
        )

        Text(
            text = "${(fraction * 100).roundToInt()}%",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.End,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.widthIn(40.dp)
        )

    }

}



@Composable
@Preview
fun StatisticsPreview() {
    BookNestTheme {
        StatisticsStatusLegendItem(
            color = MaterialTheme.colorScheme.background,
            title = "Finished",
            count = 12,
            fraction = 0.64f,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
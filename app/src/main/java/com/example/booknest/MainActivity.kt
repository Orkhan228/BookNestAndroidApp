package com.example.booknest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.booknest.ui.BookDetailsUiModel
import com.example.booknest.ui.BookEditorData
import com.example.booknest.ui.BookEditorMode
import com.example.booknest.ui.BookFormat
import com.example.booknest.ui.BookInfoUiModel
import com.example.booknest.ui.BookReadingInfoUiModel
import com.example.booknest.ui.DetailsScreenUiState
import com.example.booknest.ui.FormatFilter
import com.example.booknest.ui.LibrarySortOption
import com.example.booknest.ui.ReadingStatus
import com.example.booknest.ui.StatisticsUiModel
import com.example.booknest.ui.StatisticsUiState
import com.example.booknest.ui.StatusFilter
import com.example.booknest.ui.Tab
import com.example.booknest.ui.screens.BookDetailsScreen
import com.example.booknest.ui.screens.BookEditorScreen
import com.example.booknest.ui.screens.DiscoverScreen
import com.example.booknest.ui.screens.LibraryScreen
import com.example.booknest.ui.screens.StatisticsScreen
import com.example.booknest.ui.screens.StatusFilters
import com.example.booknest.ui.theme.BookNestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BookNestApp()
        }
    }
}

@Composable
fun BookNestApp() {

    var selectedTab by rememberSaveable {
        mutableStateOf(Tab.Library)
    }

    var selectedStatusFilter by rememberSaveable {
        mutableStateOf(StatusFilter.All)
    }
    var selectedFormatFilter by rememberSaveable {
        mutableStateOf(FormatFilter.AllFormats)
    }


    var selectedSortOption by rememberSaveable {
        mutableStateOf(LibrarySortOption.RecentlyAdded)
    }

    val textFieldState = rememberTextFieldState()

    BookNestTheme {
        Scaffold(
            topBar = {
                BookNestTopAppBar(
                    title = "My Library",
                    onBackClick = null,
                    onModeClick = {},
                    modifier = Modifier.padding(top = 8.dp, start = 4.dp, end = 8.dp)
                )
            },
            bottomBar = {
                BottomNavigationBar(
                    selectedTab = selectedTab,
                    onNavigationItemClick = { newTab ->
                        selectedTab = newTab
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {}
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_plus_fab),
                        contentDescription = "Add book"
                    )

                }
            },
            modifier = Modifier.fillMaxSize()
        )
        { innerPadding ->
//            LibraryScreen(modifier = Modifier
//                .padding(innerPadding)
//                .consumeWindowInsets(innerPadding))

//            DiscoverScreen(modifier = Modifier.padding(innerPadding))

//            BookDetailsScreen(
//                state = DetailsScreenUiState.Success(
//                    bookDetails = BookDetailsUiModel.InLibrary(
//                        bookInfo = BookInfoUiModel(
//                            title = "Atomic Habits",
//                            author = "James Clear",
//                            description = "salam",
//                            coverUrl = "https://covers.openlibrary.org/b/isbn/9780735211292-L.jpg",
//                        ),
//                        localId = 1,
//                        remoteId = "OL17930368W",
//                        readingInfo = BookReadingInfoUiModel(
//                            status = ReadingStatus.Reading,
//                            format = BookFormat.Physical,
//                            readPages = null
//                        )
//                    )
//                ),
//                onAddToLibraryClick = {},
//                onEditClick = {},
//                onBackClick = {},
//                onTryAgainClick = {},
//                modifier = Modifier.padding(innerPadding)
//            )

//            BookEditorScreen(
//                mode = BookEditorMode.Create,
//                onSaveClicked = {},
//                onBackClicked = {},
//                onCoverPickClicked = {},
//                modifier = Modifier.padding(innerPadding)
//            )

            StatisticsScreen(
                state = StatisticsUiState.Success(
                    StatisticsUiModel(
                        finishedCount = 2,
                        readingCount = 2,
                        wantToReadCount = 2,
                        averageReadingProgress = null
                    )
                ),
                onGoToLibraryClick = {},
                onTryAgainClick = {},
                modifier = Modifier.padding(innerPadding)
            )
        }
    }

}

@Composable
fun BottomNavigationBar(
    selectedTab: Tab,
    onNavigationItemClick: (Tab) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        modifier = modifier
    ) {
        Tab.entries.forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onNavigationItemClick(tab) },
                icon = {
                    Icon(
                        painterResource(tab.resId),
                        contentDescription = null
                    )
                },
                label = {
                    Text(tab.title)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookNestTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    onModeClick: (() -> Unit)? = null
) {

    TopAppBar(
        title = {
            Text(title, style = MaterialTheme.typography.headlineMedium)
        },
        navigationIcon = {
            if (onBackClick != null) {
                IconButton(
                    onClick = onBackClick
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Back"
                    )
                }
            }
        },
        actions =  {
            if (onModeClick != null) {
                IconButton(
                    onClick = onModeClick
                ) {
                    Icon(
                        painterResource(R.drawable.ic_light_mode_top_bar),
                        contentDescription = "Light mode",
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground
        ),
        modifier = modifier
    )
}




@Preview(showBackground = true)
@Composable
fun BottomNavBarPreview() {
    BookNestTheme {
        BottomNavigationBar(
            Tab.Library,
            onNavigationItemClick = {},
        )
    }
}
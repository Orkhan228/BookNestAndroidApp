package com.example.booknest.ui

import com.example.booknest.R

enum class Tab(val title: String, val resId: Int) {
    Library(title = "Library", resId = R.drawable.ic_library_nav),
    Discover(title = "Discover", resId = R.drawable.ic_discover_nav_2),
    Stat(title = "Statistics", resId = R.drawable.ic_stats_nav)
}
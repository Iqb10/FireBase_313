package com.iqb.prak8_313

data class Book(
    var id: String? = null,
    var title: String? = null,
    var desc: String? = null,
    var releaseDate: String? = null,
    var isChecked: Boolean = false
)
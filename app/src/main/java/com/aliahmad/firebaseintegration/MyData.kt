package com.aliahmad.firebaseintegration

data class MyData(
    val name: String,
    val age: String,
    val city: String
) {
    constructor() : this("", "", "")
}

package com.example.androidworkmanager.models


data class Report(
    val id: Int,
    val remoteId: String?,
    val galleries: List<Gallery>
)

private fun fakeId():Int{
    return (0..1000).random()
}

fun fakeReport() = Report(
    id = fakeId(),
    galleries = (0..5).map { fakeGallery() }.toList(),
    remoteId = null,)


data class Gallery(
    val id: Int,
    val remoteId: String?,
)

fun fakeGallery() = Gallery(
    id = fakeId(),
    remoteId = null
)
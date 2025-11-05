package br.com.luizcarlos.ludoon.ui.models

data class Feed(
    val userNickName: String,
    val localName: String,
    val userAvatar: String,
    val imageUrl: String,
    val description: String,
    val postedAgo: String
)
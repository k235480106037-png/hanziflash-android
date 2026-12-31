package com.k235480106037.hanziflash.model

data class VocabItem(
    val id: String,
    val hanzi: String,
    val pinyin: String,
    val meaning: String,
    val exampleHanzi: String = "",
    val examplePinyin: String = "",
    val exampleMeaning: String = "",
    val category: String = "Đời sống",
    val isLearned: Boolean = false
)
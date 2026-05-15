package com.prathamchikitse.model

data class Emergency(
    val id: Int,
    val nameEnglish: String,
    val nameKannada: String,
    val icon: String,
    val color: Int,
    val steps: List<FirstAidStep>,
    val dosEnglish: List<String>,
    val dosKannada: List<String>,
    val dontsEnglish: List<String>,
    val dontsKannada: List<String>
)

data class FirstAidStep(
    val titleEnglish: String,
    val titleKannada: String,
    val bodyEnglish: String,
    val bodyKannada: String
)

data class Hospital(
    val name: String,
    val address: String,
    val phone: String,
    val distanceHint: String
)

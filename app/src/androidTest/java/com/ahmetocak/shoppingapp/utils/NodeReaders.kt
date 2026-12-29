package com.ahmetocak.shoppingapp.utils

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionCollection

fun SemanticsNodeInteraction.readText(): String {
    val texts = fetchSemanticsNode().config.getOrNull(SemanticsProperties.Text) ?: emptyList()
    return texts.joinToString(" ") { it.text }.trim()
}

fun SemanticsNodeInteraction.readPrice(): Double =
    readText().removePrefix("$").replace(',', '.').toDouble()

fun SemanticsNodeInteractionCollection.readTexts(): List<String> =
    fetchSemanticsNodes().indices.map { get(it).readText() }

fun formatPrice(value: Double): String = "$${String.format("%.2f", value)}"

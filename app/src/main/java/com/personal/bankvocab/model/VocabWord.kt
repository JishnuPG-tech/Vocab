package com.personal.bankvocab.model

import android.content.Context
import org.json.JSONArray

data class VocabWord(
    val word: String,
    val pos: String,
    val ipa: String,
    val meaning: String,
    val synonyms: String,
    val antonyms: String,
    val example: String,
    val level: String,
    val letter: String
)

object VocabRepository {
    fun load(context: Context): List<VocabWord> {
        val json = context.assets.open("bank_vocab.json").bufferedReader().use { it.readText() }
        val arr = JSONArray(json)
        val list = ArrayList<VocabWord>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            list.add(
                VocabWord(
                    word = o.getString("word"),
                    pos = o.getString("pos"),
                    ipa = o.getString("ipa"),
                    meaning = o.getString("meaning"),
                    synonyms = o.getString("synonyms"),
                    antonyms = o.getString("antonyms"),
                    example = o.getString("example"),
                    level = o.getString("level"),
                    letter = o.getString("letter")
                )
            )
        }
        return list
    }
}

package com.example.unscramble

import com.example.unscramble.data.allWords

fun getUnscrambledWord(scrambledWord: String): String {
    return allWords.first {
        it.length == scrambledWord.length &&
                it.toList().sorted() == scrambledWord.toList().sorted()
    }
}
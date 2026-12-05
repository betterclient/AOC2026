package dev.betterclient

import java.io.File

fun main() {
    println(File("inputs/day4.txt").readLines().joinToString(";"))
}
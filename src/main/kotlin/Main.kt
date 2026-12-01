package dev.betterclient

import java.io.File

fun main() {
    println(File("inputs/day1.txt").readLines().joinToString(";"))
}
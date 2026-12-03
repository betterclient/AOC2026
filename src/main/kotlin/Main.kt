package dev.betterclient

import java.io.File

fun main() {
    println(File("inputs/day3.txt").readLines().joinToString(";"))
}
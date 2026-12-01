package dev.betterclient

import java.io.File

object Day1 {
    @JvmStatic
    fun main(array: Array<String>) {
        val input = File("inputs/day1.txt").readLines()
        println("Day 1!")
        val counts = mutableMapOf<Int, Int>()
        input.forEach {
            counts[it.toInt()] = (counts[it.toInt()]?: 0) + 1
        }
        val sort = counts.entries.sortedWith { left, right -> left.value.compareTo(right.value) }
        println(
            sort.takeLast(3)
                .map { it.key }.reduce { acc, i -> acc * i }
        )
        println("part 2")
        println(
            sort.take(3)
                .map { it.key }.reduce { acc, i -> acc * i }
        )
    }
}
import scala.io.Source

@main def runAdventOfCode(days: String*): Unit = {
  val daysToRun = if (days.isEmpty) (1 to 12) else days.map(_.toInt)

  daysToRun.foreach { day =>
    println(s"=== Day $day ===")
    val input = readInput(day)
    runDay(day, input)
    println()
  }
}

def readInput(day: Int): String = {
  val filename = f"day$day%02d.txt"
  val source = Source.fromResource(filename)
  try source.mkString finally source.close()
}

def runDay(day: Int, input: String): Unit = {
  val (part1, part2) = day match {
    case 1 => (aoc.Day01.part1(input), aoc.Day01.part2(input))
    case 2 => (aoc.Day02.part1(input), aoc.Day02.part2(input))
    case 3 => (aoc.Day03.part1(input), aoc.Day03.part2(input))
    case 4 => (aoc.Day04.part1(input), aoc.Day04.part2(input))
    case 5 => (aoc.Day05.part1(input), aoc.Day05.part2(input))
    case 6 => (aoc.Day06.part1(input), aoc.Day06.part2(input))
    case 7 => (aoc.Day07.part1(input), aoc.Day07.part2(input))
    case 8 => (aoc.Day08.part1(input), aoc.Day08.part2(input))
    case 9 => (aoc.Day09.part1(input), aoc.Day09.part2(input))
    case 10 => (aoc.Day10.part1(input), aoc.Day10.part2(input))
    case 11 => (aoc.Day11.part1(input), aoc.Day11.part2(input))
    case 12 => (aoc.Day12.part1(input), aoc.Day12.part2(input))
    case _ => ("Not implemented", "Not implemented")
  }
  println(s"Part 1: $part1")
  println(s"Part 2: $part2")
}

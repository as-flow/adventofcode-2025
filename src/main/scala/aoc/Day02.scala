package aoc

object Day02 {
  def part1(input: String): String = {
    /* 
    for each range, go through all possible invalid IDs, check if it is between the range, increment if so
     */

    val ranges = input.split(',').toList

    def sumValid(start: Long, end: Long): Long = {
      val invalidSingles = (1 to 9).toList ++ (10 to 99).toList ++ (100 to 999).toList ++ (1000 to 9999).toList ++ (10000 to 99999).toList
      val invalidIds = invalidSingles.map((n: Int) => (n.toString + n.toString).toLong)
      // for each valid (between start and end), sum it
      invalidIds.filter((p: Long) => p >= start && p <= end).sum
    }

    def solve(ranges: List[String]): Long = {
      ranges match {
        case head :: tail =>
          val tokens = head.split('-')
          val start = tokens(0).toLong
          val end = tokens(1).toLong
          sumValid(start, end) + solve(tail)
        case Nil =>
          0
      }
    }

    solve(ranges).toString
  }

  def part2(input: String): String = {
    /* 
    
     */

    val ranges = input.split(',').toList

    def sumValid(start: Long, end: Long): Long = {
      val invalidSingles = (1 to 9).toList ++ (10 to 99).toList ++ (100 to 999).toList ++ (1000 to 9999).toList ++ (10000 to 99999).toList
      val invalidStrings = (2 to 10).map((m: Int) => invalidSingles.map((n: Int) => (n.toString * m))).flatten
      val invalidIds = invalidStrings.distinct.filter(_.length() <= 10).map(_.toLong)
      val filteredIds = invalidIds.filter((p: Long) => p >= start && p <= end)
      filteredIds.sum
    }

    def solve(ranges: List[String]): Long = {
      ranges match {
        case head :: tail =>
          val tokens = head.split('-')
          val start = tokens(0).toLong
          val end = tokens(1).toLong
          sumValid(start, end) + solve(tail)
        case Nil =>
          0
      }
    }

    solve(ranges).toString
  }
}

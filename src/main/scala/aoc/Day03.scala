package aoc

object Day03 {
  def part1(input: String): String = {
    // find largest number from [:-1]
    // From [:-1] pick the first instance of the largest number
    // from [i_1:] pick the largest number
    // do for each line and sum

    def solve(input: List[String]): Int = {
      input match {
        case head :: tail => 
          val tenths = head.dropRight(1).zipWithIndex.map((c: Char, n: Int) => (-(c.asDigit), n)).sorted.toList(0)(0) * -1
          val i = head.indexOf(tenths.toString)
          val units = head.substring(i+1).map(_.asDigit).max
          tenths * 10 + units + solve(tail)
        case Nil =>
          0
      }
    }

    solve(input.split("\\n").toList).toString    
  }

  def part2(input: String): String = {
    // TODO: Implement part 2
    "Not implemented"
  }
}

package aoc

def moduloPythonStyle(dividend: Int, divisor: Int): Int = {
  val remainder = dividend % divisor
  if (remainder < 0) {
    remainder + divisor
  } else {
    remainder
  }
}

object Day01 {
  def part1(input: String): String = {
    def rotationToPos(rotation: String): Int = {
      val c = rotation.charAt(0)
      val value = rotation.substring(1).toInt
      if (c == 'L') {
        -value
      } else {
        value
      }
    }

    def solve(input: List[String], pos: Int): Int = {
      input match {
        case head :: tail => 
          val rotation = rotationToPos(head)
          val newPos = (pos + rotation) % 100
          val valid = if (newPos == 0) 1 else 0
          valid + solve(tail, newPos)
        case Nil =>
          0
      }
    }

    solve(input.split("\\n").toList, 50).toString
  }

  def part2(input: String): String = {
    def rotationToPos(rotation: String): Int = {
      val c = rotation.charAt(0)
      val value = rotation.substring(1).toInt
      if (c == 'L') {
        -value
      } else {
        value
      }
    }

    def solve(input: List[String], pos: Int): Int = {
      input match {
        // Rotate right: <=99=+0, >99=+x/100
        // Rotate left starting 0:  <0=+x//100.abs
        // Rotate left starting >0: 0=+1, >0=+0, <0=+x//100.abs
        case head :: tail => 
          val rotation = rotationToPos(head)
          val newPosRaw = pos + rotation
          val newPos = moduloPythonStyle(newPosRaw, 100)

          if (rotation > 0) {
            // rotate right
            if (newPosRaw <= 99) {
              return solve(tail, newPos)
            } else {
              return newPosRaw / 100 + solve(tail, newPos)
            }
          } else {
            // rotate left
            if (pos == 0) {
              // starting at 0
              // return Math.floor(newPosRaw.toDouble / 100.0).toInt.abs + 1 + solve(tail, newPos)
              return (newPosRaw / 100).abs + solve(tail, newPos)
            } else {
              // starting at >0
              if (newPosRaw == 0) {
                return 1 + solve(tail, newPos)
              } else if (newPosRaw > 0) {
                return solve(tail, newPos)
              } else {
                return (newPosRaw / 100).abs + 1 + solve(tail, newPos)
              }
            }
          }
        case Nil =>
          0
      }
    }

    solve(input.split("\\n").toList, 50).toString
  }
}

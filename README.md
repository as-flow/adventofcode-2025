# Advent of Code 2025 Solutions

Scala 3 project for solving Advent of Code days 1-12.

## Project Structure

```
src/main/
├── scala/
│   ├── Main.scala          # Runner that executes solutions
│   └── aoc/
│       ├── Day01.scala     # Day 1 solution
│       ├── Day02.scala     # Day 2 solution
│       └── ...             # Days 3-12
└── resources/
    ├── day01.txt           # Day 1 puzzle input
    ├── day02.txt           # Day 2 puzzle input
    └── ...                 # Days 3-12 inputs
```

## How to Use

### 1. Add Puzzle Input
Copy your puzzle input from Advent of Code into the corresponding file in `src/main/resources/`:
```bash
# Example: Add day 1 input
cat your_input.txt > src/main/resources/day01.txt
```

### 2. Implement Solutions
Edit the day files in `src/main/scala/aoc/` to implement the `part1` and `part2` methods:
```scala
package aoc

object Day01 {
  def part1(input: String): String = {
    // Your solution here
    "result"
  }

  def part2(input: String): String = {
    // Your solution here
    "result"
  }
}
```

### 3. Run Solutions

**Run all days (1-12):**
```bash
sbt run
```

**Run specific days:**
```bash
sbt "run 1"        # Run only day 1
sbt "run 1 5 9"    # Run days 1, 5, and 9
```

### 4. Other Commands

```bash
sbt compile        # Compile the project
sbt console        # Start Scala 3 REPL
sbt test           # Run tests
```

## Output Format

Each day's output will be displayed as:
```
=== Day 1 ===
Part 1: <result>
Part 2: <result>

=== Day 2 ===
Part 1: <result>
Part 2: <result>
```

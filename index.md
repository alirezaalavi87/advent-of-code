# My AoC solutions

```clojure
(ns index
  {:nextjournal.clerk/visibility {:code :hide}}
  (:require [clojure.string :as str]
            [nextjournal.clerk :as clerk]
            [nextjournal.clerk.index :as clerk-index]
            [nextjournal.clerk.paths :as paths]))
```

 These are [my](https://alavi.me) solutions the Advent of code game.\
 I enjoy solving the puzzles in my free time (if I get any).

I might solve a puzzle with different tools and languages just for fun or
comparison. Currently, most of the solutions are implemented with functional
programming and in Clojure.

I gather the solutions as a notebook with [Clerk notebooks](https://clerk.vision)
and this is the first page.

You can just explore the source code, or view it as a notebook with clerk,
so you get cleaner interface and visualizations (recommended).

[narimiran](https://github.com/narimiran/aoc2024) inspired me for creating
this notebook.

There are some utility functions that make redundant tasks in simpler.
They are located at `src/aoc/util`

## AoC 2026

| Task                                                     | Solution                        | Extras | Comment |
|----------------------------------------------------------|---------------------------------|--------|---------|
| [Day 1: Dusty Shed](https://adventofcode.com/2026/day/1) | [day 1](src/aoc/2026/day1/main) |        |         |


## AoC 2025

| Task                                                          | Solution                        | Extras     | Comment                                                                                |
|---------------------------------------------------------------|---------------------------------|------------|----------------------------------------------------------------------------------------|
| [Day 1: Secret Entrance](https://adventofcode.com/2025/day/1) | [day 1](src/aoc/2025/day1/main) | Bench, Viz | Lowkey proud of how concise and clean the actual solution is                           |
| [Day 2: Gift Shop](https://adventofcode.com/2025/day/2)       | [day 2](src/aoc/2025/day2/main) | Bench, Opt | Worked a lot on optimizing the solution. Exploring performance optimization in Clojure |
| [Day 3: Lobby](https://adventofcode.com/2025/day/3)           | [day 3](src/aoc/2025/day3/main) | Viz        |                                                                                        |

## AoC 2024

2024 wasn't done with clerk notebook. I was just learning Clojure and functional
programming and was trying my best to understand and see the benefits of
functional programming.

In some puzzles, I wrote with the default style of JS that I was used to
(A bit functional but more procedural) and then tried to make it as functional
as possible. The comparison between "normal" JS, FP style JS and Clojure are interesting.

You can read the solutions [from source](https://github.com/alirezaalavi87/advent-of-code/tree/main/)

## All notebooks

```clojure
(clerk/with-viewer clerk-index/index-viewer (:paths (paths/index-paths)))
```

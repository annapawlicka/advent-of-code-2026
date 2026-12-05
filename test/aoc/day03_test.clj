(ns aoc.day03-test
  (:require [clojure.test :refer [deftest is testing]] 
            [aoc.core :as core] 
            [aoc.day03 :as day03]))

(deftest day03-tests
  (testing "Part 1 with sample input"
    (is (= 1 (day03/part-1 "#...#
.....
.....
.....
#...#")))
    (is (= 1 (day03/part-1 ".#..#
.....
.....
.#..#
.....")))
    (is (= 1 (day03/part-1 ".....
.....
.##..
.##..
.....")))
    (is (= 1 (day03/part-1 "#.###
.##.#
##.##
.#.#.
.##.#")))
    (is (= 2 (day03/part-1 "#..#
.##.
.##.
#..#")))
    (is (= 2 (day03/part-1 "#...#
.....
..#.#
.....
#.#.#")))
    (is (= 2 (day03/part-1 "#...#..
.......
..#...#
.......
#...#..
.......
..#...#")))
    (is (= 2 (day03/part-1 ".##..
.##.#
.....
#.##.
..##.")))

    (is (= 5 (day03/part-1 "#.#.#
.....
#.#.#
.....
#.#.#")))

    (is (= 30 (day03/part-1 "#####
#####
#####
#####
#####")))) 

  (testing "Part 1 with my input"
    (is (= 306 (-> "day03.txt"
                   (core/read-input)
                   (day03/part-1)))))

  (testing "Part 2 with sample input")

  (testing "Part 2 with my input"))
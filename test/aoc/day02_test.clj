(ns aoc.day02-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc.core :as core]
            [aoc.day02 :as day02]))

(deftest day02-tests
  (testing "Part 1 with sample input"
    (is (= 16 (:total (day02/part-1 "obbvb"))))
    (is (= 11 (:total (day02/part-1 "roygbv"))))
    (is (= 30 (:total (day02/part-1 "vbgyor"))))
    (is (= 35 (:total (day02/part-1 "vvvvvv")))))

  (testing "Part 1 with my input"
    (is (= 3527 (:total (day02/part-1 (str (core/read-input "day02.txt")))))))

  (testing "Part 2 with sample input"
    (is (= 32 (day02/part-2 "rybryb")))
    (is (= 33 (day02/part-2 "vrvbvg")))
    (is (= 55 (day02/part-2 "groovyyoyo")))
    (is (= 103 (day02/part-2 "roygbvroygbvroygbv"))))

  (testing "Part 2 with my input"
    (is (= 5851 (day02/part-2 (str (core/read-input "day02.txt")))))))

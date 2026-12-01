(ns aoc.day01-test
  (:require [clojure.test :refer [deftest is testing]]
            [aoc.day01 :as day01]))


(deftest day01-tests
  (testing "Part 1 with sample input"
    (is (= 206750750 (day01/part-1))))
  
  (testing "Part 2 with sample input"
    (is (= 25145320 (day01/part-2)))))
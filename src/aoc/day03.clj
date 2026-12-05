(ns aoc.day03
  (:require [clojure.string :as str]
            [clojure.math.combinatorics :as combo]))

(defn tree-coordinates
  [grid]
  (for [[r row] (map-indexed vector grid)
        [c val] (map-indexed vector row)
        :when (= val \#)]
    [r c]))

(defn count-squares [trees]
  (let [tree-set (set trees)]
    (->> (for [[row cols] (group-by first trees)
               [col1 col2] (combo/combinations (map second cols) 2)
               :let [gap (- col2 col1)]
               :when (and (tree-set [(+ row gap) col1])
                          (tree-set [(+ row gap) col2]))]
           1)
         count)))

(defn part-1
  [input]
  (let [grid (str/split-lines input)
        trees (vec (tree-coordinates grid))]
    (count-squares trees)))

(defn part-2
  [input])
(ns aoc.day01
  (:require [clojure.java.io :as io]
            [clojure.edn :as edn]))

(defn read-input-file
  [s]
  (->> (str "[" (slurp (io/resource s)) "]")
       (edn/read-string)))

(def frequencies-m
  (->> (read-input-file "day01.txt")
       (frequencies)
       (sort-by second >)))

(defn multiply-3
  [n]
  (->> (map key n)
       (reduce *)))

(defn part-1 []
  (->> frequencies-m
       (take 3)
       (multiply-3)))

(defn part-2 []
  (->> frequencies-m
       (take-last 3)
       (multiply-3)))

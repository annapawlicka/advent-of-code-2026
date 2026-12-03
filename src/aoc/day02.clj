(ns aoc.day02
  (:require [clojure.string :as str]))

(def waypoint "roygbv")

(defn get-distance
  [current next-stop]
  (let [diff (mod (- (str/index-of waypoint next-stop)
                     (str/index-of waypoint current))
                  (count waypoint))]
    (if (zero? diff) (count waypoint) diff)))

(defn part-1
  [robot-program]
  (let [stops (cons "r" robot-program)]
    (reduce + (map get-distance stops (rest stops)))))

(defn part-2
  [robot-program]
  (let [reverse-waypoint "rvbgyo"
        unique-colors (distinct robot-program)
        max-val (apply max (map #(str/index-of reverse-waypoint %) unique-colors))]
    (- (* (count robot-program)
          6)
       max-val)))

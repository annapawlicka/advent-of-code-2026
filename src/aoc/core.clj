(ns aoc.core
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))


(defn read-input
  [s]
  (->> (io/resource s)
       (slurp)
       (str/trim-newline)))

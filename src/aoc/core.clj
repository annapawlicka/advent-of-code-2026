(ns aoc.core
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn read-input
  [s]
  (try
    (->> (io/resource s)
         (slurp)
         (str/trim-newline)
         (str/split-lines)
         )
    (catch Exception e
      (println "Error! " e))))
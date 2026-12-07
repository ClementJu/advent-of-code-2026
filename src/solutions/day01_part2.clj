(ns solutions.day01-part2
  (:require
    [commons.aoc-core :as aoc-core]))

(defn- solve-for-input
  [input-data]
  (->> input-data
       (aoc-core/input-data->vec)
       (frequencies)
       (sort-by #(val %))
       (take 3)
       (keys)
       (map #(parse-long %))
       (reduce *)))

(defn- print-solution
  []
  (-> (aoc-core/puzzle-input 1)
      (solve-for-input)
      (println)))

(comment
  (print-solution)
  )
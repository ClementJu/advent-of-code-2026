(ns solutions.day03
  (:require
    [clojure.string :as str]
    [commons.aoc-core :as aoc-core]))

(defn- indices-of
  [character coll]
  (keep-indexed #(when (= character %2) %1) coll))

(defn- create-line-corner-coordinates
  [line-index data-line]
  (let [found-indices (indices-of \# data-line)]
    (for [index found-indices]
      {:x index :y line-index})))

(defn- create-corner-coordinates
  [input-data]
  (let [lines (->> input-data
                   (str/trim)
                   (str/split-lines))
        lines-count (count lines)]
    (for [line-index (range lines-count)]
      (create-line-corner-coordinates line-index (nth lines line-index)))))

(defn- count-squares
  [coordinates]
  (count (for [{x1 :x y1 :y} coordinates
               {x2 :x y2 :y} coordinates
               :when (and (= y1 y2) (< x1 x2))
               :let [size (- x2 x1)]
               :when (and (coordinates {:x x1 :y (+ y1 size)})
                          (coordinates {:x x2 :y (+ y1 size)}))]
           [x1 y1 size])))

(defn- solve-for-input
  [input-data]
  (->> input-data
       (create-corner-coordinates)
       (flatten)
       (set)
       (count-squares)))

(defn- print-solution
  []
  (-> (aoc-core/puzzle-input 3)
      (solve-for-input)
      (println)))

(comment
  (print-solution)
  )
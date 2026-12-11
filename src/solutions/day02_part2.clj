(ns solutions.day02-part2
  (:require
    [clojure.string :as str]
    [commons.aoc-core :as aoc-core]))

(def waypoint-pattern
  "roygbv")

(defn- find-next-waypoint
  [waypoint-color]
  (str/index-of waypoint-pattern waypoint-color))

(defn- distance-to-next-waypoint
  [waypoint-color current-index]
  (let [next-waypoint-index (find-next-waypoint waypoint-color)
        distance-to-next-waypoint (if (> next-waypoint-index current-index)
                                    (- next-waypoint-index current-index)
                                    (+ next-waypoint-index (- (count waypoint-pattern) current-index)))]
    {:next-index next-waypoint-index
     :distance   distance-to-next-waypoint}))

(defn- distance-to-color-from-index
  [target-color current-index-in-pattern]
  (let [index-of-target-color (str/index-of waypoint-pattern target-color)
        count-of-pattern (count waypoint-pattern)]
    (cond
      (= index-of-target-color current-index-in-pattern) count-of-pattern
      (> index-of-target-color current-index-in-pattern) (- index-of-target-color current-index-in-pattern)
      :else
      (+ index-of-target-color (- count-of-pattern current-index-in-pattern)))))

(defn- get-next-waypoint-color
  [remaining-colors current-index-in-pattern]
  (->> (distinct remaining-colors)
       (map (fn [color] [color (distance-to-color-from-index color current-index-in-pattern)]))
       (sort-by second)
       last
       first))

(defn- solve-for-input
  [input-data]
  (let [clean-data (str/trim input-data)
        total-number-of-steps (count clean-data)]
    (loop [total-distance 0
           current-index-in-pattern 0
           current-step 0
           remaining-colors clean-data]
      (if (>= current-step total-number-of-steps)
        total-distance
        (let [next-waypoint-color (get-next-waypoint-color remaining-colors current-index-in-pattern)
              {:keys [next-index distance]} (distance-to-next-waypoint next-waypoint-color current-index-in-pattern)]
          (recur (+ distance total-distance)
                 next-index
                 (inc current-step)
                 (str/replace-first remaining-colors (nth waypoint-pattern next-index) "")))))))

(defn- print-solution
  []
  (-> (aoc-core/puzzle-input 2)
      (solve-for-input)
      (println)))

(comment
  (print-solution)
  )
(ns solutions.day02
  (:require
    [clojure.string :as str]
    [commons.aoc-core :as aoc-core]))

(def waypoint-pattern
  "roygbv")

(defn find-next-waypoint
  [waypoint-color]
  (str/index-of waypoint-pattern waypoint-color))

(defn distance-to-next-waypoint
  [waypoint-color current-index]
  (let [next-waypoint-index (find-next-waypoint waypoint-color)
        distance-to-next-waypoint (if (> next-waypoint-index current-index)
                                    (- next-waypoint-index current-index)
                                    (+ next-waypoint-index (- (count waypoint-pattern) current-index)))]
    {:next-index next-waypoint-index
     :distance   distance-to-next-waypoint}))

(defn- solve-for-input
  [input-data]
  (let [clean-data (->> input-data
                        (str/trim))
        total-number-of-steps (count clean-data)]
    (loop [total-distance 0
           current-index-in-pattern 0
           current-step 0]
      (if (>= current-step total-number-of-steps)
        total-distance
        (let [next-waypoint-color (nth clean-data current-step)
              {:keys [next-index distance]} (distance-to-next-waypoint next-waypoint-color current-index-in-pattern)]
          (recur (+ distance total-distance) next-index (inc current-step)))))))

(defn- print-solution
  []
  (-> (aoc-core/puzzle-input 2)
      (solve-for-input)
      (println)))

(comment
  (print-solution)
  )
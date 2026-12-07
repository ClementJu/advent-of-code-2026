(ns commons.aoc-core
  (:require
    [clojure.string :as str]
    [commons.aoc-http :as aoc-http]
    [clojure.java.io :as io]))

(def ^:private path-to-puzzle-input-directory "src/data")

(defn- path-to-puzzle-input
  [day]
  (str path-to-puzzle-input-directory "/" day ".txt"))

(defn- cached-puzzle-input-exists?
  [day]
  (.exists (io/file (path-to-puzzle-input day))))

(defn- cached-puzzle-input
  [day]
  (let [file-path (path-to-puzzle-input day)]
    (slurp file-path)))

(defn- write-puzzle-input
  [day content]
  (spit (path-to-puzzle-input day) content))

(defn puzzle-input
  [day]
  (when-not (cached-puzzle-input-exists? day)
    (->> (aoc-http/puzzle-input day)
         (write-puzzle-input day)))
  (cached-puzzle-input day))

(defn input-data->vec
  [input-data]
  (str/split-lines input-data))
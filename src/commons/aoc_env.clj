(ns commons.aoc-env
  (:require [clojure.string :as str]))

(def accepted-keys
  {:session-cookie "SESSION_COOKIE"})

(defn read-value
  [key]
  (let [key-in-file (get accepted-keys key)
        prefix (str key-in-file "=")]
    (->> (str/split-lines (slurp ".env"))
         (filter #(str/starts-with? % prefix))
         first
         (#(some-> % (subs (count prefix)))))))

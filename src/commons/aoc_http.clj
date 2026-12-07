(ns commons.aoc-http
  (:require
    [commons.aoc-env :as aoc-env]
    [clj-http.client :as client]))

(def ^:private base-uri "https://adventofcode.com/2026")

(defn- puzzle-input-uri
  [day]
  (str base-uri "/day/" day "/input"))

(defn puzzle-input
  [day]
  (-> (client/get (puzzle-input-uri day) {:accept :text/plain :cookies {:session {:value (aoc-env/read-value :session-cookie)}} })
      (:body)))

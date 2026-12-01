(ns aoc.day01
  (:require [aoc.input :as input]
            [clojure.string :as str]))

(def example "4\n5\n1\n1\n1\n15\n5\n8")

(defn parse [s]
  (str/split-lines s))

(defn part-1 [s]
  (->> s
       parse
       frequencies
       (sort-by second)
       reverse 
       (take 3) 
       (map first) 
       (map Integer/parseInt)
       (apply *)))

(defn part-2 [s]
  (->> s
       parse
       frequencies
       (sort-by second)
       ; same thing as part 1 but without reverse
       (take 3)
       (map first)
       (map Integer/parseInt)
       (apply *)))

(comment
  (parse example)
  (Integer/parseInt "2")
  (part-1 example)
  (part-1 (input/slurp-day 1))
  (part-2 (input/slurp-day 1)))

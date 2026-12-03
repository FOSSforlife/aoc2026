(ns aoc.day02
  (:require [aoc.input :as input]
            [clojure.string :as str]))

(def positioning
  ; key = input, value = position
  {\r 0
   \o 1
   \y 2
   \g 3
   \b 4
   \v 5})

(def repeat-length (count positioning))

(defn parse [s]
  (str/trim s))


(defn calc-dist [new-pos old-pos]
  (let [new-pos-index (positioning new-pos)
        old-pos-index (positioning old-pos)
        new-pos-corrected (if (<= new-pos-index old-pos-index) (+ new-pos-index repeat-length) new-pos-index)]
    (- new-pos-corrected old-pos-index)))

(defn part-1-reducer [acc v]
  (let [dist (calc-dist v (:pos acc))]
    {:pos v
     :total-dist (+ dist (:total-dist acc))
     :dist-vals (conj (:dist-vals acc) dist)}))

(defn part-1-debug [s]
  (reduce part-1-reducer {:pos \r :total-dist 0 :dist-vals []} (parse s)))

(defn part-1 [s]
  (-> (reduce part-1-reducer {:pos \r :total-dist 0 :dist-vals []} (parse s))
      :total-dist))

(defn rearrange [s]
  (->> [(filter #(= % \r) s)
        (filter #(= % \v) s)
        (filter #(= % \b) s)
        (filter #(= % \g) s)
        (filter #(= % \y) s)
        (filter #(= % \o) s)]
       flatten
       (str/join "")))

(defn part-2 [s]
  (part-1 (rearrange s)))

(comment
  (def example "oygbvroygbvoygbvroygbvoygbvroygbvoygbvroygbv")
  (count example)
  (defn test-reducer [acc v] (+ acc 1))
  (reduce test-reducer 0 example)
  (part-1-debug example)
  (part-1 example)
  (input/slurp-day 2)
  (part-1 (input/slurp-day 2))
  
  (part-2 example)
  (part-2 (input/slurp-day 2)))

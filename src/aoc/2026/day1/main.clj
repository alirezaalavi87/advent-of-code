^{:nextjournal.clerk/visibility {:code :hide :result :hide}}
(ns aoc.2026.day1.main
  {:nextjournal.clerk/toc true}
  (:require [aoc.util.main :refer [parse-input-by-newline]]))

;; # Day1: Dusty Shed

;; ## Part 1
;;
;; You are given a list of numbers which represent IDs of items, find the top 3 most common IDs
;; in the list. The result of their multiplication is the answer.
;;
(def test-input
  (parse-input-by-newline "src/aoc/2026/day1/input.test.txt"))

;; This is a bit too easy using clojure's insanely powerful core library

(defn- top-n-freq
  "Return the n most frequent entries in vector v
  Returns a col of vectors ([a b]) where a is the entry and b is the frequency"
  [n coll]
  (take n
        (sort-by val > (frequencies coll))))

(top-n-freq 3 test-input)

(defn part-1 [input]
  (->> (top-n-freq 3 input)
       (map (comp parse-long key))
       (apply *)))

(assert
 (= 186276 (part-1 test-input)))

;; The solution with actual inputs runs in 1.97 msecs so we won't bother further.

;; ## Part 2
;;
;; Find the results of multiplication of the three **least** common IDs.
;; (I won't even bother with making a more generic functino so both part 1 and 2 can use it)
;;
;; We basically copy-paste part 1 with only changing ">" to "<".

(defn- bottom-n-freq
  "Return the n least frequent entries in vector v
  Returns a col of vectors ([a b]) where a is the entry and b is the frequency"
  [n coll]
  (take n
        (sort-by val < (frequencies coll))))

(bottom-n-freq 3 test-input)

(defn part-2 [input]
  (->> (bottom-n-freq 3 input)
       (map (comp parse-long key))
       (apply *)))

(assert
 (= 193050 (part-2 test-input)))

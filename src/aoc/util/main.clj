(ns aoc.util.main
  (:require [clojure.data.int-map :as i]
            [clojure.string :as str]
            [clojure.test :refer [deftest is testing]]))

;; Thanks to narimiran/aoc2024
(defn grid->point-map
  "Converts a 2D grid (vector of vectors) into a map of points based on a predicate.
   The keys can be unique integers (if a multiplier is provided) or coordinate vectors.

   Parameters:
   - v: The 2D grid vector.
   - pred: A predicate function to filter characters (default: identity).
   - mult: An optional multiplier for generating unique keys."

  ;; Overload for a single argument: grid vector.
  ([v] (grid->point-map v identity nil))
  ;; Overload for two arguments: grid vector and a predicate function.
  ([v pred] (grid->point-map v pred nil))
  ;; Main function with three arguments: grid vector, predicate function, and an optional multiplier.
  ([v pred mult]
   ;; Constructs a map by filtering and transforming the grid based on the predicate.
   (into (if mult (i/int-map) {})
         (for [[^long y line] (map-indexed vector v) ;; Iterate over each row with its index.
               [^long x char] (map-indexed vector line) ;; Iterate over each character in the row with its index.
               :when (pred char)] ;; Filter characters based on the provided predicate.
           (if mult
             ;; If a multiplier is provided, create a unique key based on the row and column indices.
             [(+ (* y ^long mult) x) char]
             ;; If no multiplier, use the coordinates as the key
             [[x y] char])))))

;; ## Input utils
;; TODO: use multimethod (or protocol?) to handle different types of number (long, biginteger etc.)
(defn num->digits
  [^BigInteger n]
  (mapv #(- (int %) 48) (BigInteger/.toString n)))

#_(deftest num->digits-test
    (testing "Positive numbers"
      (is (= (num->digits 1) [1]))
      (is (= (num->digits 123) [1 2 3]))
      (is (= (num->digits 1234567899) [1 2 3 4 5 6 7 8 9 9])))
    (testing "Negative numbers"
      (is (= (num->digits -1) [1]))
      (is (= (num->digits -123) [1 2 3])))
    (testing "Edge cases"
      (is (= (num->digits 0) [0]))))

;; TODO: use multimethod (or protocol?) to handle different types of number (long, biginteger etc.)
(defn digits->number
  "Turn a vector of numbers to a single number.
  Only works with valid, positive digits. (0 0 1 2) is an invalid input for example.
  E.x. (1 2 4) -> 124"
  [v]
  (BigInteger/new (apply str v)))

(deftest digits->number-test
  (is (= 893 (digits->number [893])))
  (is (= 241010 (digits->number [24 1 0 10]))))

(defn parse-input-by-newline 
  "Parse the input data to vector of strings"
  [path]
  (-> (slurp path)
      str/split-lines))

# 03 - String Problems

## What it does
It solves four common string problems: reverse a string, check a palindrome,
count vowels, and count how many times each word appears.

## Real-life example
Counting words is like counting votes. Each time you hear a name,
you add one mark next to that name.

## How to run
```
cd 03-string-problems
javac Main.java
java Main
```

Expected output:
```
Reverse of hello: olleh
Is madam a palindrome? true
Is hello a palindrome? false
Vowels in Programming: 3
Word count in: Java is fun and Java is easy
java = 2
is = 2
fun = 1
and = 1
easy = 1
```

## Block-by-block explanation
1. **Imports**: `Map` stores key-value pairs. `LinkedHashMap` also remembers the order
   in which keys were added, so our output order is always the same.
2. **`reverse`**: starts at the last letter (`length - 1`) and adds each letter to a `StringBuilder`.
3. **`isPalindrome`**: compares the first and last letters, then moves inwards.
   One mismatch means `false`. It is case-sensitive, so "Madam" would give `false`.
4. **`countVowels`**: makes the text lowercase and checks each letter.
   `indexOf` gives -1 when the letter is not in "aeiou".
5. **`countWords`**: `split(" ")` cuts the sentence at spaces.
   `getOrDefault(word, 0)` gives the old count, or 0 for a new word. Then we add 1.
   It expects exactly one space between words and no punctuation.
6. **`main`**: tests each method. `entrySet()` gives every word with its count.

## Interview questions
**1. Why use `StringBuilder` and not `String` with `+` in a loop?**
A `String` cannot be changed (it is immutable), so `+` makes a new string each time,
which is slow in a loop. `StringBuilder` changes the same object.

**2. What is the difference between `HashMap` and `LinkedHashMap`?**
Both store key-value pairs. `HashMap` does not promise any order.
`LinkedHashMap` keeps the order in which keys were added.

**3. What is the time complexity of your palindrome check?**
O(n) time, because it checks at most half of the letters, and n/2 is still O(n).
It uses O(1) extra space, because it only needs two position variables.

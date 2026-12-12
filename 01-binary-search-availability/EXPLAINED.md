# 01 - Binary Search Availability

## What it does
It checks if a rental item (a camera) is free on a date.
It looks for that date in a sorted list of booked dates using binary search.
Found means BOOKED. Not found means FREE.

## Real-life example
To find a word in a dictionary, you open the middle page. If your word comes later,
you ignore the first half and repeat. Binary search does the same thing.

## How to run
```
cd 01-binary-search-availability
javac Main.java
java Main
```

Expected output:
```
Rental item: Camera
2026-01-15 -> BOOKED
2026-01-16 -> FREE
2026-02-20 -> BOOKED
2026-03-01 -> FREE
```

## Block-by-block explanation
1. **`low` and `high`**: mark the start and end of the part we are still searching.
2. **`while (low <= high)`**: runs while at least one date is left to check.
3. **`mid`**: the middle position. `low + (high - low) / 2` is used because
   `(low + high) / 2` can overflow `int` for very large arrays.
4. **`compareTo`**: compares two strings in dictionary order. It gives 0 if they are
   equal, a negative number if the middle date is earlier, and a positive number if it is later.
   This works for dates because they are written as year-month-day with the same length.
5. **`low = mid + 1` / `high = mid - 1`**: throws away the half that cannot have our date.
6. **`return false`**: the loop ended without finding the date, so it is not booked.
7. **`printAvailability`**: calls `isBooked` and prints BOOKED or FREE.
8. **`main`**: creates the sorted list and tests four dates.

### Small trace: searching for 2026-01-16
| low | high | mid | middle date | action |
|-----|------|-----|-------------|--------|
| 0 | 4 | 2 | 2026-01-15 | earlier, so low = 3 |
| 3 | 4 | 3 | 2026-02-01 | later, so high = 2 |
| 3 | 2 | - | - | low > high, stop: FREE |

## Interview questions
**1. What is the time complexity of binary search?**
O(log n), because each step removes half of the list. Linear search is O(n).
For 1000 dates, binary search needs about 10 checks at most.

**2. What happens if the list is not sorted?**
The answer can be wrong, because we may throw away the half that has our date.
We must sort first (for example with `Arrays.sort`) or use linear search.

**3. Why use `compareTo` and not `<` or `==` for strings?**
`<` does not work on strings. `==` checks if both variables point to the same object,
not if the text is the same. `compareTo` compares the actual text and tells us the order.

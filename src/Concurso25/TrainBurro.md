# TrainBurro: prefix, TreeMap

### 🔴
Did not take all the subroutes into consideration, only counted individual journey. <br>
Should also count from 1 to 2, 1 to 3, 1 to 4...

### 🟢 Prefix
Prefix: the **sum** of elements from the **start up to a given position** <br>
it will add 

```
For input of 
Train:  50 100 50
Donkey: 40 110 40

The difference between train and donkey is [-10, +10, -10]


The prefix array will be prefixArr = [0, -10, 0, -10]
- sum of 0 elements
- diff[0]
- diff[0] + diff[1]
- diff[0] + diff[1] + diff[2]
```

👀 Prefix sums turn **“sum of any segment”** into a subtraction of two values.
- Subarray sum problems
- Profit/loss intervals
- Range comparisons

### 🟢 TreeMap
for comparing how many values are greater/smaller than X

```java
map.tailMap(currentPrefix + 1);
//give me all the keys stricylt greater than currentPrefix

for (int count : map.tailMap(cur + 1).values()) {
    result += count;
}

map.put(cur, freq.getOrDefault(cur, 0) + 1);
```

🆚 HashMap is more for
- fast insert ⭕️
- fast lookup by key ⭕️
- but no order information ❌
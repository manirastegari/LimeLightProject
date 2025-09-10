# Limelight Code Challenge

**Author:** Mani Rastegari

This repository contains solutions implemented in both Java and Node.js.

- Challenge #1: Interesting Monitoring Windows (IMW) utilities `maxSum` and `minAvg`
- Challenge #2: Two-sum existence

## Assumptions
- IMW is a maximal contiguous subarray with no `null` entries (cannot be extended without hitting a `null`). These are precisely the runs between `null` separators.
- `maxSum`: choose IMW with maximum sum; tie-break by longest length, then earliest.
- `minAvg`: choose IMW with minimum average; tie-break by earliest window. Averages compared via cross-multiplication to avoid floating point.
- If no IMW exists (all values are `null` or list empty), return empty list.
- Two-sum uses `O(n)` time and `O(n)` space and supports negatives and large integers.

## Run (Java)
Requires JDK. No external dependencies.

```bash
cd /Users/manirastegari/maniProject/LimeLightProject/java
javac -d out $(find src -name "*.java")
java -cp out limelight.TestRunner | cat
```

## Run (Node.js)
Requires Node.js. No external dependencies.

```bash
cd /Users/manirastegari/maniProject/LimeLightProject/node
node test.js | cat
```

## Structure
- `java/src/limelight/IMWUtils.java` — Challenge #1 (Java)
- `java/src/limelight/TwoSum.java` — Challenge #2 (Java)
- `java/src/limelight/TestRunner.java` — Console tests (Java)
- `node/ch1.js` — Challenge #1 (Node.js)
- `node/ch2.js` — Challenge #2 (Node.js)
- `node/test.js` — Console tests (Node.js)

## Notes
- No external libraries used; all logic is self-contained.
- Tests print inputs and outputs as required by the prompt.
# LimeLightProject

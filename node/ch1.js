/**
 * Limelight Code Challenge #1: Interesting Monitoring Windows (IMW) utilities
 * 
 * @author Mani Rastegari
 */

function splitIMWs(arr) {
  const windows = [];
  let start = 0;
  while (start < arr.length) {
    while (start < arr.length && arr[start] == null) start++;
    if (start >= arr.length) break;
    let end = start;
    let sum = 0;
    while (end < arr.length && arr[end] != null) {
      sum += arr[end];
      end++;
    }
    const len = end - start;
    if (len > 0) windows.push({ start, end: end - 1, sum, len });
    start = end + 1;
  }
  return windows;
}

function maxSum(arr) {
  const wins = splitIMWs(arr);
  if (wins.length === 0) return [];
  let best = { sum: -Infinity, len: -1, start: Infinity, end: -1 };
  for (const w of wins) {
    if (
      w.sum > best.sum ||
      (w.sum === best.sum && (w.len > best.len || (w.len === best.len && w.start < best.start)))
    ) {
      best = w;
    }
  }
  return arr.slice(best.start, best.end + 1);
}

function minAvg(arr) {
  const wins = splitIMWs(arr);
  if (wins.length === 0) return [];
  let best = null; // compare by sum/len via cross multiply
  for (const w of wins) {
    if (!best) {
      best = w;
    } else {
      const left = BigInt(w.sum) * BigInt(best.len);
      const right = BigInt(best.sum) * BigInt(w.len);
      if (left < right || (left === right && w.start < best.start)) {
        best = w;
      }
    }
  }
  return arr.slice(best.start, best.end + 1);
}

module.exports = { maxSum, minAvg };

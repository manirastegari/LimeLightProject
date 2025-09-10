function hasPairSum(nums, target) {
  const seen = new Set();
  for (const n of nums) {
    const need = target - n;
    if (seen.has(need)) return true;
    seen.add(n);
  }
  return false;
}

module.exports = { hasPairSum };

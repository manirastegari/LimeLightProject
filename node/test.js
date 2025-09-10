/**
 * Test runner for Limelight code challenges
 * 
 * @author Mani Rastegari
 */

const { maxSum, minAvg } = require('./ch1');
const { hasPairSum } = require('./ch2');

function log(title, input, output) {
  console.log(title);
  console.log('  input: ', input);
  console.log('  output:', output);
}

// Challenge #1 tests
log('maxSum - example', [1,5,null,1,2,2,null,3], maxSum([1,5,null,1,2,2,null,3])); // [1,5]
log('minAvg - example', [1,5,null,1,2,2,null,3], minAvg([1,5,null,1,2,2,null,3])); // [1,2,2]
log('maxSum - all nulls', [null,null], maxSum([null,null])); // []
log('minAvg - all nulls', [null,null], minAvg([null,null])); // []
log('maxSum - single window', [3,4,5], maxSum([3,4,5])); // [3,4,5]
log('minAvg - single window', [3,4,5], minAvg([3,4,5])); // [3,4,5]
log('maxSum - tie sum prefer longer', [5,null,2,3], maxSum([5,null,2,3])); // [2,3]
log('minAvg - earliest on tie avg', [2,2,null,1,3], minAvg([2,2,null,1,3])); // [2,2]

// Challenge #2 tests
console.log('two-sum tests');
console.log('  [] S=0 =>', hasPairSum([], 0));
console.log('  [1] S=1 =>', hasPairSum([1], 1));
console.log('  [1,2,3,4] S=5 =>', hasPairSum([1,2,3,4], 5));
console.log('  [-3,1,8,2] S=-1 =>', hasPairSum([-3,1,8,2], -1));
console.log('  [2,2] S=4 =>', hasPairSum([2,2], 4));

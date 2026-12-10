const a = 2;
const b = 4;

function calculator(a, b, callback) {
  return callback(a, b);
}

function add(a, b) {
  return a + b;
}

function subtract(a, b) {
  return a - b;
}

function multiply(a, b) {
  return a * b;
}

function divide(a, b) {
  return b === 0 ? "Cannot divide by zero" : a / b;
}

console.log(calculator(a, b, add));
console.log(calculator(a, b, subtract));
console.log(calculator(a, b, multiply));
console.log(calculator(a, b, divide));

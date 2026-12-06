# Amazon Mobile App – Test Design Techniques

Prepared by: Madhu Shree

## 1. Equivalence Partitioning

Equivalence Partitioning divides input data into groups.

### Quantity
- Valid: 1 to 10
- Invalid: 0
- Invalid: Negative numbers

### PIN Code
- Valid: 6 digits
- Invalid: Less than 6 digits
- Invalid: More than 6 digits
- Invalid: Letters

### Coupon Code
- Valid: Active coupon
- Invalid: Expired coupon
- Invalid: Incorrect coupon

### Search Box
- Valid: Product name
- Invalid: Empty search
- Invalid: Special characters only

## 2. Boundary Value Analysis

Boundary Value Analysis checks values at the edges.

### Quantity
- 0 – Invalid
- 1 – Minimum valid
- 10 – Maximum valid
- 11 – Invalid

### PIN Code
- 5 digits – Invalid
- 6 digits – Valid
- 7 digits – Invalid

### Coupon Code
- Minimum allowed length – Valid
- One character below minimum – Invalid
- One character above maximum – Invalid

### Search Box
- Empty input
- 1 character
- Maximum allowed characters
- More than maximum allowed characters

## 3. Decision Table – Coupon and Payment

| Coupon | Payment | Expected Result |
|---|---|---|
| Valid | Available | Coupon applied; continue to payment review |
| Valid | Unavailable | Coupon applied; show payment unavailable |
| Invalid | Available | Show invalid coupon message |
| Invalid | Unavailable | Show coupon error and payment unavailable |

## Note
These are test design examples. Actual execution results will be recorded separately.

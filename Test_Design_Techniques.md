
# Amazon App – Test Design Techniques

Application: Amazon Shopping App  
Device: OPPO Reno2 F  
OS: Android 11

## 1. Equivalence Partitioning

Equivalence Partitioning divides input data into valid and invalid groups. We select representative values from each group for testing.

### A. Quantity Field

| Test Group | Test Data | Expected Result |
|---|---|---|
| Valid | 1 | Quantity accepted |
| Valid | 5 | Quantity accepted if available |
| Invalid | 0 | Invalid quantity handled |
| Invalid | -1 | Negative quantity rejected |
| Invalid | ABC | Non-numeric input rejected |

### B. PIN Code

| Test Group | Test Data | Expected Result |
|---|---|---|
| Valid | 620001 | Accepted if serviceable |
| Valid | 600001 | Accepted if serviceable |
| Invalid | 123 | Invalid length rejected |
| Invalid | ABCDEF | Non-numeric input rejected |
| Invalid | Blank | Required field validation |

### C. Coupon Code

| Test Group | Test Data | Expected Result |
|---|---|---|
| Valid | Active eligible coupon | Discount applied |
| Invalid | WRONG123 | Error message displayed |
| Invalid | Expired coupon | Coupon rejected |
| Invalid | Blank | Validation displayed |
| Invalid | Ineligible coupon | Eligibility message displayed |

### D. Search Box

| Test Group | Test Data | Expected Result |
|---|---|---|
| Valid | Mobile phone | Relevant results |
| Valid | Laptop | Relevant results |
| Invalid | Unavailable product name | No results message |
| Invalid | Blank | Empty search handled |
| Invalid | Special characters | Input handled safely |

## 2. Boundary Value Analysis

Boundary Value Analysis tests values at and around the minimum and maximum limits.

### A. Quantity Field

Assumption: Quantity must be at least 1. Maximum quantity depends on product availability and app rules.

| Test Data | Expected Result |
|---|---|
| 0 | Reject or handle invalid quantity |
| 1 | Accept minimum valid quantity |
| 2 | Accept if available |
| Maximum allowed quantity | Accept if available |
| Maximum + 1 | Reject or show suitable message |

### B. PIN Code

For a standard Indian PIN code, the expected format is 6 digits.

| Test Data | Expected Result |
|---|---|
| 5 digits | Reject |
| 6 digits | Accept format; check serviceability |
| 7 digits | Reject |
| Blank | Required field validation |

### C. Coupon Code

The exact length depends on the coupon rules.

| Test Data | Expected Result |
|---|---|
| Empty coupon | Validation displayed |
| One character | Reject if below minimum allowed |
| Minimum valid length | Accept format if valid |
| Maximum valid length | Accept format if valid |
| Maximum + 1 | Reject or handle safely |

### D. Search Box

| Test Data | Expected Result |
|---|---|
| Empty input | Empty search handled |
| 1 character | Search handled |
| Normal product name | Relevant results |
| Maximum supported length | Search handled |
| Maximum + 1 | Input restricted or safely handled |

## 3. Decision Table Testing

Scenario: Applying a coupon and selecting a payment method during checkout.

Conditions:

- Coupon is valid or invalid.
- Product is eligible or ineligible.
- Payment method is selected or not selected.

| Rule | Valid Coupon | Eligible Product | Payment Selected | Expected Result |
|---|---|---|---|---|
| R1 | Yes | Yes | Yes | Discount applied and selected payment shown |
| R2 | No | Yes | Yes | Coupon error displayed |
| R3 | Yes | No | Yes | Eligibility message displayed |
| R4 | Yes | Yes | No | Prompt to select payment method |
| R5 | No | No | No | Coupon and payment validation displayed |

## Conclusion

Equivalence Partitioning, Boundary Value Analysis and Decision Table Testing help identify invalid inputs, boundary errors and combinations of conditions in the Amazon Shopping App.

Note: These are planned test design examples. Actual application behavior must be verified during test execution.
